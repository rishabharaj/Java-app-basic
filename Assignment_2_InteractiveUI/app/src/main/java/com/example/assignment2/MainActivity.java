package com.example.assignment2;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnClickMe = findViewById(R.id.btnClickMe);
        btnClickMe.setOnClickListener(v -> tvMessage.setText("Button was clicked! Interactive UI works."));
    }
}