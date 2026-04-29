# Konyvespolc szkenner MVP-terv

## Cel

Android alkalmazas, amely regisztracio utan kepes egy lefotozott konyvespolcon felismerni a konyveket, elmenteni az adataikat a felhasznalo sajat fiokjaba, es egy keresett konyvet vizualisan megjelolni a foton.

## MVP funkciok

1. Felhasznaloi fiok
   - regisztracio e-mail/jelszo parossal
   - bejelentkezes
   - kijelentkezes

2. Polcfoto keszitese vagy feltoltese
   - kamera megnyitasa
   - kep valasztasa galeriabol
   - kep elonezet

3. Konyvek felismerese
   - OCR a foton lathato szovegekre
   - talalatok listazasa: cim, iro, stilus/mufaj
   - bizonytalan talalatok kezi javitasa

4. Sajat konyvtar
   - felismert konyvek mentese fiokhoz
   - lista nezet
   - kereses cim vagy iro alapjan
   - mufaj szerinti szures

5. Keresett konyv jelolese a foton
   - felhasznalo megad egy cimet vagy irot
   - app megkeresi a kepen felismert talalatok kozott
   - egyezes eseten keretet vagy jelolot rajzol a konyv helyere

## Javasolt technologia

- Android: Kotlin + Jetpack Compose
- Auth: Firebase Authentication
- Adattarolas: Cloud Firestore
- Kepfeltoltes: Firebase Storage
- OCR: Google ML Kit Text Recognition
- Konyvadat-kiegeszites: Google Books API vagy Open Library API

## Fokepernyok

1. Bejelentkezes / regisztracio
2. Kezdolap
   - uj polcfoto szkennelese
   - sajat konyvtar megnyitasa
   - keresett konyv megadasa
3. Foto elonezet es felismeresi eredmenyek
   - kep
   - felismert konyvek listaja
   - javitas/torles/mentes
4. Sajat konyvtar
   - mentett konyvek
   - kereso
   - mufaj szuro
5. Konyv reszletei
   - cim
   - iro
   - stilus/mufaj
   - forrasfoto opcionalisan

## Adatmodell

### User

- id
- email
- displayName
- createdAt

### Book

- id
- userId
- title
- author
- genre
- sourceImageId
- confidence
- createdAt
- updatedAt

### ShelfImage

- id
- userId
- imageUrl
- createdAt

### Detection

- id
- shelfImageId
- bookId
- recognizedText
- boundingBox
- confidence

## Felismeresi folyamat

1. Felhasznalo keszit vagy feltolt egy fotot.
2. Az app elmenti a kepet.
3. ML Kit OCR kinyeri a szovegeket es azok pozicioit.
4. A rendszer csoportositja a kozeli szovegeket konyvgerinc-jeloltekkent.
5. A cim/iro jeloltek alapjan konyvadatot keres kulso API-ban.
6. A felhasznalo ellenorzi es javitja az eredmenyt.
7. A konyvek elmentodnek a sajat fiokba.
8. Kereseskor az app a mentett vagy frissen felismert bounding box alapjan kijeloli a talalatot a foton.

## Elso fejlesztesi merfoldko

1. Android projekt letrehozasa Kotlin + Compose alapon.
2. Firebase bekotese.
3. Regisztracio es bejelentkezes.
4. Kamera/galeria kepvalasztas.
5. ML Kit OCR futtatasa egy kepen.
6. Felismert szovegek listazasa.
7. Konyv kezi mentese Firestore-ba.

## Fontos MVP-kompromisszum

Az elso verzio ne probalja tokeletesen automatikusan szetvalasztani a konyvgerinceket. Eleg, ha az OCR szovegeket megmutatja, a felhasznalo javithatja oket, es a rendszer mar kepes menteni, keresni es jelolni. A pontosabb automatikus felismeres lehet a masodik iteracio.
