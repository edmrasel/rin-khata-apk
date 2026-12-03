# ঋণ খাতা — Android app (v2.0)

WebView wrapper। HTML: app/src/main/assets/www/index.html

## Package
- App name: ঋণ খাতা
- Package name: com.mdrasel.rinkhata

## Storage
Android app-এ data SQLite database-এ save হয় (`rin_khata.db`)। Browser-এ খুললে localStorage fallback থাকে। পুরোনো WebView localStorage data থাকলে প্রথমবার SQLite-এ copy হয়।

## APK বানানো
1. Android Studio (JDK 17) দিয়ে এই ফোল্ডারটা Open করুন, Gradle sync শেষ হতে দিন।
2. Build > Build Bundle(s) / APK(s) > Build APK(s)
   Output: app/build/outputs/apk/debug/app-debug.apk
3. অথবা terminal: ./gradlew assembleDebug

## GitHub থেকে build
সবচেয়ে সহজ: zip unzip করে ভিতরের সব file/folder repo-র root-এ upload করুন। Zip route ব্যবহার করলে repo-তে `.github/workflows/build.yml` file-টাও থাকতে হবে; তখন workflow zip unzip করে build করবে। Actions থেকে `rin-khata-debug.apk` download করা যাবে।

## Signed release build
Play Store বা production release-এর জন্য GitHub Secrets-এ এগুলো রাখুন:
- KEYSTORE_BASE64
- KEYSTORE_PASSWORD
- KEY_ALIAS
- KEY_PASSWORD

Secrets থাকলে workflow signed release APK আর AAB বানাবে। Keystore file সরাসরি repo-তে রাখবেন না।

## HTML বদলালে
index.html replace করে আবার build করুন। app/build.gradle.kts এ versionCode/versionName বাড়ান।

## v2.0 note
এই zip-এ latest HTML আছে: same-day first installment, mandatory first-installment date, font fix, DPS/save-state repair আর full live test-এর পরের build।
