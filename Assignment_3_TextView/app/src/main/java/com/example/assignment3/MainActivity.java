package com.example.assignment3;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tvDynamic = findViewById(R.id.tvDynamic);
        Button btnChangeStyle = findViewById(R.id.btnChangeStyle);
        btnChangeStyle.setOnClickListener(v -> {
            tvDynamic.setText("Styled Text via Java!");
            tvDynamic.setTextColor(Color.RED);
            tvDynamic.setTextSize(28f);
            tvDynamic.setTypeface(null, Typeface.BOLD_ITALIC);
        });
    }
}