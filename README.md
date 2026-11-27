# UOL Help Desk — Lab Task: Implicit Intents (CS02310, Section S)

Muhammad Adeel · SAP ID 70144738 · BS Software Engineering, Fall 2026

Android app (Java, minSdk 24) built in two linked scenarios:

- **Scenario 1 – MainActivity:** logo, name field, 4 buttons. Website / Call Help Desk / Find Campus use implicit Intents through `openIntent()` (try–catch + Toast).
- **Scenario 2 – RequestActivity:** opened with an explicit Intent carrying the name (`EXTRA_NAME`). Validated phone (`^03[0-9]{9}$`) and link (adds `https://`) fields, opened through `openIntent()`.

Open the folder in Android Studio → Sync → Run.
