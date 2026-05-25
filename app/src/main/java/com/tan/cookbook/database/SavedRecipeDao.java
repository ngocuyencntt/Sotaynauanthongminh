package com.tan.cookbook.database;

import androidx.room.*;
import com.tan.cookbook.models.SavedRecipe;
import java.util.List;

@Dao
public interface SavedRecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(SavedRecipe savedRecipe);

    @Update
    void update(SavedRecipe savedRecipe);

    @Query("DELETE FROM saved_recipes WHERE userId = :uid AND recipeId = :rid")
    void delete(int uid, int rid);

    @Query("SELECT * FROM saved_recipes WHERE userId = :uid ORDER BY isFavorite DESC, savedAt DESC")
    List<SavedRecipe> getByUser(int uid);

    @Query("SELECT * FROM saved_recipes WHERE userId = :uid AND recipeId = :rid LIMIT 1")
    SavedRecipe get(int uid, int rid);

    @Query("SELECT * FROM saved_recipes WHERE userId = :uid AND isFavorite = 1 ORDER BY savedAt DESC")
    List<SavedRecipe> getFavorites(int uid);

    @Query("DELETE FROM saved_recipes WHERE userId = :uid")
    void deleteAllForUser(int uid);

    @Query("UPDATE saved_recipes SET isFavorite = :fav WHERE userId = :uid AND recipeId = :rid")
    void setFavorite(int uid, int rid, boolean fav);
}