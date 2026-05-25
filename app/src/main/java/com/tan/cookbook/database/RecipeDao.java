package com.tan.cookbook.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.tan.cookbook.models.Recipe;
import java.util.List;

@Dao
public interface RecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Recipe recipe);

    @Update
    void update(Recipe recipe);

    @Query("SELECT * FROM recipes ORDER BY isFeatured DESC, ratingCount DESC")
    LiveData<List<Recipe>> getAllRecipes();

    @Query("SELECT * FROM recipes WHERE isFeatured = 1 ORDER BY CASE WHEN ratingCount > 0 THEN totalRating/ratingCount ELSE 0 END DESC")
    LiveData<List<Recipe>> getFeaturedRecipes();

    @Query("SELECT * FROM recipes WHERE isSuggested = 1 ORDER BY RANDOM() LIMIT 5")
    LiveData<List<Recipe>> getSuggestedRecipes();

    @Query("SELECT * FROM recipes WHERE category = :cat ORDER BY isFeatured DESC")
    LiveData<List<Recipe>> getByCategory(String cat);

    @Query("SELECT * FROM recipes WHERE name LIKE '%' || :q || '%' OR category LIKE '%' || :q || '%'")
    LiveData<List<Recipe>> search(String q);

    // Synchronous versions (dùng trong background thread / executor)
    @Query("SELECT * FROM recipes ORDER BY isFeatured DESC, ratingCount DESC")
    List<Recipe> getAllRecipesSync();

    @Query("SELECT * FROM recipes WHERE isFeatured = 1 ORDER BY CASE WHEN ratingCount > 0 THEN totalRating/ratingCount ELSE 0 END DESC")
    List<Recipe> getFeaturedRecipesSync();

    @Query("SELECT * FROM recipes WHERE isSuggested = 1 ORDER BY RANDOM() LIMIT 5")
    List<Recipe> getSuggestedRecipesSync();

    @Query("SELECT * FROM recipes WHERE category = :cat ORDER BY isFeatured DESC")
    List<Recipe> getByCategorySync(String cat);

    @Query("SELECT * FROM recipes WHERE name LIKE '%' || :q || '%' OR category LIKE '%' || :q || '%'")
    List<Recipe> searchSync(String q);

    @Query("SELECT * FROM recipes WHERE id IN (:ids)")
    List<Recipe> getByIds(List<Integer> ids);

    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    Recipe getById(int id);

    @Query("UPDATE recipes SET totalRating = totalRating + :stars, ratingCount = ratingCount + 1 WHERE id = :id")
    void addRating(int id, float stars);
}