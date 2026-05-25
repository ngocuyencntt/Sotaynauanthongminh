package com.tan.cookbook.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "search_history")
public class SearchHistory {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int userId;
    private String query;
    private long searchedAt;

    public SearchHistory() {
        this.searchedAt = System.currentTimeMillis();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public long getSearchedAt() { return searchedAt; }
    public void setSearchedAt(long searchedAt) { this.searchedAt = searchedAt; }
}