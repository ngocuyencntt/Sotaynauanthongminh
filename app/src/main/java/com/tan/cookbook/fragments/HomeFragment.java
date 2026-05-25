package com.tan.cookbook.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.chip.Chip;
import com.tan.cookbook.R;
import com.tan.cookbook.activities.AuthActivity;
import com.tan.cookbook.activities.RecipeDetailActivity;
import com.tan.cookbook.activities.SettingsActivity;
import com.tan.cookbook.adapters.RecipeAdapter;
import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.databinding.FragmentHomeBinding;
import com.tan.cookbook.models.Recipe;
import com.tan.cookbook.models.SavedRecipe;
import com.tan.cookbook.models.SearchHistory;
import com.tan.cookbook.utils.SessionManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private RecipeAdapter featuredAdapter, suggestedAdapter, mainAdapter;
    private AppDatabase db;
    private SessionManager session;
    private final Set<Integer> savedIds    = new HashSet<>();
    private final Set<Integer> favoriteIds = new HashSet<>();
    private List<Recipe> allRecipes = new ArrayList<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler searchHandler   = new Handler(Looper.getMainLooper());
    private Runnable searchRunnable;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db      = AppDatabase.getInstance(requireContext());
        session = SessionManager.getInstance(requireContext());
        setupViews();
        setupSearch();
        setupChips();
        loadData();
    }

    private void setupViews() {
        if (binding == null) return;
        binding.btnSettings.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class)));
        binding.rvFeatured.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvSuggested.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        GridLayoutManager glm = new GridLayoutManager(requireContext(), 2);
        binding.rvRecipes.setLayoutManager(glm);
        binding.rvRecipes.setHasFixedSize(false);
        binding.rvRecipes.setItemViewCacheSize(8);
    }

    private void loadData() {
        executor.execute(() -> {
            allRecipes = db.recipeDao().getAllRecipesSync();
            if (allRecipes == null) allRecipes = new ArrayList<>();
            loadSavedAndFavorites();
            List<Recipe> featured  = db.recipeDao().getFeaturedRecipesSync();
            List<Recipe> suggested = db.recipeDao().getSuggestedRecipesSync();
            if (featured  == null) featured  = new ArrayList<>();
            if (suggested == null) suggested = new ArrayList<>();
            final List<Recipe> fF = featured;
            final List<Recipe> fS = suggested;
            final List<Recipe> fA = new ArrayList<>(allRecipes);
            if (!isAdded() || binding == null) return;
            requireActivity().runOnUiThread(() -> {
                if (!isAdded() || binding == null) return;
                featuredAdapter = new RecipeAdapter(requireContext(), fF,
                        new HashSet<>(savedIds), new HashSet<>(favoriteIds));
                setupAdapterListener(featuredAdapter);
                binding.rvFeatured.setAdapter(featuredAdapter);

                suggestedAdapter = new RecipeAdapter(requireContext(), fS,
                        new HashSet<>(savedIds), new HashSet<>(favoriteIds));
                setupAdapterListener(suggestedAdapter);
                binding.rvSuggested.setAdapter(suggestedAdapter);

                mainAdapter = new RecipeAdapter(requireContext(), fA, savedIds, favoriteIds);
                setupAdapterListener(mainAdapter);
                binding.rvRecipes.setAdapter(mainAdapter);
            });
        });
    }

    private void loadSavedAndFavorites() {
        savedIds.clear(); favoriteIds.clear();
        int uid = session.getUserId();
        if (uid == -1) return;
        List<SavedRecipe> saved = db.savedRecipeDao().getByUser(uid);
        if (saved == null) return;
        for (SavedRecipe s : saved) {
            savedIds.add(s.getRecipeId());
            if (s.isFavorite()) favoriteIds.add(s.getRecipeId());
        }
    }

    private void setupChips() {
        if (binding == null) return;
        String[] cats = {"Tất cả", "Chay", "Mặn", "Ngọt", "Canh", "Xào", "Hấp"};
        binding.chipGroupCategories.removeAllViews();
        for (String cat : cats) {
            Chip chip = (Chip) LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_chip, binding.chipGroupCategories, false);
            chip.setText(cat);
            chip.setOnClickListener(v -> {
                if (cat.equals("Tất cả")) {
                    if (mainAdapter != null) mainAdapter.updateList(new ArrayList<>(allRecipes));
                } else {
                    executor.execute(() -> {
                        List<Recipe> f = db.recipeDao().getByCategorySync(cat.toLowerCase());
                        if (f == null) f = new ArrayList<>();
                        final List<Recipe> res = f;
                        if (!isAdded() || binding == null) return;
                        requireActivity().runOnUiThread(() -> {
                            if (!isAdded() || binding == null) return;
                            if (mainAdapter != null) mainAdapter.updateList(res);
                        });
                    });
                }
            });
            binding.chipGroupCategories.addView(chip);
        }
    }

    private void setupSearch() {
        if (binding == null) return;
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                String q = s.toString().trim();
                if (searchRunnable != null) searchHandler.removeCallbacks(searchRunnable);
                if (q.isEmpty()) {
                    if (binding != null) {
                        binding.searchDropdown.setVisibility(View.GONE);
                        binding.llFeaturedSection.setVisibility(View.VISIBLE);
                        binding.llSuggestedSection.setVisibility(View.VISIBLE);
                        if (mainAdapter != null) mainAdapter.updateList(new ArrayList<>(allRecipes));
                    }
                    return;
                }
                if (binding != null) {
                    binding.llFeaturedSection.setVisibility(View.GONE);
                    binding.llSuggestedSection.setVisibility(View.GONE);
                }
                searchRunnable = () -> filterRecipes(q);
                searchHandler.postDelayed(searchRunnable, 300);
            }
        });
    }

    private void filterRecipes(String q) {
        executor.execute(() -> {
            saveSearchHistory(q);
            List<Recipe> filtered = db.recipeDao().searchSync(q);
            if (filtered == null) filtered = new ArrayList<>();
            final List<Recipe> res = filtered;
            if (!isAdded() || binding == null) return;
            requireActivity().runOnUiThread(() -> {
                if (!isAdded() || binding == null) return;
                if (mainAdapter != null) mainAdapter.updateList(res);
            });
        });
    }

    private void saveSearchHistory(String q) {
        int uid = session.getUserId();
        if (uid == -1 || q.length() < 2) return;
        try {
            SearchHistory h = new SearchHistory();
            h.setUserId(uid);
            h.setQuery(q);
            db.searchHistoryDao().insert(h);
        } catch (Exception ignored) {}
    }

    private void setupAdapterListener(RecipeAdapter adapter) {
        adapter.setListener(new RecipeAdapter.OnRecipeClickListener() {
            @Override public void onRecipeClick(Recipe recipe) {
                startActivity(new Intent(requireContext(), RecipeDetailActivity.class)
                        .putExtra("recipe_id", recipe.getId()));
            }
            @Override public void onSaveClick(Recipe recipe, boolean isSaved) {
                if (session.getUserId() == -1) { showLoginPrompt(); return; }
                executor.execute(() -> {
                    int uid = session.getUserId();
                    if (isSaved) {
                        SavedRecipe sr = new SavedRecipe();
                        sr.setUserId(uid); sr.setRecipeId(recipe.getId());
                        db.savedRecipeDao().insert(sr);
                        savedIds.add(recipe.getId());
                    } else {
                        db.savedRecipeDao().delete(uid, recipe.getId());
                        savedIds.remove(recipe.getId());
                    }
                });
            }
            @Override public void onFavoriteClick(Recipe recipe, boolean isFavorite) {
                if (session.getUserId() == -1) { showLoginPrompt(); return; }
                executor.execute(() -> {
                    int uid = session.getUserId();
                    SavedRecipe ex = db.savedRecipeDao().get(uid, recipe.getId());
                    if (ex == null) {
                        SavedRecipe sr = new SavedRecipe();
                        sr.setUserId(uid); sr.setRecipeId(recipe.getId());
                        sr.setFavorite(isFavorite);
                        db.savedRecipeDao().insert(sr);
                    } else {
                        db.savedRecipeDao().setFavorite(uid, recipe.getId(), isFavorite);
                    }
                    if (isFavorite) favoriteIds.add(recipe.getId());
                    else favoriteIds.remove(recipe.getId());
                });
            }
        });
    }

    private void showLoginPrompt() {
        if (!isAdded()) return;
        requireActivity().runOnUiThread(() -> {
            if (!isAdded()) return;
            new AlertDialog.Builder(requireContext())
                    .setTitle("Cần đăng nhập")
                    .setMessage("Vui lòng đăng nhập để lưu món ăn.")
                    .setPositiveButton("Đăng nhập", (d, w) ->
                            startActivity(new Intent(requireContext(), AuthActivity.class)))
                    .setNegativeButton("Để sau", null).show();
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (db == null) return;
        executor.execute(() -> {
            loadSavedAndFavorites();
            if (!isAdded() || getActivity() == null) return;
            requireActivity().runOnUiThread(() -> {
                if (mainAdapter    != null) mainAdapter.notifyDataSetChanged();
                if (featuredAdapter != null) featuredAdapter.notifyDataSetChanged();
                if (suggestedAdapter != null) suggestedAdapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    public void onDestroyView() {
        searchHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (!executor.isShutdown()) executor.shutdown();
    }
}
