package com.tan.cookbook.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cooking_notes")
public class CookingNote {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private int recipeId;
    private String comment;
    private String photoPath;
    private float rating;
    private long createdAt;
    public CookingNote() {}
    public CookingNote(int userId, int recipeId, String photoPath, String comment, float rating) {
        this.userId = userId;
        this.recipeId = recipeId;
        this.photoPath = photoPath;
        this.comment = comment;
        this.rating = rating;
        this.createdAt = System.currentTimeMillis();
    }

    // Getters & Setters
    public int getId()             { return id; }
    public void setId(int id)      { this.id = id; }

    public int getUserId()                 { return userId; }
    public void setUserId(int userId)      { this.userId = userId; }

    public int getRecipeId()               { return recipeId; }
    public void setRecipeId(int recipeId)  { this.recipeId = recipeId; }

    public String getComment()             { return comment; }
    public String getPhotoPath()           { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    public void setComment(String comment) { this.comment = comment; }

    public float getRating()               { return rating; }
    public void setRating(float rating)    { this.rating = rating; }

    public long getCreatedAt()             { return createdAt; }
    public void setCreatedAt(long t)       { this.createdAt = t; }
}