# Verdant

A native Jetpack Compose banking UI based on the supplied reference. All balances, transactions, names, and exchange rates are placeholder data.

## Run

Open this directory in Android Studio, allow Gradle sync, and run the `app` configuration on an Android 8.0+ device or emulator.

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

Requires Android SDK 36 and JDK 17 or newer. Set your SDK path in an untracked `local.properties`, or set `ANDROID_HOME`.

## Explore

- Swipe through the introduction, or tap **Get Started** / **Skip**.
- **Home:** hide the balance, browse transactions, search, open notifications, or preview a money action.
- **Analytics:** switch Spending / Income / Savings / Goals, select a month, and tap a trend bar.
- **Cards:** reveal card details and freeze the demo card.
- **Profile:** explore settings or replay the introduction.

The three reference screens have Android Studio `@Preview` functions. Phone content scrolls on smaller screens; wider windows use a navigation rail.

## Validation

```bash
./gradlew assembleDebug lintDebug
./gradlew connectedDebugAndroidTest
```

The instrumented test explores the reference screens, verifies balance visibility and analytics filters, freezes the demo card, and searches transactions. It also saves real Android screenshots to the app's external `files/screenshots` directory.

## Assets

Manrope is bundled under the SIL Open Font License; see [the font license](docs/Manrope-OFL.txt). The wallet illustration was generated for this project using the built-in image generation tool; [asset provenance and prompt](docs/assets.md) are included. Charts and the leaf mark are drawn with Compose Canvas. Interface icons use Material Icons.
