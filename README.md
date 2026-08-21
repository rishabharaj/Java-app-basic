# 📱 Android Java App Assignment Suite

[![Android](https://img.shields.io/badge/Platform-Android-green?style=for-the-badge&logo=android)](https://developer.android.com/)
[![Language](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk)](https://www.java.com/)
[![IDE](https://img.shields.io/badge/IDE-Android%20Studio-blue?style=for-the-badge&logo=androidstudio)](https://developer.android.com/studio)
[![License](https://img.shields.io/badge/License-MIT-purple?style=for-the-badge)](LICENSE)

Welcome to the **Android Java App Assignment Suite** repository! This repository contains a step-by-step curriculum of 10 hands-on Android mobile application development assignments written in **Java**.

Each assignment focuses on fundamental Android development concepts, ranging from basic UI components and activity lifecycle management to implicit intents, styled themes, input pickers, menus, and custom drawables.

---

## 🚀 Repository Structure

```
Java-app-basic/
├── 📁 Assignment_1_HelloWorld          # App initialization & basic UI layout
├── 📁 Assignment_2_InteractiveUI        # Counter app, Toast notifications, Click events
├── 📁 Assignment_3_TextView             # Scrollable views & dynamic text styling
├── 📁 Assignment_4_IntentsNavigation    # Explicit Intents & Multi-Activity data transfer
├── 📁 Assignment_5_ActivityLifecycle    # Activity lifecycle callbacks & Logcat monitoring
├── 📁 Assignment_6_ImplicitIntents      # Web browser & dialer integration via implicit intents
├── 📁 Assignment_7_InputsAlerts         # Input control types, CheckBoxes & Alert Dialogs
├── 📁 Assignment_8_OptionsMenu          # Action bar options menu & menu item click handlers
├── 📁 Assignment_9_StylesThemes         # Custom XML drawables, rounded buttons & global styles
└── 📁 Assignment_10_ListsCardsColors    # Lists, card layouts, and color resource integration
```

---

## 📚 Curriculum & Assignment Breakdown

| # | Assignment Name | Key Android Concepts Covered | Core Components |
|---|---|---|---|
| 01 | **[HelloWorld](./Assignment_1_HelloWorld)** | Layout creation, `TextView`, XML layout structure | `TextView`, `LinearLayout` |
| 02 | **[InteractiveUI](./Assignment_2_InteractiveUI)** | Event listeners, counter state, Toast messages | `Button`, `Toast`, `OnClickListener` |
| 03 | **[TextView](./Assignment_3_TextView)** | Scrollable text views, dynamic text formatting | `ScrollView`, `TextView` |
| 04 | **[IntentsNavigation](./Assignment_4_IntentsNavigation)** | Explicit Intents, multi-screen navigation, `Intent.putExtra()` | `Intent`, `SecondActivity`, `getIntent()` |
| 05 | **[ActivityLifecycle](./Assignment_5_ActivityLifecycle)** | Android Lifecycle stages, Logcat tracking | `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy` |
| 06 | **[ImplicitIntents](./Assignment_6_ImplicitIntents)** | System intent triggers (`ACTION_VIEW`, `ACTION_DIAL`) | `Uri.parse()`, `Intent.ACTION_VIEW`, `ACTION_DIAL` |
| 07 | **[InputsAlerts](./Assignment_7_InputsAlerts)** | Keyboards (`inputType="phone"`), `CheckBox`, Modal Dialogs | `EditText`, `CheckBox`, `AlertDialog.Builder` |
| 08 | **[OptionsMenu](./Assignment_8_OptionsMenu)** | Toolbar menu inflation & event handling | `Menu`, `MenuItem`, `onCreateOptionsMenu()`, `onOptionsItemSelected()` |
| 09 | **[StylesThemes](./Assignment_9_StylesThemes)** | XML Drawables, custom rounded buttons, theme styles | `shape`, `corners`, `@style/MyCustomTextStyle`, `themes.xml` |
| 10 | **[ListsCardsColors](./Assignment_10_ListsCardsColors)** | Structured card UI, color palettes, list displays | `CardView`, `ListView` / `RecyclerView`, `colors.xml` |

---

## 🛠️ Assignment Highlights & Code Samples

### 📱 1. Explicit Intent Navigation (Assignment 4)
Passing data seamlessly between two distinct Activities:
```java
// Main Activity: Sending Data
Intent intent = new Intent(MainActivity.this, SecondActivity.class);
intent.putExtra("USER_NAME", "Rishabh");
startActivity(intent);

// Second Activity: Receiving Data
String name = getIntent().getStringExtra("USER_NAME");
```

---

### 🌐 2. Implicit Intents (Assignment 6)
Launching system apps such as the default Web Browser or Phone Dialer:
```java
// Launch Web Browser
Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
startActivity(webIntent);

// Open Phone Dialer
Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:1234567890"));
startActivity(dialIntent);
```

---

### 🔔 3. Alert Dialogs & Input Controls (Assignment 7)
Displaying native modal popups based on user input validation:
```java
new AlertDialog.Builder(this)
    .setTitle("Terms Agreed")
    .setMessage("Thank you for accepting the terms and conditions!")
    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
    .show();
```

---

### 🎨 4. Custom XML Drawables & Styling (Assignment 9)
Creating rounded button backgrounds natively with XML drawables (`res/drawable/custom_button.xml`):
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="rectangle">
    <solid android:color="#4CAF50" />
    <corners android:radius="16dp" />
    <padding android:left="20dp" android:right="20dp" android:top="10dp" android:bottom="10dp" />
</shape>
```

---

## 🛠️ How to Run Projects in Android Studio

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/rishabharaj/Java-app-basic.git
   ```

2. **Open in Android Studio:**
   - Launch **Android Studio**.
   - Click **Open** and select any specific assignment subfolder (e.g., `Assignment_1_HelloWorld`).

3. **Sync Gradle & Run:**
   - Allow Gradle to sync dependencies.
   - Click **Run** (`Shift + F10`) or select an Emulator / connected Android physical device.

---

## 💻 Tech Stack & Requirements

- **Language:** Java 8+ / JDK 11+
- **Min SDK:** Android 7.0 (API Level 24)
- **Target SDK:** Android 14 / 15 (API Level 34 / 35)
- **Build System:** Gradle (AGP 8.x)
- **Development Tool:** Android Studio Jellyfish / Koala / Ladybug or newer

---

## 👤 Author

**Rishabh Raj**  
- GitHub: [@rishabharaj](https://github.com/rishabharaj)

---

## 📄 License

This repository is licensed under the [MIT License](LICENSE). Feel free to use this code for learning and educational purposes!
