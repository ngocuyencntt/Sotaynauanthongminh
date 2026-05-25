package com.tan.cookbook.database;

import androidx.room.*;
import com.tan.cookbook.models.CookingNote;
import java.util.List;

@Dao
public interface CookingNoteDao {
    @Insert
    long insert(CookingNote note);

    @Query("SELECT * FROM cooking_notes WHERE recipeId = :rid ORDER BY createdAt DESC")
    List<CookingNote> getByRecipe(int rid);

    @Query("SELECT * FROM cooking_notes WHERE userId = :uid ORDER BY createdAt DESC")
    List<CookingNote> getByUser(int uid);

    @Query("DELETE FROM cooking_notes WHERE userId = :uid")
    void deleteAllForUser(int uid);
}