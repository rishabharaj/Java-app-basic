# Assignment 1: Install Android Studio and Run Hello World

## Objective
Learn how to create a basic Android project and display "Hello World!" on the screen.

## 1. activity_main.xml (Layout File)
This file defines the User Interface. We use a simple `RelativeLayout` to center a `TextView` on the screen.
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Hello World!"
        android:layout_centerInParent="true"
        android:textSize="24sp"
        android:textStyle="bold"/>

</RelativeLayout>
```

## 2. MainActivity.java (Java Code)
This is the main entry point of the app. It loads the layout we defined above.
```java
package com.example.assignment1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This links the Java file with the XML layout
        setContentView(R.layout.activity_main);
    }
}
```

## Explanation
- `onCreate()`: This is the first method called when the app starts.
- `setContentView()`: Renders the UI design created in `activity_main.xml`.
- The `TextView` element in XML is used to display text.
