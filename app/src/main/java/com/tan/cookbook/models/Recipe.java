package com.tan.cookbook.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.tan.cookbook.database.Converters;
import java.util.List;
import java.util.Objects;

@Entity(tableName = "recipes")
@TypeConverters(Converters.class)
public class Recipe implements java.io.Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private String emoji;
    private String category;
    private String cookTime;
    private String difficulty;
    private int servings;
    private int calories;
    private String description;
    private String imageRes;
    private List<String> ingredients;
    private List<String> steps;
    private float totalRating;
    private int ratingCount;
    private boolean isFeatured;
    private boolean isSuggested;
    public Recipe() {}

    // Computed average rating
    public float getAverageRating() {
        if (ratingCount == 0) return 0f;
        return Math.round((totalRating / ratingCount) * 10f) / 10f;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCookTime() { return cookTime; }
    public void setCookTime(String cookTime) { this.cookTime = cookTime; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public int getServings() { return servings; }
    public void setServings(int servings) { this.servings = servings; }
    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageRes() { return imageRes; }
    public void setImageRes(String imageRes) { this.imageRes = imageRes; }
    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
    public List<String> getSteps() { return steps; }
    public void setSteps(List<String> steps) { this.steps = steps; }
    public float getTotalRating() { return totalRating; }
    public void setTotalRating(float totalRating) { this.totalRating = totalRating; }
    public int getRatingCount() { return ratingCount; }
    public void setRatingCount(int ratingCount) { this.ratingCount = ratingCount; }
    public boolean isFeatured() { return isFeatured; }
    public void setFeatured(boolean featured) { isFeatured = featured; }
    public boolean isSuggested() { return isSuggested; }
    public void setSuggested(boolean suggested) { isSuggested = suggested; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Recipe recipe = (Recipe) o;
        return id == recipe.id &&
                Float.compare(recipe.totalRating, totalRating) == 0 &&
                ratingCount == recipe.ratingCount &&
                Objects.equals(name, recipe.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, totalRating, ratingCount);
    }
}

