package com.tan.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.splashscreen.SplashScreen;
import com.tan.cookbook.R;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.utils.NotificationHelper;
import com.tan.cookbook.utils.SessionManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SplashActivity extends AppCompatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final long MIN_SPLASH_MS = 1500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        SessionManager sm = SessionManager.getInstance(this);
        AppCompatDelegate.setDefaultNightMode(
                sm.isDarkMode() ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.img_logo);
        if (logo != null) {
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            anim.setDuration(800);
            anim.setFillAfter(true);
            logo.startAnimation(anim);
        }
        NotificationHelper.createChannel(this);
        long startTime = System.currentTimeMillis();
        executor.execute(() -> {
            AppDatabase.getInstance(getApplicationContext());
            long elapsed = System.currentTimeMillis() - startTime;
            long remaining = Math.max(0, MIN_SPLASH_MS - elapsed);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                if (!isFinishing() && !isDestroyed()) {
                    startActivity(new Intent(SplashActivity.this, MainActivity.class)
                            .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                    finish();
                }
            }, remaining);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
