package com.example.prg4prog;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    TextView countval;
    Button start, stop;
    int count = 0;

    Handler handler = new Handler();

    Runnable runnable = new Runnable() {
        @Override
        public void run() {
            count++;
            countval.setText(String.valueOf(count));

            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        countval = findViewById(R.id.counter);
        start = findViewById(R.id.btn_start);
        stop = findViewById(R.id.btn_stop);

        start.setOnClickListener(v -> {
            handler.removeCallbacks(runnable);
            handler.post(runnable);
        });

        stop.setOnClickListener(v -> {
            handler.removeCallbacks(runnable);
        });
    }
}