package com.example.javaandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView quoteText;
    Button btnGenerate;

    String[] quotes = {
            "Believe in yourself 💪",
            "Push harder than yesterday",
            "Dream big. Start small.",
            "Stay consistent 🔥",
            "Success is a journey, not a destination",
            "Don’t quit. You’re closer than you think",
            "Make today count ⚡"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteText = findViewById(R.id.quoteText);
        btnGenerate = findViewById(R.id.btnGenerate);

        btnGenerate.setOnClickListener(v -> {
            Random random = new Random();
            int index = random.nextInt(quotes.length);
            quoteText.setText(quotes[index]);
        });
    }
}