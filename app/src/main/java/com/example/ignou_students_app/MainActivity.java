package com.example.ignou_students_app;

import static com.example.ignou_students_app.R.id.home;
import static com.example.ignou_students_app.R.id.notice;
import static com.example.ignou_students_app.R.id.service;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    ImageView imageView2, imageView;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.frameLayout, new HomeFragment()).commit();
        }

        // Initialize bottom navigation
        navswitch();

        // Set up the custom title bar
        customtitlebar();

        //backpressed
        onBackPressed();
    }

    private void customtitlebar() {
        View view = getLayoutInflater().inflate(R.layout.activity_titlebar, null);

        imageView2 = view.findViewById(R.id.imageView2);
        imageView = view.findViewById(R.id.image);
        textView = view.findViewById(R.id.title);

        textView.setText("IGNOU STUDENT APP");

        // Ensure Action Bar is not null before applying the custom title bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowCustomEnabled(true);
            getSupportActionBar().setCustomView(view);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
    }

    // Navigation switching
    private void navswitch() {
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;

                if (item.getItemId() == home) {
                    selectedFragment = new HomeFragment();
                } else if (item.getItemId() == notice) {
                    selectedFragment = new NoticeFragment();
                } else if (item.getItemId() == service) {
                    selectedFragment = new ServiceFragment();
                } else if (item.getItemId() == R.id.about) {
                    selectedFragment = new ProfileFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.frameLayout, selectedFragment)
                            .commit();
                }

                return true;
            }
        });
    }

    // ✅ Back button handling: Load HomeFragment instead of exiting the app
    @Override
    public void onBackPressed() {
        Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.frameLayout);

        if (!(currentFragment instanceof HomeFragment)) {
            getSupportFragmentManager().beginTransaction().replace(R.id.frameLayout, new HomeFragment()).commit();
            bottomNavigationView.setSelectedItemId(R.id.home); // Set bottom nav to Home
        } else {
            super.onBackPressed(); // Exit the app if already on HomeFragment
        }
    }



}
