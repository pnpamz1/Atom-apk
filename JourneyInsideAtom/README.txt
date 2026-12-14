JOURNEY INSIDE THE ATOM — ANDROID PROJECT
Standard 9 Science | Hindi + English | Animated lessons | Notes | Quiz | Android Text-to-Speech

BUILD THE APK ONLINE — NO ANDROID STUDIO REQUIRED
1. Download and extract this ZIP.
2. Sign in to GitHub (or create a free account) and create a new repository.
3. Upload the CONTENTS of this extracted folder to the repository. Make sure the .github/workflows/build-apk.yml file is included. If uploading through the GitHub website, enable display of hidden files or upload the .github folder as well.
4. Open the repository's Actions tab.
5. Select “Build Android APK” on the left. If it has not run automatically, select “Run workflow”.
6. Wait for the workflow to finish successfully.
7. Open the completed workflow run, scroll to Artifacts, and download “JourneyInsideAtom-debug-apk”.
8. Extract the downloaded artifact ZIP. It contains app-debug.apk. Open that APK on your Android phone and allow installation from that source if Android asks.

VOICE
The app uses Android TextToSpeech with Hindi (India) locale. The actual voice and male voice availability depend on the speech engine and voices installed on the phone. Install/download Hindi voice data in Android text-to-speech settings if required.

OFFLINE
Lessons, diagrams/animations, notes and quiz are bundled locally and work offline. Speech may require installed offline Hindi voice data.

BUILD DETAILS
The GitHub Actions workflow uses Java 17, Gradle 8.7 and Android SDK Platform 35 to build a debug APK. This is a debug APK for personal testing, not a Play Store release-signed package. The workflow uploads the APK as a downloadable artifact; GitHub may require you to be signed in to access it.
