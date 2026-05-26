# Konyvespolc - Bookshelf Scanner

Android app that scans book spines using ML Kit OCR to read titles, authors, and genres - helping you digitize and manage your personal bookshelf.

## Features

- Scan book spines with the camera
- - OCR text extraction via Google ML Kit
  - - Manual editing of scanned results (title / author / genre)
    - - Save books to Firestore database
      - - Search and browse your personal collection
       
        - ## Tech Stack
       
        - - Language: Kotlin
          - - Platform: Android SDK 35
            - - OCR: Google ML Kit
              - - Backend: Firebase (Auth, Firestore, Storage)
                - - Build: Gradle Kotlin DSL
                 
                  - ## Setup
                 
                  - See SETUP.md for full instructions on running the project in Android Studio.
                 
                  - 1. Clone the repository
                    2. 2. Open in Android Studio and wait for Gradle sync
                       3. 3. Create a Firebase project and add google-services.json to /app
                          4. 4. Run on emulator or physical device
                            
                             5. ## Status
                            
                             6. In active development. See MVP-terv.md for the roadmap.
                            
                             7. ## License
                            
                             8. MIT
