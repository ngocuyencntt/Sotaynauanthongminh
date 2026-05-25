package com.tan.cookbook.adapters;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tan.cookbook.R;
import com.tan.cookbook.models.Recipe;
import java.util.*;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.VH> {

    public interface OnRecipeClickListener {
        void onRecipeClick(Recipe recipe);
        void onSaveClick(Recipe recipe, boolean isSaved);
        void onFavoriteClick(Recipe recipe, boolean isFavorite);
    }

    private final Context ctx;
    private List<Recipe> recipes;
    private final Set<Integer> savedIds;
    private final Set<Integer> favoriteIds;
    private OnRecipeClickListener listener;

    public RecipeAdapter(Context ctx, List<Recipe> recipes,
                         Set<Integer> savedIds, Set<Integer> favoriteIds) {
        this.ctx         = ctx;
        this.recipes     = recipes != null ? recipes : new ArrayList<>();
        this.savedIds    = savedIds    != null ? savedIds    : new HashSet<>();
        this.favoriteIds = favoriteIds != null ? favoriteIds : new HashSet<>();
    }

    public void setListener(OnRecipeClickListener l) { this.listener = l; }

    public void updateList(List<Recipe> newList) {
        this.recipes = newList != null ? newList : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_recipe_card, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        Recipe r = recipes.get(pos);

        // Xử lý ảnh
        String imageRes = r.getImageRes();
        boolean imageLoaded = false;
        if (imageRes != null && !imageRes.isEmpty()) {
            String cleanName = imageRes.replace(".jpg","").replace(".png","");
            int resId = ctx.getResources().getIdentifier(cleanName, "drawable", ctx.getPackageName());
            if (resId != 0) {
                h.imgRecipe.setVisibility(View.VISIBLE);
                h.tvEmoji.setVisibility(View.GONE);
                h.imgRecipe.setImageResource(resId);
                imageLoaded = true;
            }
        }
        if (!imageLoaded) {
            h.imgRecipe.setVisibility(View.GONE);
            h.tvEmoji.setVisibility(View.VISIBLE);
            h.tvEmoji.setText(r.getEmoji() != null ? r.getEmoji() : "🍲");
        }

        // Thông tin cơ bản
        h.tvName.setText(r.getName());
        h.tvCategory.setText(r.getCategory() != null ? r.getCategory().toUpperCase() : "");
        h.tvTime.setText(r.getCookTime());

        float avg = r.getAverageRating();
        h.rbRating.setRating(avg);
        h.tvRatingCount.setText(String.format(Locale.getDefault(), "%.1f (%d)", avg, r.getRatingCount()));

        updateButtons(h, r);

        // Sự kiện click
        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onRecipeClick(r);
        });

        h.btnSave.setOnClickListener(v -> {
            boolean was = savedIds.contains(r.getId());
            if (was) savedIds.remove(r.getId()); else savedIds.add(r.getId());
            updateButtons(h, r);
            if (listener != null) listener.onSaveClick(r, !was);
        });

        h.btnFav.setOnClickListener(v -> {
            boolean was = favoriteIds.contains(r.getId());
            if (was) favoriteIds.remove(r.getId()); else favoriteIds.add(r.getId());
            updateButtons(h, r);
            if (listener != null) listener.onFavoriteClick(r, !was);
        });
    }

    private void updateButtons(VH h, Recipe r) {
        boolean saved = savedIds.contains(r.getId());
        h.btnSave.setImageResource(saved ? R.drawable.ic_bookmark_filled : R.drawable.ic_bookmark);
        h.btnSave.setColorFilter(ContextCompat.getColor(ctx,
                saved ? R.color.primary : R.color.text_muted));

        boolean fav = favoriteIds.contains(r.getId());
        h.btnFav.setImageResource(fav ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
        h.btnFav.setColorFilter(ContextCompat.getColor(ctx,
                fav ? R.color.primary : R.color.text_muted));
    }

    @Override public int getItemCount() { return recipes.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgRecipe;
        TextView tvEmoji, tvName, tvCategory, tvTime, tvRatingCount;
        ImageButton btnSave, btnFav;
        RatingBar rbRating;

        VH(@NonNull View v) {
            super(v);
            imgRecipe    = v.findViewById(R.id.img_recipe);
            tvEmoji      = v.findViewById(R.id.tv_emoji);
            tvName       = v.findViewById(R.id.tv_name);
            tvCategory   = v.findViewById(R.id.tv_category);
            tvTime       = v.findViewById(R.id.tv_time);
            tvRatingCount= v.findViewById(R.id.tv_rating_count);
            rbRating     = v.findViewById(R.id.rb_rating);
            btnSave      = v.findViewById(R.id.btn_save);
            btnFav       = v.findViewById(R.id.btn_favorite);
        }
    }
}