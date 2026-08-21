# Assignment 8: Options Menu

## Objective
Create a top-right dropdown Options Menu (action bar menu) and handle item clicks.

## 1. Create Menu XML (`res/menu/main_menu.xml`)
Right-click `res` -> New -> Android Resource Directory (type: `menu`). 
Then create a file `main_menu.xml` inside it.
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">
    
    <item
        android:id="@+id/action_settings"
        android:title="Settings"
        app:showAsAction="never" />
        
    <item
        android:id="@+id/action_about"
        android:title="About"
        app:showAsAction="never" />
</menu>
```

## 2. MainActivity.java
```java
package com.example.assignment8;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Note: activity_main.xml can just be an empty layout for this demo
    }

    // This method inflates the menu layout into the ActionBar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // This method handles click events on the menu items
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "About clicked", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
```

## Explanation
- **onCreateOptionsMenu()**: Links the XML menu design to the Activity toolbar.
- **onOptionsItemSelected()**: Listens for the user tapping a specific item in the menu. We use the `item.getItemId()` to identify which option was clicked.
