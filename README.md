# Financer Car Rental — private sales demo
Independent concept developed for SolankiFusion. Not an official app, not connected to Financer's servers. The publicly listed 14 models, 24h rates and 6 pickup locations were transcribed from the official website on 16 December 2026. Commercial terms and actual car availability must be confirmed by the business.

## Build the APK on GitHub (no Android Studio needed)
1. Create a **private** repository at https://github.com/new called `financer-demo`, initialize with a README if desired.
2. Extract the ZIP. Upload the **contents** of the project folder to the repository root, including `.github/workflows/build-apk.yml`. If the browser upload doesn't preserve the hidden folder, use **Add file → Create new file**, enter `.github/workflows/build-apk.yml` as the filename and paste the supplied YAML. The Gradle files and `app/` folder must be at repository root.
3. Go to **Actions → Build Financer demo APK → Run workflow → Run workflow** (branch main). Pushes to main/master also trigger the build.
4. Open the completed run and download the artifact **Financer-Demo-APK**. Extract it to obtain `app-debug.apk`.
5. Transfer it to an Android phone and open it. Android may request permission to install unknown apps from the file manager; only enable for this trusted demo and revoke afterwards. A debug APK is for a private demonstration, not Play Store distribution.

### Upload from Windows with Git installed
Extract the ZIP. Open PowerShell inside the extracted project directory (the folder containing `settings.gradle`), and run the following. Replace YOUR-USERNAME and use an empty private repository for this procedure:
```
git init -b main
git add .
git commit -m "Financer rental concept demo"
git remote add origin https://github.com/YOUR-USERNAME/financer-demo.git
git push -u origin main
```
If Git asks for your identity, configure `git config user.name "Your Name"` and `git config user.email "your-email@example.com"` and retry the commit. Authenticate via Git Credential Manager when prompted.

## Demo walkthrough
- Home → choose pickup/return date and hub → Find your car.
- Cars → filter models → View & request → tick demo consent → Create demo request.
- My trips → check request status.
- Owner → Mark KYC reviewed → Issue quote → Confirm booking → Record handover → Record return.
- Owner → Fleet → maintenance / ready. The demo prevents confirming overlapping reservations for the same car model and blocks maintenance conflicts.
- Owner → History. Reset demo clears local demo data.

## Photos
The app attempts to display the client's public model photos. The build workflow runs `scripts/fetch_photos.py` to try to cache the pictures as WebP files, with timeouts. Photo URLs and permissions are not all independently confirmed. If photos cannot be retrieved, bundled model-category illustrations display instead. Confirm image reuse permission with the client before sharing publicly or releasing a production app. Actual car colours, registrations and condition are not represented by this demo.

## Scope and limitations
- Android WebView shell with local HTML/CSS/JS. Demo data uses localStorage, not a remote database. No real KYC document collection or upload, live inventory, payments, notifications, login, GPS, or Google Sheets integration. All bookings and approvals are simulated. Use fictional details only.
- Pricing estimates round duration up to whole 24-hour packages and multiply the published rate; deposits, fuel, tax, extra kilometres and delivery are not included. This is not a commercial quote.
- Android SDK unavailable in the authoring environment: APK not compiled or tested on a device here. Browser demo functionality was checked with Chromium, using mocked local storage and offline image fallback. GitHub Actions build remains unverified.
- Public site sources: https://financercarrental.com/cars ; https://financercarrental.com/booking ; https://financercarrental.com/terms ; https://financercarrental.com/pickup-locations ; https://financercarrental.com/contact .
