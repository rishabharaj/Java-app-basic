# Assignment 4: Activities, Intents, Extras, and Navigation

## Objective
Learn how to navigate from one screen (Activity) to another and pass data between them using Intents and Extras.

## 1. activity_main.xml (First Screen)
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:orientation="vertical" android:padding="20dp" android:gravity="center">

    <EditText
        android:id="@+id/etName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Enter your name" />

    <Button
        android:id="@+id/btnNextActivity"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Go to Next Screen"
        android:layout_marginTop="20dp"/>
</LinearLayout>
```

## 2. MainActivity.java
```java
package com.example.assignment4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etName = findViewById(R.id.etName);
        Button btnNextActivity = findViewById(R.id.btnNextActivity);

        btnNextActivity.setOnClickListener(v -> {
            String userName = etName.getText().toString();
            
            // Create Intent to navigate to SecondActivity
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            // Pass data using Extras
            intent.putExtra("USER_NAME", userName);
            startActivity(intent); // Navigate
        });
    }
}
```

## 3. activity_second.xml (Second Screen)
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent"
    android:gravity="center">

    <TextView
        android:id="@+id/tvGreeting"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="24sp" />
</LinearLayout>
```

## 4. SecondActivity.java
```java
package com.example.assignment4;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvGreeting = findViewById(R.id.tvGreeting);

        // Receive data from previous Activity
        String name = getIntent().getStringExtra("USER_NAME");
        tvGreeting.setText("Hello, " + name + "!");
    }
}
```

## Explanation
- **Intent**: A messaging object you can use to request an action from another app component.
- **putExtra()**: Attaches key-value data to the Intent.
- **getStringExtra()**: Retrieves the string data passed from the previous activity.
- Remember to register `SecondActivity` in `AndroidManifest.xml`!
