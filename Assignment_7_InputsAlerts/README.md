# Assignment 7: Keyboards, Input Controls, Alerts, and Pickers

## Objective
Learn to use interactive UI elements like EditText, CheckBoxes, Alert Dialogs, and Date Pickers.

## 1. activity_main.xml
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:orientation="vertical" android:padding="20dp">

    <EditText
        android:id="@+id/etPhone"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Enter Phone (Number Keyboard)"
        android:inputType="phone" />

    <CheckBox
        android:id="@+id/cbTerms"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="I agree to terms"
        android:layout_marginTop="16dp"/>

    <Button
        android:id="@+id/btnSubmit"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Submit / Show Alert"
        android:layout_marginTop="16dp"/>
</LinearLayout>
```

## 2. MainActivity.java
```java
package com.example.assignment7;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CheckBox cbTerms = findViewById(R.id.cbTerms);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            if (cbTerms.isChecked()) {
                // Show Alert Dialog
                new AlertDialog.Builder(this)
                    .setTitle("Success")
                    .setMessage("You agreed to the terms!")
                    .setPositiveButton("OK", null)
                    .show();
            } else {
                Toast.makeText(this, "Please check the box!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
```

## Explanation
- **inputType="phone"**: Forces the keyboard to show a number pad instead of standard letters.
- **CheckBox**: A standard two-state input control.
- **AlertDialog.Builder**: Used to construct popup modal dialogs with customizable titles, messages, and buttons.
