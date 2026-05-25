package com.tan.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.databinding.ActivityAuthBinding;
import com.tan.cookbook.models.User;
import com.tan.cookbook.utils.SessionManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AuthActivity extends AppCompatActivity {

    private ActivityAuthBinding binding;
    private boolean isLoginMode = true;
    private AppDatabase db;
    private SessionManager session;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAuthBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = AppDatabase.getInstance(this);
        session = SessionManager.getInstance(this);

        setupUI();
    }

    private void setupUI() {
        binding.tvSwitchMode.setOnClickListener(v -> {
            isLoginMode = !isLoginMode;
            updateUI();
        });
        binding.btnSubmit.setOnClickListener(v -> handleAuth());
        binding.tvSkip.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    private void updateUI() {
        if (isLoginMode) {
            binding.tvTitle.setText("Chào mừng bạn đến với Sổ tay nấu ăn TAN");
            binding.btnSubmit.setText("ĐĂNG NHẬP");
            binding.tvSwitchMode.setText("Chưa có tài khoản? Đăng ký ngay");
            binding.layoutConfirmPassword.setVisibility(View.GONE);
        } else {
            binding.tvTitle.setText("Tạo tài khoản mới");
            binding.btnSubmit.setText("ĐĂNG KÝ");
            binding.tvSwitchMode.setText("Đã có tài khoản? Đăng nhập");
            binding.layoutConfirmPassword.setVisibility(View.VISIBLE);
        }
    }

    private void handleAuth() {
        String email = binding.etEmail.getText().toString().trim();
        String pass  = binding.etPassword.getText().toString().trim();

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        executor.execute(() -> {
            if (isLoginMode) {
                User user = db.userDao().getByEmail(email);
                if (user == null || !pass.equals(user.getPasswordHash())) {
                    runOnUiThread(() -> Toast.makeText(this,
                            "Email hoặc mật khẩu không đúng!", Toast.LENGTH_SHORT).show());
                    return;
                }
                final int uid = user.getId();
                final String em = user.getEmail();
                runOnUiThread(() -> {
                    session.saveUserId(uid);
                    session.saveUserEmail(em);
                    Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                    navigateToMain();
                });
            } else {
                User existing = db.userDao().getByEmail(email);
                if (existing != null) {
                    runOnUiThread(() -> Toast.makeText(this, "Email đã được dùng!", Toast.LENGTH_SHORT).show());
                    return;
                }
                User user = new User();
                user.setEmail(email);
                user.setName(email.split("@")[0]);
                user.setPasswordHash(pass);
                int id = (int) db.userDao().insert(user);
                runOnUiThread(() -> {
                    session.saveUserId(id);
                    session.saveUserEmail(email);
                    Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                    navigateToMain();
                });
            }
        });
    }

    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}