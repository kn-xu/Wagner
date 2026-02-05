# Wagner

Android e-reader library app (cause Michael keeps asking for it).

## Requirements

- **JDK 17+** (or latest LTS – 21 is fine; minimum required is 17)
- **Android SDK** (API 24+, compile 34)

Choose one of the two workflows below.

### Install JDK (Linux / macOS / Windows)

Use **JDK 17 or any newer version** (e.g. 21 LTS). The project works with the latest JDK.

**macOS**

- **Homebrew (latest):** `brew install openjdk`  
Or a specific version: `brew install openjdk@17` or `brew install openjdk@21`  
Add to your shell profile: `export JAVA_HOME=$(brew --prefix)/opt/openjdk/libexec/openjdk.jdk/Contents/Home` (or `openjdk@21`, etc.).
- **Manual:** [Adoptium (Eclipse Temurin)](https://adoptium.net/) – download the macOS `.pkg` for 17 or 21 LTS, run the installer. You usually don’t need to set `JAVA_HOME`; only set it if you have multiple JDKs or a tool can’t find the JDK.

**Linux**

- **Ubuntu/Debian:** `sudo apt update && sudo apt install openjdk-17-jdk` (or `openjdk-21-jdk` for latest LTS)
- **Fedora:** `sudo dnf install java-17-openjdk-devel` (or `java-21-openjdk-devel`)
- **Arch:** `sudo pacman -S jdk17-openjdk` (or `jdk-openjdk` for latest)
- **SDKMAN (any distro):** `sdk install java` (installs latest) or `sdk install java 21.0.1-tem`  
Then `sdk use java <version>`. Set `JAVA_HOME=$HOME/.sdkman/candidates/java/current` if needed.

**Windows**

- **Manual:** [Adoptium (Eclipse Temurin)](https://adoptium.net/) – download the Windows `.msi` for 17 or 21 LTS, run installer, set `JAVA_HOME` to the JDK path.
- **Chocolatey:** `choco install temurin17` or `choco install temurin21`
- **Winget:** `winget install EclipseAdoptium.Temurin.17.JDK` or `EclipseAdoptium.Temurin.21.JDK`  
Set `JAVA_HOME` in System Properties → Environment Variables.

**Check:** `java -version` and `javac -version` should show 17 or higher.

---

## With Android Studio

1. **Install** [Android Studio](https://developer.android.com/studio) (includes JDK and Android SDK).
2. **Open** the project: File → Open → select the Wagner folder. Let Gradle sync (downloads dependencies and creates the wrapper JAR if needed).
3. **Run** the app: green Run button, or **Run → Run 'app'**. Pick a device or start an emulator (Device Manager → Create Device).
4. **Build from terminal** (optional): in the project root, `./gradlew installDebug` or `./gradlew assembleDebug`.

Use Android Studio when you want the debugger (breakpoints), profilers, or the Device Manager GUI for emulators.

---

## Without Android Studio

1. **Install JDK (17+ or latest)**
  See [Install JDK](#install-jdk-linux--macos--windows) above. Set `JAVA_HOME` if your OS doesn’t pick it up automatically.
2. **Install Android command-line tools**
  - [Download SDK command-line tools](https://developer.android.com/studio#command-tools) (zip).  
  - Unzip, then run:  
  `bin/sdkmanager --install "platform-tools" "platforms;android-34" "build-tools;34.0.0" "emulator" "system-images;android-34;google_apis;arm64-v8a"`  
  - Set `ANDROID_HOME` to the SDK root (folder that contains `platform-tools`, `platforms`, etc.).
3. **Create the Gradle wrapper JAR (one-time)**
  The repo has `gradlew` and `gradle-wrapper.properties` but not the JAR. From the project root:
  - Install Gradle: `brew install gradle` (macOS) or [sdkman](https://sdkman.io/) / [gradle.org](https://gradle.org/install/).
  - Run: `gradle wrapper --gradle-version 8.9`  
   This creates `gradle/wrapper/gradle-wrapper.jar`. After that you only need `./gradlew`.
4. **Build and run**
  - Install on device/emulator: `./gradlew installDebug`
  - Build APK only: `./gradlew assembleDebug`  
  - APK output: `app/build/outputs/apk/debug/app-debug.apk`
5. **Emulator (optional)**
  - Create an AVD: `$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager create avd -n Pixel34 -k "system-images;android-34;google_apis;arm64-v8a" -d pixel_6`  
  - List AVDs: `emulator -list-avds`  
  - Start: `emulator -avd Pixel34`  
   Then run `./gradlew installDebug`.
6. **Logs**
  `adb logcat` (optionally filter by your app’s tag or package).

## Project structure

- **ui/library** – Library screen (start destination)
- **ui/reader** – Reader screen (route: `reader/{bookId}`)
- **ui/settings** – Settings screen
- **ui/navigation** – Compose Navigation routes and `WagnerNavHost`
- **data/db** – Room (to be added)
- **data/repo** – Repositories (to be added)
- **data/provider** – Library providers (to be added)
- **sync** – WorkManager sync (to be added)

## Routes


| Route             | Description       |
| ----------------- | ----------------- |
| `library`         | Start destination |
| `reader/{bookId}` | Reader for a book |
| `settings`        | Settings          |


