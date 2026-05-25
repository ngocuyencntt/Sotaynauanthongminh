package com.tan.cookbook.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tan.cookbook.R;
import com.tan.cookbook.activities.RecipeDetailActivity;
import com.tan.cookbook.adapters.SavedRecipeAdapter;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.models.*;
import com.tan.cookbook.utils.SessionManager;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StorageFragment extends Fragment {

    private RecyclerView rvList;
    private SavedRecipeAdapter adapter;
    private EditText etSearch;
    private TextView tvEmpty;
    private TabLayout tabLayout;
    private AppDatabase db;
    private SessionManager session;
    private final Set<Integer> favoriteIds = new HashSet<>();
    private List<Recipe> savedRecipes   = new ArrayList<>();
    private List<Recipe> favoriteRecipes = new ArrayList<>();
    private int currentTab = 0;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_storage, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db      = AppDatabase.getInstance(requireContext());
        session = SessionManager.getInstance(requireContext());
        tabLayout = view.findViewById(R.id.tab_layout);
        rvList    = view.findViewById(R.id.rv_list);
        etSearch  = view.findViewById(R.id.et_search);
        tvEmpty   = view.findViewById(R.id.tv_empty);

        rvList.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new SavedRecipeAdapter(requireContext(), new ArrayList<>(), favoriteIds);
        rvList.setAdapter(adapter);
        setupAdapterListener();

        tabLayout.addTab(tabLayout.newTab().setText("📌 Lưu trữ"));
        tabLayout.addTab(tabLayout.newTab().setText("❤️ Yêu thích"));
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                filterAndShow(etSearch != null ? etSearch.getText().toString() : "");
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        if (etSearch != null) {
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
                @Override public void afterTextChanged(Editable s) {}
                @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                    filterAndShow(s.toString());
                }
            });
        }
        loadData();
    }

    private void loadData() {
        int uid = session.getUserId();
        if (uid == -1) {
            savedRecipes = new ArrayList<>();
            favoriteRecipes = new ArrayList<>();
            if (tvEmpty != null) {
                tvEmpty.setText("🔐 Đăng nhập để xem danh sách lưu trữ");
                tvEmpty.setVisibility(View.VISIBLE);
                rvList.setVisibility(View.GONE);
            }
            return;
        }
        executor.execute(() -> {
            List<SavedRecipe> saved = db.savedRecipeDao().getByUser(uid);
            List<SavedRecipe> favs  = db.savedRecipeDao().getFavorites(uid);
            List<Integer> sIds = new ArrayList<>();
            List<Integer> fIds = new ArrayList<>();
            favoriteIds.clear();
            for (SavedRecipe s : saved) sIds.add(s.getRecipeId());
            for (SavedRecipe f : favs) { fIds.add(f.getRecipeId()); favoriteIds.add(f.getRecipeId()); }
            savedRecipes    = sIds.isEmpty() ? new ArrayList<>() : db.recipeDao().getByIds(sIds);
            favoriteRecipes = fIds.isEmpty() ? new ArrayList<>() : db.recipeDao().getByIds(fIds);
            if (isAdded() && getActivity() != null && !getActivity().isFinishing()) {
                getActivity().runOnUiThread(() ->
                        filterAndShow(etSearch != null ? etSearch.getText().toString() : ""));
            }
        });
    }

    private void filterAndShow(String q) {
        if (!isAdded()) return;
        List<Recipe> source = currentTab == 0 ? savedRecipes : favoriteRecipes;
        List<Recipe> filtered = new ArrayList<>();
        for (Recipe r : source) {
            if (q.isEmpty() || (r.getName() != null &&
                    r.getName().toLowerCase().contains(q.toLowerCase()))) {
                filtered.add(r);
            }
        }
        adapter.update(filtered);
        adapter.updateFavoriteIds(favoriteIds);
        if (tvEmpty != null) {
            boolean empty = filtered.isEmpty();
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            rvList.setVisibility(empty ? View.GONE : View.VISIBLE);
            if (empty) tvEmpty.setText(currentTab == 0 ? "Chưa lưu món nào" : "Chưa có món yêu thích");
        }
    }

    private void setupAdapterListener() {
        adapter.setListener(new SavedRecipeAdapter.Listener() {
            @Override public void onRecipeClick(Recipe r) {
                startActivity(new Intent(requireContext(), RecipeDetailActivity.class)
                        .putExtra("recipe_id", r.getId()));
            }
            @Override public void onFavoriteToggle(Recipe r, boolean newFav) {
                executor.execute(() -> {
                    db.savedRecipeDao().setFavorite(session.getUserId(), r.getId(), newFav);
                    if (newFav) favoriteIds.add(r.getId()); else favoriteIds.remove(r.getId());
                    if (isAdded() && getActivity() != null)
                        getActivity().runOnUiThread(StorageFragment.this::loadData);
                });
            }
            @Override public void onAddNote(Recipe r) { showAddNoteDialog(r); }
            @Override public void onRemove(Recipe r) {
                new AlertDialog.Builder(requireContext())
                        .setTitle("Bỏ lưu món này?")
                        .setPositiveButton("Xóa", (d, w) -> executor.execute(() -> {
                            db.savedRecipeDao().delete(session.getUserId(), r.getId());
                            if (isAdded() && getActivity() != null)
                                getActivity().runOnUiThread(StorageFragment.this::loadData);
                        }))
                        .setNegativeButton("Hủy", null).show();
            }
        });
    }

    private void showAddNoteDialog(Recipe recipe) {
        if (!isAdded()) return;
        View dv = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_note, null);
        EditText  etReview = dv.findViewById(R.id.et_review);
        RatingBar rbRating = dv.findViewById(R.id.rb_user_rating);
        Button    btnSave  = dv.findViewById(R.id.btn_save);
        Button    btnCancel = dv.findViewById(R.id.btn_cancel);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setView(dv).create();

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnSave.setOnClickListener(v -> {
            float stars = rbRating.getRating();
            if (stars == 0) {
                Toast.makeText(requireContext(), "Vui lòng chọn số sao ⭐", Toast.LENGTH_SHORT).show();
                return;
            }
            saveCookingNote(recipe, etReview.getText().toString().trim(), stars);
            dialog.dismiss();
        });
        dialog.show();
    }

    private void saveCookingNote(Recipe recipe, String review, float stars) {
        executor.execute(() -> {
            db.cookingNoteDao().insert(
                    new CookingNote(session.getUserId(), recipe.getId(), null, review, stars));
            if (stars > 0) db.recipeDao().addRating(recipe.getId(), stars);
            if (isAdded() && getActivity() != null)
                getActivity().runOnUiThread(() ->
                        Toast.makeText(requireContext(), "Đã lưu ghi chú! ⭐", Toast.LENGTH_SHORT).show());
        });
    }

    @Override public void onResume() { super.onResume(); loadData(); }

    @Override public void onDestroyView() { super.onDestroyView(); }

    @Override public void onDestroy() {
        if (!executor.isShutdown()) executor.shutdown();
        super.onDestroy();
    }
}