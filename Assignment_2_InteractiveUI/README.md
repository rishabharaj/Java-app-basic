# Assignment 2: Make Your First Interactive UI Using Layouts

## Objective
Create a simple interactive UI with a Button that changes text when clicked.

## 1. activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:padding="16dp">

    <TextView
        android:id="@+id/tvMessage"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Click the button below"
        android:textSize="20sp"
        android:layout_marginBottom="24dp"/>

    <Button
        android:id="@+id/btnClickMe"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Click Me" />

</LinearLayout>
```

## 2. MainActivity.java
```java
package com.example.assignment2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private TextView tvMessage;
    private Button btnClickMe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find views by their IDs
        tvMessage = findViewById(R.id.tvMessage);
        btnClickMe = findViewById(R.id.btnClickMe);

        // Set click listener on the button
        btnClickMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMessage.setText("Button was clicked! Interactive UI works.");
            }
        });
    }
}
```

## Explanation
- **LinearLayout**: Arranges elements vertically (`android:orientation="vertical"`).
- **findViewById**: Used in Java to link the XML UI components to Java variables.
- **setOnClickListener**: Listens for user clicks on the button and executes the code inside `onClick()`.
