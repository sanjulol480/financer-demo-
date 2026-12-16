"""Optional: cache public model pictures for a private sales demonstration.
The app retains vector fallbacks if the site does not allow retrieval.
Confirm image reuse permission before distributing a production app.
"""
from pathlib import Path
from urllib.request import Request, urlopen
from concurrent.futures import ThreadPoolExecutor
import re, html
from urllib.parse import urljoin, urlparse, parse_qs
base='https://financercarrental.com'
out=Path(__file__).resolve().parents[1]/'app/src/main/assets/photos'
out.mkdir(parents=True,exist_ok=True)
ids='mahindra-scorpio-n mahindra-scorpio mahindra-thar maruti-swift maruti-fronx maruti-brezza toyota-fortuner land-rover-defender hyundai-verna hyundai-creta maruti-brezza-cng maruti-swift-cng kia-sonet hyundai-venue hero'.split()
def fetch(url):
    with urlopen(Request(url,headers={'User-Agent':'FinancerDemo/1.0 (private proposal)'}),timeout=12) as r: return r.read(5_000_001)
def cache(slug):
    if (out/(slug+'.webp')).exists(): return
    rel='/images/jaipur-road-self-drive-hero.webp' if slug=='hero' else '/images/cars/'+slug+'.webp'
    candidates=[base+rel]
    try:
        page=fetch(base+('/' if slug=='hero' else '/cars/'+slug)).decode(errors='ignore')
        for src in re.findall(r'(?:src|content)=[\"\']([^\"\']+)[\"\']',page):
            src=html.unescape(src); url=urljoin(base,src); raw=parse_qs(urlparse(url).query).get('url',[''])[0]
            if raw and (slug in raw or (slug=='hero' and 'hero' in raw)): candidates.extend([urljoin(base,raw),url])
    except Exception: pass
    for url in dict.fromkeys(candidates):
        if urlparse(url).hostname!='financercarrental.com': continue
        try:
            b=fetch(url)
            # Only accept actual WebP files, not HTML or error pages.
            if len(b)<100 or len(b)>5_000_000 or b[:4]!=b'RIFF' or b[8:12]!=b'WEBP': continue
            (out/(slug+'.webp')).write_bytes(b); print('Cached',slug); return
        except Exception: pass
    print('Using illustration fallback for',slug)
with ThreadPoolExecutor(max_workers=5) as pool: list(pool.map(cache,ids))
