package com.tan.cookbook.adapters;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tan.cookbook.R;
import com.tan.cookbook.models.Recipe;
import java.util.*;

public class SavedRecipeAdapter extends RecyclerView.Adapter<SavedRecipeAdapter.VH> {

    public interface Listener {
        void onRecipeClick(Recipe r);
        void onFavoriteToggle(Recipe r, boolean newFav);
        void onAddNote(Recipe r);
        void onRemove(Recipe r);
    }

    private List<Recipe> list;
    private Set<Integer> favoriteIds;
    private Listener listener;

    public SavedRecipeAdapter(@NonNull Context ctx,
                              @Nullable List<Recipe> list,
                              @Nullable Set<Integer> favoriteIds) {
        this.list        = list        != null ? new ArrayList<>(list)      : new ArrayList<>();
        this.favoriteIds = favoriteIds != null ? new HashSet<>(favoriteIds) : new HashSet<>();
        setHasStableIds(true);
    }

    public void setListener(@Nullable Listener l) { this.listener = l; }

    public void update(@Nullable List<Recipe> newList) {
        List<Recipe> safeNew = newList != null ? newList : new ArrayList<>();
        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new RecipeDiff(this.list, safeNew));
        this.list = new ArrayList<>(safeNew);
        diff.dispatchUpdatesTo(this);
    }

    public void updateFavoriteIds(@Nullable Set<Integer> ids) {
        this.favoriteIds = ids != null ? new HashSet<>(ids) : new HashSet<>();
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_saved_recipe, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        Recipe r = list.get(pos);
        bindImage(h, r);
        bindText(h, r);
        h.rbRating.setRating(r.getAverageRating());
        bindFavButton(h, r);
        bindClickListeners(h, r);
    }

    private void bindImage(@NonNull VH h, @NonNull Recipe r) {
        Context ctx = h.itemView.getContext();
        boolean loaded = false;
        String imageRes = r.getImageRes();
        if (imageRes != null && !imageRes.isEmpty()) {
            String clean = imageRes.replace(".jpg","").replace(".png","").trim();
            int resId = ctx.getResources().getIdentifier(clean, "drawable", ctx.getPackageName());
            if (resId != 0 && h.imgRecipe != null) {
                h.imgRecipe.setVisibility(View.VISIBLE);
                h.tvEmoji.setVisibility(View.GONE);
                h.imgRecipe.setImageResource(resId);
                loaded = true;
            }
        }
        if (!loaded) {
            if (h.imgRecipe != null) h.imgRecipe.setVisibility(View.GONE);
            h.tvEmoji.setVisibility(View.VISIBLE);
            String emoji = r.getEmoji();
            h.tvEmoji.setText((emoji != null && !emoji.isEmpty()) ? emoji : "🍲");
        }
    }

    private void bindText(@NonNull VH h, @NonNull Recipe r) {
        h.tvName.setText(r.getName() != null ? r.getName() : "");
        h.tvTime.setText(r.getCookTime() != null ? r.getCookTime() : "");
        String cat = r.getCategory();
        h.tvCategory.setText((cat != null && !cat.isEmpty()) ? cat.toUpperCase() : "");
    }

    private void bindFavButton(@NonNull VH h, @NonNull Recipe r) {
        boolean fav = favoriteIds.contains(r.getId());
        h.btnHeart.setImageResource(fav ? R.drawable.ic_heart_filled : R.drawable.ic_heart);
        h.btnHeart.setColorFilter(ContextCompat.getColor(
                h.itemView.getContext(), fav ? R.color.primary : R.color.text_muted));
    }

    private void bindClickListeners(@NonNull VH h, @NonNull Recipe r) {
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onRecipeClick(r); });
        h.btnHeart.setOnClickListener(v -> {
            boolean wasFav = favoriteIds.contains(r.getId());
            if (wasFav) favoriteIds.remove(r.getId()); else favoriteIds.add(r.getId());
            bindFavButton(h, r);
            if (listener != null) listener.onFavoriteToggle(r, !wasFav);
        });
        h.btnAddNote.setOnClickListener(v -> { if (listener != null) listener.onAddNote(r); });
        h.btnRemove.setOnClickListener(v -> { if (listener != null) listener.onRemove(r); });
    }

    @Override public int getItemCount() { return list.size(); }
    @Override public long getItemId(int position) { return list.get(position).getId(); }

    private static class RecipeDiff extends DiffUtil.Callback {
        private final List<Recipe> oldList, newList;
        RecipeDiff(List<Recipe> o, List<Recipe> n) { oldList = o; newList = n; }
        @Override public int getOldListSize() { return oldList.size(); }
        @Override public int getNewListSize() { return newList.size(); }
        @Override public boolean areItemsTheSame(int o, int n) {
            return oldList.get(o).getId() == newList.get(n).getId(); }
        @Override public boolean areContentsTheSame(int o, int n) {
            Recipe a = oldList.get(o), b = newList.get(n);
            return a.getId() == b.getId() && a.getRatingCount() == b.getRatingCount()
                    && Objects.equals(a.getName(), b.getName()); }
    }

    static class VH extends RecyclerView.ViewHolder {
        @Nullable ImageView   imgRecipe;
        @NonNull  TextView    tvEmoji, tvName, tvTime, tvCategory;
        @NonNull  RatingBar   rbRating;
        @NonNull  ImageButton btnHeart, btnAddNote, btnRemove;
        VH(@NonNull View v) {
            super(v);
            imgRecipe  = v.findViewById(R.id.img_recipe);
            tvEmoji    = v.findViewById(R.id.tv_emoji);
            tvName     = v.findViewById(R.id.tv_name);
            tvTime     = v.findViewById(R.id.tv_time);
            tvCategory = v.findViewById(R.id.tv_category);
            rbRating   = v.findViewById(R.id.rb_rating);
            btnHeart   = v.findViewById(R.id.btn_heart);
            btnAddNote = v.findViewById(R.id.btn_add_note);
            btnRemove  = v.findViewById(R.id.btn_remove);
        }
    }
}