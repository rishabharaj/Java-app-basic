package com.example.assignment7;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        CheckBox cbTerms = findViewById(R.id.cbTerms);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> {
            if (cbTerms.isChecked()) {
                new AlertDialog.Builder(this).setTitle("Success").setMessage("You agreed to the terms!").setPositiveButton("OK", null).show();
            } else {
                Toast.makeText(this, "Please check the box!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}