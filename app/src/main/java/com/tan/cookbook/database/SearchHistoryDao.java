package com.tan.cookbook.database;

import androidx.room.*;
import com.tan.cookbook.models.SearchHistory;
import java.util.List;

@Dao
public interface SearchHistoryDao {
    @Insert
    void insert(SearchHistory h);

    @Query("SELECT * FROM search_history WHERE userId = :uid ORDER BY searchedAt DESC LIMIT 10")
    List<SearchHistory> getRecent(int uid);

    @Query("DELETE FROM search_history WHERE userId = :uid")
    void clearAll(int uid);

    @Query("DELETE FROM search_history WHERE id = :id")
    void deleteById(int id);
}