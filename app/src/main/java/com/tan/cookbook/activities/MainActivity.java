package com.tan.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tan.cookbook.R;
import com.tan.cookbook.fragments.AiFragment;
import com.tan.cookbook.fragments.HomeFragment;
import com.tan.cookbook.fragments.ProfileFragment;
import com.tan.cookbook.fragments.StorageFragment;
import com.tan.cookbook.utils.SessionManager;

public class MainActivity extends AppCompatActivity {
    private static final String TAG_HOME    = "home";
    private static final String TAG_STORAGE = "storage";
    private static final String TAG_AI      = "ai";
    private static final String TAG_PROFILE = "profile";
    private Fragment activeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SessionManager sm = SessionManager.getInstance(this);
        AppCompatDelegate.setDefaultNightMode(
                sm.isDarkMode() ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupFragments(savedInstanceState);
        setupBottomNav();
    }

    private void setupFragments(Bundle saved) {
        FragmentManager fm = getSupportFragmentManager();
        if (saved == null) {
            Fragment home    = new HomeFragment();
            Fragment storage = new StorageFragment();
            Fragment ai      = new AiFragment();
            Fragment profile = new ProfileFragment();
            fm.beginTransaction()
                    .add(R.id.fragment_container, home,    TAG_HOME)
                    .add(R.id.fragment_container, storage, TAG_STORAGE)
                    .add(R.id.fragment_container, ai,      TAG_AI)
                    .add(R.id.fragment_container, profile, TAG_PROFILE)
                    .hide(storage).hide(ai).hide(profile)
                    .commitNow();
            activeFragment = home;
        } else {
            Fragment home    = fm.findFragmentByTag(TAG_HOME);
            Fragment storage = fm.findFragmentByTag(TAG_STORAGE);
            Fragment ai      = fm.findFragmentByTag(TAG_AI);
            Fragment profile = fm.findFragmentByTag(TAG_PROFILE);
            if (home != null) {
                FragmentManager.BackStackEntry entry = null;
                androidx.fragment.app.FragmentTransaction tx = fm.beginTransaction();
                tx.show(home);
                if (storage != null) tx.hide(storage);
                if (ai      != null) tx.hide(ai);
                if (profile != null) tx.hide(profile);
                tx.commitNow();
                activeFragment = home;
            }
        }
    }

    private void setupBottomNav() {
        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home)    { showFragment(TAG_HOME);    return true; }
            if (id == R.id.nav_save)    { showFragment(TAG_STORAGE); return true; }
            if (id == R.id.nav_ai)      { showFragment(TAG_AI);      return true; }
            if (id == R.id.nav_profile) { showFragment(TAG_PROFILE); return true; }
            return false;
        });
    }

    private void showFragment(String tag) {
        FragmentManager fm = getSupportFragmentManager();
        Fragment target = fm.findFragmentByTag(tag);
        if (target == null || activeFragment == target) return;
        fm.beginTransaction()
                .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
                .hide(activeFragment)
                .show(target)
                .commit();
        activeFragment = target;
    }

    public void navigateToHome() {
        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        if (nav != null) nav.setSelectedItemId(R.id.nav_home);
    }

    public void openSettings() {
        startActivity(new Intent(this, SettingsActivity.class));
    }

    @Override
    protected void onResume() {
        super.onResume();
        SessionManager sm = SessionManager.getInstance(this);
        int cur   = AppCompatDelegate.getDefaultNightMode();
        int saved = sm.isDarkMode() ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO;
        if (cur != saved) {
            AppCompatDelegate.setDefaultNightMode(saved);
            recreate();
        }
    }
}
