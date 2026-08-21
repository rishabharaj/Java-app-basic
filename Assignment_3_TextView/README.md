# Assignment 3: Working with TextView Elements

## Objective
Demonstrate how to manipulate and style `TextView` dynamically through Java code (changing colors, size, and text).

## 1. activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:padding="20dp">

    <TextView
        android:id="@+id/tvDynamic"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Original Text"
        android:textSize="18sp"
        android:layout_marginBottom="30dp"/>

    <Button
        android:id="@+id/btnChangeStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Change Text Style" />

</LinearLayout>
```

## 2. MainActivity.java
```java
package com.example.assignment3;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvDynamic = findViewById(R.id.tvDynamic);
        Button btnChangeStyle = findViewById(R.id.btnChangeStyle);

        btnChangeStyle.setOnClickListener(v -> {
            // Modify TextView properties dynamically
            tvDynamic.setText("Styled Text via Java!");
            tvDynamic.setTextColor(Color.RED);
            tvDynamic.setTextSize(28f); // Sets size to 28sp
            tvDynamic.setTypeface(null, Typeface.BOLD_ITALIC);
        });
    }
}
```

## Explanation
- **setTextColor()**: Changes the text color dynamically using Android's `Color` class.
- **setTextSize()**: Adjusts the font size in floating point (sp).
- **setTypeface()**: Changes the font style (e.g., Bold, Italic).
- This shows how UI elements can be completely manipulated at runtime without changing the XML.
