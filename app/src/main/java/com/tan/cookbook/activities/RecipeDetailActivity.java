package com.tan.cookbook.activities;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.google.android.material.imageview.ShapeableImageView;
import com.tan.cookbook.R;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.databinding.ActivityRecipeDetailBinding;
import com.tan.cookbook.models.CookingNote;
import com.tan.cookbook.models.Recipe;
import com.tan.cookbook.models.SavedRecipe;
import com.tan.cookbook.utils.SessionManager;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecipeDetailActivity extends AppCompatActivity {

    private ActivityRecipeDetailBinding binding;
    private static final int REQUEST_IMAGE_CAPTURE  = 101;
    private static final int REQUEST_CAMERA_PERM    = 102;

    private Recipe currentRecipe;
    private boolean isFavorite = false;
    private boolean isSaved    = false;
    private AppDatabase db;
    private SessionManager session;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    // Camera state
    private Uri photoUri;
    private String currentPhotoPath;
    private ShapeableImageView dialogPhotoPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecipeDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        db      = AppDatabase.getInstance(this);
        session = SessionManager.getInstance(this);
        int recipeId = getIntent().getIntExtra("recipe_id", -1);
        if (recipeId == -1) { finish(); return; }
        executor.execute(() -> {
            currentRecipe = db.recipeDao().getById(recipeId);
            runOnUiThread(() -> {
                if (currentRecipe == null) { finish(); return; }
                displayRecipeDetails();
                setupButtons();
                loadSavedState();
                loadExistingNotes();
            });
        });
    }

    // ─── Display ──────

    private void displayRecipeDetails() {
        binding.tvRecipeName.setText(currentRecipe.getName());
        String img = currentRecipe.getImageRes();
        if (img != null && !img.isEmpty()) {
            int rid = getResources().getIdentifier(
                    img.replace(".jpg","").replace(".png",""), "drawable", getPackageName());
            binding.ivRecipeImage.setImageResource(rid != 0 ? rid : R.drawable.ic_launcher_foreground);
        } else {
            binding.ivRecipeImage.setImageResource(R.drawable.ic_launcher_foreground);
        }
        float avg = currentRecipe.getAverageRating();
        binding.rbRating.setRating(avg);
        binding.tvRatingValue.setText(
                String.format(Locale.getDefault(), "%.1f (%d đánh giá)", avg, currentRecipe.getRatingCount()));
        binding.tvDescription.setText(currentRecipe.getDescription());

        if (currentRecipe.getIngredients() != null) {
            StringBuilder sb = new StringBuilder();
            for (String ing : currentRecipe.getIngredients()) sb.append("• ").append(ing).append("\n");
            binding.tvIngredients.setText(sb.toString().trim());
        }
        if (currentRecipe.getSteps() != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < currentRecipe.getSteps().size(); i++)
                sb.append("📌 Bước ").append(i+1).append(": ")
                        .append(currentRecipe.getSteps().get(i)).append("\n\n");
            binding.tvSteps.setText(sb.toString().trim());
        }
    }

    // ─── Load notes & hiển thị dưới cách nấu ───────────

    private void loadExistingNotes() {
        executor.execute(() -> {
            List<CookingNote> notes = db.cookingNoteDao().getByRecipe(currentRecipe.getId());
            runOnUiThread(() -> {
                binding.llNotesContainer.removeAllViews();
                if (notes == null || notes.isEmpty()) {
                    binding.llNotesSection.setVisibility(View.GONE);
                    return;
                }
                binding.llNotesSection.setVisibility(View.VISIBLE);
                for (CookingNote note : notes) addNoteView(note);
            });
        });
    }

    private void addNoteView(CookingNote note) {
        View v = LayoutInflater.from(this).inflate(R.layout.item_note_card, binding.llNotesContainer, false);
        ShapeableImageView ivPhoto    = v.findViewById(R.id.iv_note_photo);
        TextView          tvReview   = v.findViewById(R.id.tv_note_review);
        RatingBar         rbNoteRating = v.findViewById(R.id.rb_note_rating);

        // Ảnh nếu có
        if (note.getPhotoPath() != null && !note.getPhotoPath().isEmpty()) {
            File f = new File(note.getPhotoPath());
            if (f.exists()) {
                ivPhoto.setVisibility(View.VISIBLE);
                ivPhoto.setImageURI(Uri.fromFile(f));
            }
        }
        tvReview.setText(note.getComment() != null && !note.getComment().isEmpty()
                ? note.getComment() : "(Không có cảm nhận)");
        rbNoteRating.setRating(note.getRating());
        binding.llNotesContainer.addView(v);
    }

    // ─── Saved state ──────

    private void loadSavedState() {
        int uid = session.getUserId();
        if (uid == -1) return;
        executor.execute(() -> {
            SavedRecipe sr = db.savedRecipeDao().get(uid, currentRecipe.getId());
            if (sr != null) { isSaved = true; isFavorite = sr.isFavorite(); }
            runOnUiThread(this::updateToggleButtons);
        });
    }

    // ─── Buttons ────────

    private void setupButtons() {
        binding.btnBack.setOnClickListener(v -> onBackPressed());

        binding.btnFavorite.setOnClickListener(v -> {
            if (session.getUserId() == -1) { requireLogin(); return; }
            isFavorite = !isFavorite;
            updateToggleButtons();
            executor.execute(() -> {
                int uid = session.getUserId();
                SavedRecipe sr = db.savedRecipeDao().get(uid, currentRecipe.getId());
                if (sr == null) {
                    SavedRecipe n = new SavedRecipe();
                    n.setUserId(uid); n.setRecipeId(currentRecipe.getId()); n.setFavorite(isFavorite);
                    db.savedRecipeDao().insert(n); isSaved = true;
                } else {
                    db.savedRecipeDao().setFavorite(uid, currentRecipe.getId(), isFavorite);
                }
            });
            Toast.makeText(this, isFavorite ? "Đã thêm Yêu thích ❤️" : "Đã bỏ Yêu thích", Toast.LENGTH_SHORT).show();
        });

        binding.btnSave.setOnClickListener(v -> {
            if (session.getUserId() == -1) { requireLogin(); return; }
            isSaved = !isSaved;
            updateToggleButtons();
            executor.execute(() -> {
                int uid = session.getUserId();
                if (isSaved) {
                    SavedRecipe sr = new SavedRecipe();
                    sr.setUserId(uid); sr.setRecipeId(currentRecipe.getId());
                    db.savedRecipeDao().insert(sr);
                } else {
                    db.savedRecipeDao().delete(uid, currentRecipe.getId());
                    isFavorite = false;
                    runOnUiThread(this::updateToggleButtons);
                }
            });
            Toast.makeText(this, isSaved ? "Đã lưu 📌" : "Đã bỏ lưu", Toast.LENGTH_SHORT).show();
        });

        binding.btnAddResult.setOnClickListener(v -> {
            if (session.getUserId() == -1) { requireLogin(); return; }
            showAddResultDialog();
        });
    }

    private void updateToggleButtons() {
        binding.btnFavorite.setImageResource(isFavorite ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
        binding.btnSave.setImageResource(isSaved ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark);
    }

    // ─── Dialog thêm kết quả ────────────

    private void showAddResultDialog() {
        View dv = LayoutInflater.from(this).inflate(R.layout.dialog_add_note, null);
        dialogPhotoPreview  = dv.findViewById(R.id.iv_photo_preview);
        Button btnCamera    = dv.findViewById(R.id.btn_take_photo);
        Button btnSave      = dv.findViewById(R.id.btn_save);
        Button btnCancel    = dv.findViewById(R.id.btn_cancel);
        RatingBar rbRating  = dv.findViewById(R.id.rb_user_rating);
        EditText etReview   = dv.findViewById(R.id.et_review);

        // Reset photo
        currentPhotoPath = null; photoUri = null;
        if (dialogPhotoPreview != null) dialogPhotoPreview.setVisibility(View.GONE);

        if (btnCamera != null) {
            btnCamera.setOnClickListener(v -> {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERM);
                } else {
                    launchCamera();
                }
            });
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("📸 Thêm kết quả nấu ăn")
                .setView(dv)
                .create();
        dialog.show();

        if (btnCancel != null) btnCancel.setOnClickListener(v -> dialog.dismiss());
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                float stars = rbRating.getRating();
                if (stars == 0) {
                    Toast.makeText(this, "Vui lòng chọn số sao ⭐", Toast.LENGTH_SHORT).show();
                    return;
                }
                saveNoteAndRating(etReview.getText().toString().trim(), stars, currentPhotoPath);
                dialog.dismiss();
            });
        }
    }

    // ─── Camera ───────

    private void launchCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) == null) {
            Toast.makeText(this, "Thiết bị không có camera", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            File f = createImageFile();
            photoUri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", f);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
        } catch (IOException e) {
            Toast.makeText(this, "Không tạo được file ảnh", Toast.LENGTH_SHORT).show();
        }
    }

    private File createImageFile() throws IOException {
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        File dir  = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File f    = File.createTempFile("COOK_" + ts, ".jpg", dir);
        currentPhotoPath = f.getAbsolutePath();
        return f;
    }

    @Override
    protected void onActivityResult(int req, int res, @Nullable Intent data) {
        super.onActivityResult(req, res, data);
        if (req == REQUEST_IMAGE_CAPTURE && res == RESULT_OK
                && dialogPhotoPreview != null && photoUri != null) {
            dialogPhotoPreview.setVisibility(View.VISIBLE);
            dialogPhotoPreview.setImageURI(photoUri);
            Toast.makeText(this, "✅ Ảnh đã chụp!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int req, String[] perms, int[] results) {
        super.onRequestPermissionsResult(req, perms, results);
        if (req == REQUEST_CAMERA_PERM && results.length > 0
                && results[0] == PackageManager.PERMISSION_GRANTED) {
            launchCamera();
        } else {
            Toast.makeText(this, "Cần cấp quyền camera", Toast.LENGTH_SHORT).show();
        }
    }

    // ─── Save ────────

    private void saveNoteAndRating(String review, float stars, String photoPath) {
        executor.execute(() -> {
            db.recipeDao().addRating(currentRecipe.getId(), stars);
            CookingNote note = new CookingNote(
                    session.getUserId(), currentRecipe.getId(), photoPath, review, stars);
            db.cookingNoteDao().insert(note);
            currentRecipe = db.recipeDao().getById(currentRecipe.getId());
            runOnUiThread(() -> {
                float newAvg = currentRecipe.getAverageRating();
                binding.rbRating.setRating(newAvg);
                binding.tvRatingValue.setText(String.format(Locale.getDefault(),
                        "%.1f (%d đánh giá)", newAvg, currentRecipe.getRatingCount()));
                Toast.makeText(this, "✅ Đã lưu! ⭐ " + stars + " sao", Toast.LENGTH_SHORT).show();
                loadExistingNotes();
            });
        });
    }

    private void requireLogin() {
        new AlertDialog.Builder(this)
                .setTitle("Cần đăng nhập")
                .setMessage("Vui lòng đăng nhập để sử dụng tính năng này.")
                .setPositiveButton("Đăng nhập", (d, w) ->
                        startActivity(new Intent(this, AuthActivity.class)))
                .setNegativeButton("Để sau", null).show();
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
        dialogPhotoPreview = null;
    }
}