package com.solankifusion.financerdemo;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.widget.Toast;

public class MainActivity extends Activity {
  private WebView web;
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    web = new WebView(this);
    setContentView(web);
    if (android.os.Build.VERSION.SDK_INT >= 35) {
      web.setOnApplyWindowInsetsListener((v, insets) -> {
        android.graphics.Insets bars = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
        return insets;
      });
    }
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.getSettings().setAllowFileAccess(true);
    web.getSettings().setAllowFileAccessFromFileURLs(false);
    web.getSettings().setAllowUniversalAccessFromFileURLs(false);
    web.getSettings().setSupportMultipleWindows(false);
    web.setWebChromeClient(new WebChromeClient());
    web.setWebViewClient(new WebViewClient(){
      @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req){return route(req.getUrl());}
      @Override public boolean shouldOverrideUrlLoading(WebView view, String url){return route(Uri.parse(url));}
      private boolean route(Uri uri){
        if (uri.toString().startsWith("file:///android_asset/")) return false;
        if ("https".equals(uri.getScheme()) || "tel".equals(uri.getScheme())) {
          try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (Exception e) { Toast.makeText(MainActivity.this,"No app available to open link",Toast.LENGTH_SHORT).show(); }
        }
        return true;
      }
    });
    if(state==null) web.loadUrl("file:///android_asset/index.html"); else if (web.restoreState(state)==null) web.loadUrl("file:///android_asset/index.html");
  }
  @Override protected void onSaveInstanceState(Bundle out){super.onSaveInstanceState(out);web.saveState(out);}
  @Override public void onBackPressed(){web.evaluateJavascript("document.getElementById('modal').open ? (closeModal(), 'closed') : 'none'", result -> {if(!"\"closed\"".equals(result)){if(web.canGoBack())web.goBack();else finish();}});}
}
