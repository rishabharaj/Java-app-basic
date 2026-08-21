# Assignment 10: Lists, Cards, and Colors

## Objective
Display a scrollable list of data using a `RecyclerView` (or `ListView`) where each item is formatted inside a `CardView` with custom colors.

## 1. activity_main.xml
```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent" android:layout_height="match_parent">
    
    <ListView
        android:id="@+id/myListView"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:divider="@android:color/transparent"
        android:dividerHeight="10dp"
        android:padding="16dp"/>
</LinearLayout>
```

## 2. list_item.xml (Custom Row Layout)
Create this file in `res/layout/list_item.xml`. It uses a CardView for nice elevation/shadows.
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.cardview.widget.CardView 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardCornerRadius="12dp"
    app:cardElevation="6dp"
    app:cardBackgroundColor="#E3F2FD">

    <TextView
        android:id="@+id/tvItemName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="20dp"
        android:textSize="18sp"
        android:textColor="#0D47A1"
        android:textStyle="bold" />

</androidx.cardview.widget.CardView>
```

## 3. MainActivity.java
```java
package com.example.assignment10;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView myListView = findViewById(R.id.myListView);

        // Dummy Data Array
        String[] data = {"Apple", "Banana", "Cherry", "Date", "Elderberry", "Fig", "Grape"};

        // Simple adapter mapping the array data to our custom layout
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.list_item, R.id.tvItemName, data);
        
        myListView.setAdapter(adapter);
    }
}
```

## Explanation
- **CardView**: A UI component that wraps content inside a card with a drop shadow (`cardElevation`) and rounded corners (`cardCornerRadius`).
- **ListView & ArrayAdapter**: Takes an array of raw strings and automatically generates a scrollable UI list by mapping each string into `list_item.xml`'s TextView.
