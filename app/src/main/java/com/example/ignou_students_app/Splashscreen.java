package com.example.ignou_students_app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.logging.Handler;

public class Splashscreen extends AppCompatActivity {

    private static final int SPLASH_SCREEN_TIME_OUT = 3000;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.splashscreen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageView = findViewById(R.id.imageView);



        spalshscreen();





    }



    public void spalshscreen()
    {
        imageView.setImageResource(R.drawable.ignou);

        Handler handler = null;
       imageView.postDelayed(() -> {
            Intent intent = new Intent(Splashscreen.this, MainActivity.class);
            startActivity(intent);
            finish();          // Taaki back press karne par wapas splash screen na aaye
        }, SPLASH_SCREEN_TIME_OUT);

    }

}