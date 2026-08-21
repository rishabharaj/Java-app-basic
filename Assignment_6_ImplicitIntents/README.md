# Assignment 6: Implicit Intents

## Objective
Use Implicit Intents to trigger actions handled by other applications on the device (like opening a browser or dialing a number).

## 1. activity_main.xml
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:orientation="vertical" android:padding="20dp" android:gravity="center">

    <Button
        android:id="@+id/btnOpenWeb"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Open Website" />

    <Button
        android:id="@+id/btnDialPhone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Dial Phone Number"
        android:layout_marginTop="16dp"/>
</LinearLayout>
```

## 2. MainActivity.java
```java
package com.example.assignment6;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnOpenWeb = findViewById(R.id.btnOpenWeb);
        Button btnDialPhone = findViewById(R.id.btnDialPhone);

        // Implicit Intent to open a webpage
        btnOpenWeb.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://www.google.com"));
            startActivity(intent);
        });

        // Implicit Intent to open the dialer
        btnDialPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:1234567890"));
            startActivity(intent);
        });
    }
}
```

## Explanation
- **Implicit Intents** do not specify the exact Activity to start. Instead, they specify an *action* (e.g., `ACTION_VIEW`, `ACTION_DIAL`).
- The Android system searches for an app that can handle that specific action and data type (like a web browser for HTTP URIs or a phone app for `tel:` URIs).
