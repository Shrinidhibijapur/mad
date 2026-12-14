package com.example.prg3prog;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    Button changewallpaper;
    Timer mytimer;
    Drawable drawable;
    WallpaperManager wpm;
    int id = 1;
    boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        mytimer = new Timer();
        wpm = WallpaperManager.getInstance(this);
        changewallpaper = findViewById(R.id.btn_click);

        changewallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setWallpaper();
            }
        });
    }

    private void setWallpaper() {
        if (isRunning) return;
        isRunning = true;

        mytimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (id == 1) {
                    drawable = ContextCompat.getDrawable(MainActivity.this, R.drawable.one);
                    id = 2;
                } else if (id == 2) {
                    drawable = ContextCompat.getDrawable(MainActivity.this, R.drawable.two);
                    id = 3;
                } else if (id == 3) {
                    drawable = ContextCompat.getDrawable(MainActivity.this, R.drawable.three);
                    id = 4;
                } else if (id == 4) {
                    drawable = ContextCompat.getDrawable(MainActivity.this, R.drawable.four);
                    id = 5;
                } else if (id == 5) {
                    drawable = ContextCompat.getDrawable(MainActivity.this, R.drawable.five);
                    id = 1;
                }

                if (drawable instanceof BitmapDrawable) {
                    Bitmap wallpaper = ((BitmapDrawable) drawable).getBitmap();
                    try {
                        wpm.setBitmap(wallpaper);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, 0, 30000);
    }
}