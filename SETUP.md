# Android projekt inditasa

## Szukseges eszkozok

- Android Studio
- JDK 17 vagy ujabb
- Android SDK 35
- Firebase projekt, ha az auth/adattarolas bekotese kovetkezik

## Inditas Android Studioban

1. Nyisd meg ezt a mappat Android Studioban:
   `C:\Users\toth.csaba2\Documents\New project`
2. Varj, amig a Gradle sync lefut.
3. Ha Android Studio frissebb Android Gradle Plugin vagy Kotlin verziot ajanl, elfogadhatod.
4. Hozz letre egy emulatort, vagy csatlakoztass fizikai Android keszuleket.
5. Inditsd az `app` konfiguraciot.

## Ha nem indul

A projekt sikeresen lefordul, es az APK itt keszul el:

`app\build\outputs\apk\debug\app-debug.apk`

Ha Android Studioban nem tudod futtatni, a leggyakoribb ok, hogy nincs kivalasztva futtathato eszkoz.

Emulator inditasa:

1. Android Studio jobb felso sarok: Device Manager.
2. Create Device.
3. Valassz egy Pixel keszuleket.
4. Valassz egy letoltott Android system image-et, vagy tolts le egyet.
5. Start gombbal inditsd el az emulatort.
6. Felul a Run gomb mellett valaszd ki az emulatort.
7. Futtasd az `app` konfiguraciot.

Telefonos futtatas:

1. Android telefonon kapcsold be a Developer options menut.
2. Kapcsold be az USB debugging opciot.
3. Csatlakoztasd USB-n a gephez.
4. A telefonon engedelyezd az RSA debugging kerest.
5. Android Studioban valaszd ki a telefont a Run gomb mellett.

## Firebase bekotes kovetkezo lepesben

1. Hozz letre Firebase projektet.
2. Adj hozza Android appot ezzel a package nevvel:
   `com.example.bookshelfscanner`
3. Toltsd le a `google-services.json` fajlt.
4. Tedd ide:
   `app/google-services.json`
5. Add hozza az app modul pluginjaihoz:
   `id("com.google.gms.google-services")`
6. Kapcsold be:
   - Authentication: Email/password
   - Firestore Database
   - Storage

## Jelenlegi funkcio

A szkenneles kepernyon kepet lehet valasztani, az app pedig ML Kit OCR-rel kiolvassa a kepen talalhato szovegblokkokat.

## Kovetkezo fejlesztesi feladat

- a talalatok kezi szerkesztese
- cim/iro/mufaj mezokre bontas
- mentes Firestore-ba
- keresett konyv vizualis kijelolese a foton
