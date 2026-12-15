# IntentExample – Activities and Intents

**Author:** Ozodbek Tursunaliyev (student ID 57264) – Akademia WSB
**Stack:** Android Studio, Java, AGP 9.3.1 / Gradle 9.5.0, `minSdk 24`, `compileSdk 36`, package `pl.edu.intentexample`

## Features
| # | Requirement | Implementation |
|---|-------------|----------------|
| 1 | Launch MainActivity | `MainActivity` – title `TextView` + 3 buttons |
| 2 | Open SecondActivity with an **explicit** Intent | `new Intent(MainActivity.this, SecondActivity.class)` |
| 3 | Pass data between Activities | `putExtra("MESSAGE", ...)` / `getStringExtra("MESSAGE")` |
| 4 | Open a website with an **implicit** Intent | `ACTION_VIEW` + `https://www.android.com` |
| 5 | Optional: show location | `ACTION_VIEW` + `geo:50.3217,19.1949`, guarded by `resolveActivity()` |

## Source files
- [MainActivity.java](app/src/main/java/pl/edu/intentexample/MainActivity.java)
- [SecondActivity.java](app/src/main/java/pl/edu/intentexample/SecondActivity.java)
- [activity_main.xml](app/src/main/res/layout/activity_main.xml)
- [activity_second.xml](app/src/main/res/layout/activity_second.xml)
- [AndroidManifest.xml](app/src/main/AndroidManifest.xml) – registers both Activities and declares `<queries>` for `https` and `geo` (required on Android 11+ for `resolveActivity()` to see other apps)

## Screenshots (Pixel 6 emulator, API 34)
| Main | Explicit Intent → SecondActivity (with message) |
|---|---|
| ![main](docs/screenshots/01_main.png) | ![second](docs/screenshots/02_second_explicit.png) |

| Implicit Intent → browser | Implicit Intent (geo:) → Google Maps |
|---|---|
| ![web](docs/screenshots/03_website_implicit.png) | ![map](docs/screenshots/04_location_implicit.png) |

## Explicit vs. implicit Intent
An **explicit Intent** names the exact component that must handle it (here the class `SecondActivity`). Android delivers it directly to that class and no other app can intercept it.

An **implicit Intent** does not name a component. It states an *action* (`ACTION_VIEW`) and *data* (a URI), and Android finds an installed component whose intent filters match. If several match, the user chooses one; if none match, nothing can handle it, hence the `resolveActivity()` check.

## Control question
*Why is an explicit Intent appropriate for launching a specific Activity inside your own app, while an implicit Intent can be used to open a web page?*

`SecondActivity` is part of our own application: we know its class, it is guaranteed to exist, and it must be the one that runs, so naming it is both the simplest and the safest way (it is also not exported, so outside apps cannot start it). A web page, on the other hand, is not something our app implements. We only know *what* we want (view this URL), not *who* should do it – the user might use Chrome, Firefox or another browser. Using an implicit Intent lets Android pick a suitable app, so our app needs no browser code, works with whichever browser is installed, and respects the user's default choice.

## Build and run
Open the folder in Android Studio and press **Run**, or:
```
gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
