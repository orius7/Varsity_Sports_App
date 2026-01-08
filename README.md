## **Table of Contents**

1. Project Description

2. Key Features

3. How This README Helps

4. Project Structure

   * Root-Level Files

   * app/ Module

     * app/src/main/java/com/example/capstone

       * API and Networking

       * Models

       * Pages (UI Screens)

       * UI Theme

       * Backend API Reference File

     * app/src/main/res

     * Gradle & Build Configuration

5. Setup & Installation

6. Building & Running

7. Usage & Navigation

8. Contributing

9. Contact

---

## **Project Description**

**Varsity Sports Show** is an Android application designed to bring live-streamed and archived high school and college varsity sports directly to users. The app targets:

* **Fans and Families**: who want to follow live games in real time.

* **Coaches and Athletes**: who wish to review past performances or share game highlights.

* **Community Members**: who want a one-stop hub for local sports events, schedules, and results.

Through a simple, intuitive UI built with Jetpack Compose, Varsity Sports Show offers:

* **Live Streaming** of ongoing matches (via embedded video player).

* **Archived Games**: browse past match recordings, complete with scores and dates.

* **User Accounts**: sign up, log in, manage profiles, change/reset passwords.

* **Subscription Management**: subscribe/unsubscribe to premium content.

* **Informational Pages**: About Us, Contact Us, Terms of Service, Privacy & Security.

Behind the scenes, the app communicates with a backend (hosted on Azure) via a set of RESTful endpoints. Networking is handled through Retrofit. Data models correspond to the backend’s request/response payloads.

---

## **Key Features**

* **Live Stream Section**

  * Stream a live game using ExoPlayer.

  * View current game scores, team logos, and timer.

* **Archive Section**

  * Display a searchable list of past games (“ArchivePage”).

  * Tap on a past game to watch its recording and see final score details.

* **User Authentication**

  * **Sign Up / Log In** screens with email/password.

  * **Password Recovery**: Request a reset link and set a new password.

  * **Change Password**: Validate current credentials before allowing password changes.

* **Profile & Settings**

  * **ProfilePage**: View and edit user information (email, name, etc.).

  * **AccountSettingsPage**: Modify or manage account details.

  * **NotificationSettingsPage**: Manage notification preferences for the app.

  * **PrivacyAndSecurityPage** & **TermsOfServicePage**: Informational pages showing app policies.

* **Subscription Management**

  * Select and change subscription plans.

  * View current subscription status under **ManageSubscriptionPage**.

* **Support & Info**

  * **ContactUsPage**: Reach out to support or media inquiries.

  * **AboutUsPage**: Learn about the team and mission behind Varsity Sports Show.

* **General Navigation**

  * **HomePage**: Main dashboard with quick links to “Live,” “Archive,” “Games,” and “More” sections.

  * **GamesPage**: List of all scheduled games (with filters by sport).

  * **MorePage**: Links to informational pages and sign-out option.

---

## **How This README Helps**

A README is often the first thing a developer or stakeholder reads. It:

* **Communicates Vision**: Ensures everyone understands the app’s purpose and scope.

* **Documents Structure**: Maps out where to find code for networking, UI, or data models.

* **Speeds Onboarding**: Saves time for new team members by providing clear instructions on building, running, and modifying the app.

* **Serves as Reference**: Helps you revisit the project months later and recall “why” and “how” certain files exist.

As you read on, refer to the “Project Structure” section to see each file’s role.

---

## **Project Structure**

Below is a high-level view of the repository. Each file and folder is described in terms of its purpose and importance.

/  
├─ .gitignore  
├─ build.gradle.kts  
├─ gradle/  
├─ gradle.properties  
├─ gradlew  
├─ gradlew.bat  
├─ local.properties  
├─ settings.gradle.kts  
└─ app/  
   ├─ build.gradle.kts  
   ├─ src/  
   │  ├─ main/  
   │  │  ├─ AndroidManifest.xml  
   │  │  ├─ java/com/example/capstone/  
   │  │  │  ├─ ApiClient.kt  
   │  │  │  ├─ RetrofitInstance.kt  
   │  │  │  ├─ AboutUsPage.kt  
   │  │  │  ├─ AccountSettingsPage.kt  
   │  │  │  ├─ ArchivePage.kt  
   │  │  │  ├─ ChangePasswordPage.kt  
   │  │  │  ├─ ContactUsPage.kt  
   │  │  │  ├─ GamesPage.kt  
   │  │  │  ├─ HomePage.kt  
   │  │  │  ├─ LivePage.kt  
   │  │  │  ├─ LogInPage.kt  
   │  │  │  ├─ ManageSubscriptionPage.kt  
   │  │  │  ├─ MorePage.kt  
   │  │  │  ├─ PrivacyAndSecurityPage.kt  
   │  │  │  ├─ ProfilePage.kt  
   │  │  │  ├─ ResetPasswordPage.kt  
   │  │  │  ├─ TermsOfServicePage.kt  
   │  │  │  ├─ UserData.kt  
   │  │  │  ├─ zz\_backend\_API\_list.json  
   │  │  │  ├─ models/  
   │  │  │  │  ├─ AbpResponse.kt  
   │  │  │  │  ├─ EmailModels.kt  
   │  │  │  │  ├─ LiveStreamModels.kt  
   │  │  │  │  ├─ LoginModels.kt  
   │  │  │  │  ├─ ProfileModels.kt  
   │  │  │  │  ├─ SignupModels.kt  
   │  │  │  └─ ui/  
   │  │  │     └─ theme/  
   │  │  │        ├─ Color.kt  
   │  │  │        ├─ Theme.kt  
   │  │  │        └─ Type.kt  
   │  │  └─ res/  
   │  │     ├─ drawable/       (icons, logos, image assets)  
   │  │     ├─ layout/         (automatically generated Compose previews, if any)  
   │  │     ├─ mipmap-\*/       (launcher icons)  
   │  │     ├─ navigation/     (navigation graph XML for Compose)  
   │  │     ├─ values/         (colors.xml, strings.xml, themes.xml, etc.)  
   │  │     └─ xml/            (backup rules, data extraction rules)  
   │  └─ test/                 (unit tests)  
   └─ build/                   (Gradle build artifacts, autogenerated)

Below is a deeper dive into the most important pieces:

---

### **Root-Level Files**

* **`build.gradle.kts` (Project)**

  * Defines top-level Gradle configuration (plugin versions, repositories).

  * Includes the Kotlin DSL for Gradle builds.

* **`settings.gradle.kts`**

  * Lists project modules (in this case, `:app`).

  * Ensures Gradle knows which subproject(s) exist.

* **`gradle.properties` & `local.properties`**

  * Hold global build settings (e.g., `org.gradle.jvmargs`).

  * `local.properties` stores SDK path and local build variables like `BASE_URL` for API.

* **`gradlew` / `gradlew.bat` & `gradle/wrapper/`**

  * Gradle Wrapper scripts and JARs, ensuring a consistent Gradle version across machines.

---

### **app/ Module**

This is where all of the Android app code and resources live. Building this module produces the final APK.

#### **1\. `app/src/main/java/com/example/capstone/`**

* **`ApiClient.kt`**

  * Responsible for defining Retrofit’s base configuration (e.g., `BASE_URL` injection).

  * Creates a singleton Retrofit client that all networking calls share.

* **`RetrofitInstance.kt`**

  * Exposes a static instance of Retrofit (or an API service interface).

  * Ensures one consistent Retrofit builder across all network calls.

* **`zz_backend_API_list.json`**

  * A JSON manifest of all backend endpoints (provided by the backend team).

  * Useful as a quick reference—each endpoint’s path, request payload, and response schema.

* **`UserData.kt`**

  * Holds local user session data (e.g., `userId`, `accessToken`, `refreshToken`).

  * Used to persist and retrieve user authentication state in memory or local storage.

* **`models/`**  
   Contains all the data classes (Kotlin `data class`) mapping request/response JSON for Retrofit:

  * **`LoginModels.kt`**

    * Defines `LoginRequest` (email/password) and `LoginResponse` (e.g., JWT token, user info).

    * Used by `LogInPage` to send credentials and parse the server’s response.

  * **`SignupModels.kt`**

    * Data classes for user registration (e.g., name, email, password).

    * Used by the “Sign Up” flow (if implemented) to onboard new users.

  * **`ProfileModels.kt`**

    * Models specific to user profiles (e.g., `ProfileRequest`, `ProfileResponse`).

    * Used by `ProfilePage` to fetch and update user details.

  * **`EmailModels.kt`**

    * Defines payloads for sending or verifying emails during password reset.

    * Used by `ResetPasswordPage` for “Request Recovery Link” and “Set New Password.”

  * **`LiveStreamModels.kt`**

    * Contains objects/DTOs to request live stream URLs, game details, or status.

    * Used by `LivePage` to display live streaming data.

  * **`AbpResponse.kt`**

    * General “ABP” (ASP.NET Boilerplate) response wrapper—often includes `success`, `error` metadata.

    * Reused by many API calls throughout the app.

* **`ui/theme/`**

  * **`Color.kt`**: Defines the app’s color palette (primary, secondary, onPrimary, etc.).

  * **`Type.kt`**: Sets typography styles (fonts, sizes, weights).

  * **`Theme.kt`**: Assembles Material theme definitions; wraps Composables in the correct color and typography.

---

#### **2\. Pages (UI Screens)**

Each `*.kt` file in `java/com/example/capstone/` (outside of `models` and `ui/theme`) represents a single Compose screen or “Page.” Their roles are:

* **`HomePage.kt`**

  * Entry point after login.

  * Displays button cards or icons linking to “Live,” “Archive,” “Games,” and “More” sections.

* **`LivePage.kt`**

  * Shows currently live games.

  * Embeds ExoPlayer for streaming (calls API via `LiveStreamModels`).

  * Displays real-time scores and relevant game info (team logos, timer).

* **`ArchivePage.kt`**

  * Lists past games (with pagination or lazy loading).

  * Allows searching/filtering by team name or date.

  * Tapping an archived game plays its recording and shows final scores.

* **`GamesPage.kt`**

  * Displays scheduled games.

  * Optionally allows filters by sport type (e.g., football, basketball).

  * May link to “Live” if a game is currently in progress.

* **`LogInPage.kt`**

  * Email/password form.

  * Calls `ApiClient.login(...)` via Retrofit.

  * Handles navigation to sign-up or password recovery if needed.

* **`ResetPasswordPage.kt`**

  * Two-step flow:

    * **Request Recovery Link**: User enters email → API sends reset link.

    * **Set New Password**: User pastes code/email link to set a new password.

  * Shows relevant success/failure messages (e.g., “Check your email”).

* **`ChangePasswordPage.kt`**

  * Inside an authenticated session.

  * User enters current password \+ new password.

  * Verifies current credentials before updating to new password via API.

* **`ProfilePage.kt`**

  * Displays and edits user details (name, email, profile picture).

  * Fetches existing profile via `ProfileModels` and updates via `ApiClient`.

* **`AccountSettingsPage.kt`**

  * Let’s user verify email, configure two-factor (if implemented), and edit account details.

  * Uses a combination of `AccountSettings` API endpoints to fetch/update.

* **`ManageSubscriptionPage.kt`**

  * Shows current subscription plan (Free, Premium, etc.).

  * Allows upgrades or cancellations via Stripe or backend subscription API.

* **`MorePage.kt`**

  * Acts as a “drawer” or extra menu.

  * Contains links to:

    * **`AboutUsPage.kt`**: Team mission, contact info, logo.

    * **`NotificatioSettingsPage.kt`**: Manage notification preferences.

    * **`PrivacyAndSecurityPage.kt`**: Privacy policy, data encryption info.

    * **`TermsOfServicePage.kt`**: Legal terms, user rights, disclaimers.

* **`AboutUsPage.kt` / `ContactUsPage.kt` / `PrivacyAndSecurityPage.kt` / `TermsOfServicePage.kt`**

  * Static informational pages.

  * Show text, images, or links that describe company background, legal notices, or how to reach out.

---

#### **3\. app/src/main/res/**

* **`drawable/`**

  * Stores all PNG, WebP, or XML vector assets. For example:

    * `ic_varsitybanner.png`: App banner/logo.

    * `ic_sponsorbanner.png`: Sponsor ad banner.

    * Team logos or game thumbnails (`ic_footballgamethumbnail.png`).

* **`mipmap-*/`**

  * Launcher icons in various densities (`mdpi`, `hdpi`, `xhdpi`, etc.).

* **`layout/`** (empty or autogenerated for Compose; typically not used for XML in a pure Compose project).

* **`navigation/`**

  * Contains the Navigation Graph XML (`nav_graph.xml`), defining all composable destinations and routes.

* **`values/`**

  * **`colors.xml`**: Color palette references.

  * **`strings.xml`**: All user-visible strings (UI labels, error messages).

  * **`themes.xml`**: Application theme settings (light/dark variants).

  * **`varsity_launcher_icon_background.xml`**: XML defining the adaptive icon background.

* **`xml/`**

  * **`backup_rules.xml`** & **`data_extraction_rules.xml`**: Used for Android Auto backup and data restoration rules.

---

### **Gradle & Build Configuration**

* **`app/build.gradle.kts`**

  * Contains module-level dependencies (Retrofit, Coroutines, Compose, ExoPlayer, etc.).

  * Configuration for Android SDK versions (`compileSdk`, `minSdk`, `targetSdk`).

  * Plugins: `com.android.application`, `kotlin-android`, `kotlin-kapt`, etc.

* **`gradle.properties`**

  * Global Gradle settings (e.g., `kotlin.code.style=official`).

* **`local.properties`**

  * Usually includes `sdk.dir=...` to point to the Android SDK and other local variables like `BASE_URL` for the backend.

---

## **Setup & Installation**

1. **Prerequisites**

   * **Android Studio Arctic Fox (or newer)** with Kotlin and Compose support.

   * **JDK 11** (bundled with Android Studio).

   * **Android SDK Platforms** (API 24+) installed in SDK Manager.

   * A device or emulator running **Android 7.0 (Nougat, API 24\)** or above.

2. **Clone the Repository**

    git clone https://github.com/\<YourUsername\>/Capstone.git  
   cd VarsitySportsShowApp  
3. **Configure `local.properties`**  
    In the project root, open (or create) `local.properties` and add:

    sdk.dir=/Users/you/Library/Android/sdk  
   BASE\_URL=https\\://vss-backend-api-fmbjgachhph9byce.westus2-01.azurewebsites.net/  
4. **Sync Gradle**

   * Open the project in Android Studio.

   * When prompted, click “Sync Now” to download dependencies.

5. **Verify Dependencies**  
    Ensure the following libraries are included under `app/build.gradle.kts`:

 implementation("androidx.compose.ui:ui:\<version\>")  
implementation("androidx.compose.material:material:\<version\>")  
implementation("androidx.navigation:navigation-compose:\<version\>")  
implementation("com.squareup.retrofit2:retrofit:\<version\>")  
implementation("com.squareup.retrofit2:converter-gson:\<version\>")  
implementation("com.google.accompanist:accompanist-coil:\<version\>")   // For images  
implementation("com.google.android.exoplayer:exoplayer:\<version\>")  
// Add any other dependencies as needed

6. 

---

## **Building & Running**

1. **Build the APK**

   * In Android Studio: **Build → Make Project** (⌘F9 on macOS or Ctrl+F9 on Windows/Linux).

Or via command line:

 ./gradlew clean assembleDebug

*   
2. **Run on Emulator / Device**

   * Connect a USB-debuggable Android device, or launch an emulator (Pixel 4 or similar).

   * In Android Studio: Select the target, then click **Run ‘app’** (green ▶).

3. **Log In / Sign Up**

   * On first launch, you’ll be greeted by the **LogInPage**.

   * If you don’t have an account, tap “Sign Up” (if sign-up flow is implemented) or use provided test credentials.

   * After logging in, you’ll land on **HomePage**.

---

## **Usage & Navigation**

* **HomePage**

  * Shows a dashboard:

    * **Live**: Tap to view currently streaming games.

    * **Archive**: Browse and search past games.

    * **Games**: See upcoming and ongoing game schedules.

    * **More**: Access informational pages and sign-out.

* **LivePage**

  * Streams active matches using ExoPlayer.

  * Displays real-time stats (scoreboard, timer).

  * “Archive Game” button (for admins or coaches) can move a live game into the archive without interrupting streaming.

* **ArchivePage**

  * Displays a scrollable list of archived games.

  * Search bar filters by team names or dates.

  * Tapping a game card opens a player to watch the recording.

* **GamesPage**

  * Lists upcoming games grouped by sport (Football, Basketball, etc.).

  * If a game goes live, its entry may redirect you to **LivePage**.

* **User Profile & Settings**

  * **ProfilePage**: Edit name, display picture, contact info.

  * **AccountSettingsPage**: Verify email, edit account details.

  * **ChangePasswordPage**: Change your password after providing current credentials.

  * **ResetPasswordPage**: (If you forget your password) request a recovery link, then enter a new password.

* **ManageSubscriptionPage**

  * Upgrade or downgrade subscription tiers.

  * Displays current plan and next billing date.

* **MorePage**

  * Links to:

    * **AboutUsPage** (Team mission & details)

    * **NotificationSettingsPage** (Enable/disable push notifications)

    * **ContactUsPage** (Submit feedback or support requests)

    * **TermsOfServicePage** (Legal terms)

    * **PrivacyAndSecurityPage** (Data privacy and compliance)

---

## **Contributing**

Thank you for your interest in contributing to **Varsity Sports Show**\! Here’s how to get started:

1. **Fork the repository** on GitHub.

2. **Create a new branch** for your feature or bug fix:

    git checkout \-b feature/feature-name

3. **Implement changes** in Kotlin (Compose) or other relevant files.

4. **Write unit tests** (if applicable) under `app/src/test/java/com/example/capstone/`.

5. **Commit and push** your branch:

   git add .  
   git commit \-m "Add feature X or Fix bug Y"  
   git push origin feature/feature-name  
6. Open a **Pull Request**. Provide a clear description of what your code does, references to any existing issues, and testing steps.

Please follow the existing code style (Kotlin conventions, Compose best practices) and update this README if you add new high-level features or change folder structures.

---

## **Contact**

If you have any questions, feel free to reach out at: [info@varsitysportsshow.com](mailto:info@varsitysportsshow.com)
