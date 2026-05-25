package com.tan.cookbook.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.tan.cookbook.databinding.ActivitySettingsBinding;
import com.tan.cookbook.utils.NotificationHelper;
import com.tan.cookbook.utils.SessionManager;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding binding;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SessionManager sm = SessionManager.getInstance(this);
        AppCompatDelegate.setDefaultNightMode(
                sm.isDarkMode() ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        session = sm;
        setupToolbar();
        loadSettings();
        setupListeners();
    }

    private void setupToolbar() {
        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void loadSettings() {
        binding.switchDarkMode.setOnCheckedChangeListener(null);
        binding.switchNotifications.setOnCheckedChangeListener(null);
        binding.switchReminder.setOnCheckedChangeListener(null);

        binding.switchDarkMode.setChecked(session.isDarkMode());
        binding.switchNotifications.setChecked(session.isNotificationsOn());
        binding.switchReminder.setChecked(session.isReminderOn());

        // Nhiều ngôn ngữ
        String[] languages = {
                "Tiếng Việt",
                "English",
                "中文 (Chinese)",
                "日本語 (Japanese)",
                "한국어 (Korean)",
                "Français",
                "Español"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, languages);
        binding.spinnerLanguage.setAdapter(adapter);
        int pos = adapter.getPosition(session.getLanguage());
        binding.spinnerLanguage.setSelection(pos != -1 ? pos : 0);
    }

    private void setupListeners() {
        binding.switchDarkMode.setOnCheckedChangeListener((btn, isChecked) ->
                session.setDarkMode(isChecked));

        binding.switchNotifications.setOnCheckedChangeListener((btn, isChecked) -> {
            session.setNotifications(isChecked);
            if (isChecked) {
                Toast.makeText(this,
                        "✅ Thông báo món mới đã bật — bạn sẽ nhận thông báo đẩy khi có công thức mới",
                        Toast.LENGTH_LONG).show();
            }
        });

        binding.switchReminder.setOnCheckedChangeListener((btn, isChecked) -> {
            session.setReminder(isChecked);
            if (isChecked) {
                NotificationHelper.scheduleDailyReminder(this, 11, 30);
                Toast.makeText(this,
                        "⏰ Đã đặt nhắc nhở lúc 11:30 sáng hàng ngày",
                        Toast.LENGTH_LONG).show();
            } else {
                NotificationHelper.cancelReminder(this);
            }
        });

        binding.btnSaveSettings.setOnClickListener(v -> {
            session.setLanguage(binding.spinnerLanguage.getSelectedItem().toString());
            boolean dark = binding.switchDarkMode.isChecked();
            session.setDarkMode(dark);
            AppCompatDelegate.setDefaultNightMode(
                    dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            Toast.makeText(this, "✅ Đã lưu cài đặt!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}