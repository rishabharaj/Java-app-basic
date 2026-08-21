# Assignment 9: Drawables, Styles, and Themes

## Objective
Learn how to style Android apps by defining custom shapes (Drawables) and applying global Styles and Themes.

## 1. Custom Button Drawable (`res/drawable/custom_button.xml`)
Create this file in the `res/drawable` folder to make a button with rounded corners.
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android"
    android:shape="rectangle">
    <solid android:color="#4CAF50" />
    <corners android:radius="16dp" />
    <padding android:left="20dp" android:right="20dp" android:top="10dp" android:bottom="10dp" />
</shape>
```

## 2. activity_main.xml
Use the custom drawable on a Button.
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:gravity="center" android:orientation="vertical">

    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Styled Button"
        android:textColor="#FFFFFF"
        android:background="@drawable/custom_button" />

    <TextView
        style="@style/MyCustomTextStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Styled via themes.xml"
        android:layout_marginTop="20dp" />
</LinearLayout>
```

## 3. Custom Style (`res/values/themes.xml`)
Add this style block inside your existing `<resources>` tag in `themes.xml`.
```xml
    <style name="MyCustomTextStyle" parent="TextAppearance.AppCompat">
        <item name="android:textSize">22sp</item>
        <item name="android:textStyle">italic</item>
        <item name="android:textColor">#FF5722</item>
    </style>
```

## Explanation
- **Drawables** let us define scalable vector shapes (like rounded corners and borders) natively in XML.
- **Styles** allow us to group UI properties (like font size, color) into a single name (`MyCustomTextStyle`) that can be applied to multiple views, ensuring consistency and saving code.
