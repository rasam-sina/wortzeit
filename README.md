# Wortzeit

Practice German in the time it takes to order a coffee. This standalone Android demo pairs 24 German nouns and verbs with everyday sentences, English translations and a short recall exercise.

<p align="center">
  <img src="screenshots/library.png" width="31%" alt="English vocabulary list for At the café with a cup of coffee and 12 cards">
  <img src="screenshots/study.png" width="31%" alt="Study card for bestellen with its three principal forms and a sentence about ordering tea">
  <img src="screenshots/recall.png" width="31%" alt="Recall exercise for die Rechnung asking for the meaning and plural">
</p>

## Try a short session

1. Open **At the café** and choose **bestellen**. The card shows how the verb changes in the present, simple past and perfect.
2. Tap the speaker beside *Mia bestellt einen Tee.* to hear the word in context. Audio uses an installed offline German voice.
3. Switch to **Recall**, then tap **Next**. Try to remember the meaning and plural of *die Rechnung* before revealing the answer.
4. Tap **Mark as learned** when you feel ready. The next session starts with the first unmarked card in that set.

For a second session, try [Around town](screenshots/town.png). Practice asking for directions, crossing a street and changing trains.

## How it works

The demo uses Kotlin, Jetpack Compose and Material 3. It runs offline without an account or a backend. The app requests no internet permission.

| Part | Design choice |
| --- | --- |
| [Vocabulary](app/src/main/java/dev/wortzeit/demo/Deck.kt) | Two original sets of 12 cards. Stable IDs keep progress independent of spelling changes. |
| [Library](app/src/main/java/dev/wortzeit/demo/Library.kt) | A lazy list lets learners start a session or jump straight to any card. |
| [Practice](app/src/main/java/dev/wortzeit/demo/Study.kt) | Study and Recall share the same card. Each new recall prompt hides the answer again. |
| [Progress and audio](app/src/main/java/dev/wortzeit/demo/MainActivity.kt) | Learned IDs stay in local preferences. A speaker button passes the selected text to the device’s speech engine. |
| [Illustrations](app/src/main/java/dev/wortzeit/demo/Illustration.kt) | Compose Canvas draws both scenes at the available display size. |

## Run locally

Use JDK 17, Android SDK Platform 36 and a device or emulator running Android 8.0 or later. Open the project in Android Studio or set `ANDROID_HOME` and use the included Gradle wrapper. The first build needs internet access to download dependencies.

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest
./gradlew :app:installDebug
```

On Windows use `.\gradlew.bat`. The app appears as **Wortzeit Demo**. For pronunciation, install a German voice in the device’s text-to-speech settings.

## Tests

The [unit tests](app/src/test/java/dev/wortzeit/demo/DeckTest.kt) check card identities, topic balance and grammar fields. The [Compose tests](app/src/androidTest/java/dev/wortzeit/demo/PracticeTest.kt) cover hidden answers, activity recreation, learned status and navigation within a topic. Run them with a connected emulator.

```sh
./gradlew :app:connectedDebugAndroidTest
```

Screenshots were captured on an Android 16 emulator using the English interface.

## Rights

This standalone portfolio demo uses its own sample content. All rights in the original code, text and illustrations are reserved. See [LICENSE](LICENSE) for details and third-party notices.
