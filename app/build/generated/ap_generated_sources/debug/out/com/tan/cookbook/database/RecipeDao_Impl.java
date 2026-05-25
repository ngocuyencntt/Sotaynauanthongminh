package com.tan.cookbook.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tan.cookbook.models.Recipe;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RecipeDao_Impl implements RecipeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Recipe> __insertionAdapterOfRecipe;

  private final EntityDeletionOrUpdateAdapter<Recipe> __updateAdapterOfRecipe;

  private final SharedSQLiteStatement __preparedStmtOfAddRating;

  public RecipeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRecipe = new EntityInsertionAdapter<Recipe>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `recipes` (`id`,`name`,`emoji`,`category`,`cookTime`,`difficulty`,`servings`,`calories`,`description`,`imageRes`,`ingredients`,`steps`,`totalRating`,`ratingCount`,`isFeatured`,`isSuggested`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Recipe entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmoji() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmoji());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        if (entity.getCookTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCookTime());
        }
        if (entity.getDifficulty() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDifficulty());
        }
        statement.bindLong(7, entity.getServings());
        statement.bindLong(8, entity.getCalories());
        if (entity.getDescription() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getDescription());
        }
        if (entity.getImageRes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getImageRes());
        }
        final String _tmp = Converters.fromList(entity.getIngredients());
        if (_tmp == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, _tmp);
        }
        final String _tmp_1 = Converters.fromList(entity.getSteps());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        statement.bindDouble(13, entity.getTotalRating());
        statement.bindLong(14, entity.getRatingCount());
        final int _tmp_2 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(15, _tmp_2);
        final int _tmp_3 = entity.isSuggested() ? 1 : 0;
        statement.bindLong(16, _tmp_3);
      }
    };
    this.__updateAdapterOfRecipe = new EntityDeletionOrUpdateAdapter<Recipe>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `recipes` SET `id` = ?,`name` = ?,`emoji` = ?,`category` = ?,`cookTime` = ?,`difficulty` = ?,`servings` = ?,`calories` = ?,`description` = ?,`imageRes` = ?,`ingredients` = ?,`steps` = ?,`totalRating` = ?,`ratingCount` = ?,`isFeatured` = ?,`isSuggested` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Recipe entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmoji() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmoji());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategory());
        }
        if (entity.getCookTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCookTime());
        }
        if (entity.getDifficulty() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDifficulty());
        }
        statement.bindLong(7, entity.getServings());
        statement.bindLong(8, entity.getCalories());
        if (entity.getDescription() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getDescription());
        }
        if (entity.getImageRes() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getImageRes());
        }
        final String _tmp = Converters.fromList(entity.getIngredients());
        if (_tmp == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, _tmp);
        }
        final String _tmp_1 = Converters.fromList(entity.getSteps());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        statement.bindDouble(13, entity.getTotalRating());
        statement.bindLong(14, entity.getRatingCount());
        final int _tmp_2 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(15, _tmp_2);
        final int _tmp_3 = entity.isSuggested() ? 1 : 0;
        statement.bindLong(16, _tmp_3);
        statement.bindLong(17, entity.getId());
      }
    };
    this.__preparedStmtOfAddRating = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE recipes SET totalRating = totalRating + ?, ratingCount = ratingCount + 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Recipe recipe) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfRecipe.insertAndReturnId(recipe);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Recipe recipe) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfRecipe.handle(recipe);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void addRating(final int id, final float stars) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfAddRating.acquire();
    int _argIndex = 1;
    _stmt.bindDouble(_argIndex, stars);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, id);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfAddRating.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Recipe>> getAllRecipes() {
    final String _sql = "SELECT * FROM recipes ORDER BY isFeatured DESC, ratingCount DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"recipes"}, false, new Callable<List<Recipe>>() {
      @Override
      @Nullable
      public List<Recipe> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
          final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
          final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Recipe _item;
            _item = new Recipe();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpEmoji;
            if (_cursor.isNull(_cursorIndexOfEmoji)) {
              _tmpEmoji = null;
            } else {
              _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            }
            _item.setEmoji(_tmpEmoji);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final String _tmpCookTime;
            if (_cursor.isNull(_cursorIndexOfCookTime)) {
              _tmpCookTime = null;
            } else {
              _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
            }
            _item.setCookTime(_tmpCookTime);
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            _item.setDifficulty(_tmpDifficulty);
            final int _tmpServings;
            _tmpServings = _cursor.getInt(_cursorIndexOfServings);
            _item.setServings(_tmpServings);
            final int _tmpCalories;
            _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
            _item.setCalories(_tmpCalories);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final String _tmpImageRes;
            if (_cursor.isNull(_cursorIndexOfImageRes)) {
              _tmpImageRes = null;
            } else {
              _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
            }
            _item.setImageRes(_tmpImageRes);
            final List<String> _tmpIngredients;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfIngredients)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfIngredients);
            }
            _tmpIngredients = Converters.fromString(_tmp);
            _item.setIngredients(_tmpIngredients);
            final List<String> _tmpSteps;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSteps)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
            }
            _tmpSteps = Converters.fromString(_tmp_1);
            _item.setSteps(_tmpSteps);
            final float _tmpTotalRating;
            _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
            _item.setTotalRating(_tmpTotalRating);
            final int _tmpRatingCount;
            _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
            _item.setRatingCount(_tmpRatingCount);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            _item.setFeatured(_tmpIsFeatured);
            final boolean _tmpIsSuggested;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
            _tmpIsSuggested = _tmp_3 != 0;
            _item.setSuggested(_tmpIsSuggested);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Recipe>> getFeaturedRecipes() {
    final String _sql = "SELECT * FROM recipes WHERE isFeatured = 1 ORDER BY CASE WHEN ratingCount > 0 THEN totalRating/ratingCount ELSE 0 END DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"recipes"}, false, new Callable<List<Recipe>>() {
      @Override
      @Nullable
      public List<Recipe> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
          final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
          final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Recipe _item;
            _item = new Recipe();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpEmoji;
            if (_cursor.isNull(_cursorIndexOfEmoji)) {
              _tmpEmoji = null;
            } else {
              _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            }
            _item.setEmoji(_tmpEmoji);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final String _tmpCookTime;
            if (_cursor.isNull(_cursorIndexOfCookTime)) {
              _tmpCookTime = null;
            } else {
              _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
            }
            _item.setCookTime(_tmpCookTime);
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            _item.setDifficulty(_tmpDifficulty);
            final int _tmpServings;
            _tmpServings = _cursor.getInt(_cursorIndexOfServings);
            _item.setServings(_tmpServings);
            final int _tmpCalories;
            _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
            _item.setCalories(_tmpCalories);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final String _tmpImageRes;
            if (_cursor.isNull(_cursorIndexOfImageRes)) {
              _tmpImageRes = null;
            } else {
              _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
            }
            _item.setImageRes(_tmpImageRes);
            final List<String> _tmpIngredients;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfIngredients)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfIngredients);
            }
            _tmpIngredients = Converters.fromString(_tmp);
            _item.setIngredients(_tmpIngredients);
            final List<String> _tmpSteps;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSteps)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
            }
            _tmpSteps = Converters.fromString(_tmp_1);
            _item.setSteps(_tmpSteps);
            final float _tmpTotalRating;
            _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
            _item.setTotalRating(_tmpTotalRating);
            final int _tmpRatingCount;
            _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
            _item.setRatingCount(_tmpRatingCount);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            _item.setFeatured(_tmpIsFeatured);
            final boolean _tmpIsSuggested;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
            _tmpIsSuggested = _tmp_3 != 0;
            _item.setSuggested(_tmpIsSuggested);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Recipe>> getSuggestedRecipes() {
    final String _sql = "SELECT * FROM recipes WHERE isSuggested = 1 ORDER BY RANDOM() LIMIT 5";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"recipes"}, false, new Callable<List<Recipe>>() {
      @Override
      @Nullable
      public List<Recipe> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
          final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
          final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Recipe _item;
            _item = new Recipe();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpEmoji;
            if (_cursor.isNull(_cursorIndexOfEmoji)) {
              _tmpEmoji = null;
            } else {
              _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            }
            _item.setEmoji(_tmpEmoji);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final String _tmpCookTime;
            if (_cursor.isNull(_cursorIndexOfCookTime)) {
              _tmpCookTime = null;
            } else {
              _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
            }
            _item.setCookTime(_tmpCookTime);
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            _item.setDifficulty(_tmpDifficulty);
            final int _tmpServings;
            _tmpServings = _cursor.getInt(_cursorIndexOfServings);
            _item.setServings(_tmpServings);
            final int _tmpCalories;
            _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
            _item.setCalories(_tmpCalories);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final String _tmpImageRes;
            if (_cursor.isNull(_cursorIndexOfImageRes)) {
              _tmpImageRes = null;
            } else {
              _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
            }
            _item.setImageRes(_tmpImageRes);
            final List<String> _tmpIngredients;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfIngredients)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfIngredients);
            }
            _tmpIngredients = Converters.fromString(_tmp);
            _item.setIngredients(_tmpIngredients);
            final List<String> _tmpSteps;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSteps)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
            }
            _tmpSteps = Converters.fromString(_tmp_1);
            _item.setSteps(_tmpSteps);
            final float _tmpTotalRating;
            _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
            _item.setTotalRating(_tmpTotalRating);
            final int _tmpRatingCount;
            _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
            _item.setRatingCount(_tmpRatingCount);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            _item.setFeatured(_tmpIsFeatured);
            final boolean _tmpIsSuggested;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
            _tmpIsSuggested = _tmp_3 != 0;
            _item.setSuggested(_tmpIsSuggested);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Recipe>> getByCategory(final String cat) {
    final String _sql = "SELECT * FROM recipes WHERE category = ? ORDER BY isFeatured DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (cat == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, cat);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"recipes"}, false, new Callable<List<Recipe>>() {
      @Override
      @Nullable
      public List<Recipe> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
          final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
          final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Recipe _item;
            _item = new Recipe();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpEmoji;
            if (_cursor.isNull(_cursorIndexOfEmoji)) {
              _tmpEmoji = null;
            } else {
              _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            }
            _item.setEmoji(_tmpEmoji);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final String _tmpCookTime;
            if (_cursor.isNull(_cursorIndexOfCookTime)) {
              _tmpCookTime = null;
            } else {
              _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
            }
            _item.setCookTime(_tmpCookTime);
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            _item.setDifficulty(_tmpDifficulty);
            final int _tmpServings;
            _tmpServings = _cursor.getInt(_cursorIndexOfServings);
            _item.setServings(_tmpServings);
            final int _tmpCalories;
            _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
            _item.setCalories(_tmpCalories);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final String _tmpImageRes;
            if (_cursor.isNull(_cursorIndexOfImageRes)) {
              _tmpImageRes = null;
            } else {
              _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
            }
            _item.setImageRes(_tmpImageRes);
            final List<String> _tmpIngredients;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfIngredients)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfIngredients);
            }
            _tmpIngredients = Converters.fromString(_tmp);
            _item.setIngredients(_tmpIngredients);
            final List<String> _tmpSteps;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSteps)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
            }
            _tmpSteps = Converters.fromString(_tmp_1);
            _item.setSteps(_tmpSteps);
            final float _tmpTotalRating;
            _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
            _item.setTotalRating(_tmpTotalRating);
            final int _tmpRatingCount;
            _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
            _item.setRatingCount(_tmpRatingCount);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            _item.setFeatured(_tmpIsFeatured);
            final boolean _tmpIsSuggested;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
            _tmpIsSuggested = _tmp_3 != 0;
            _item.setSuggested(_tmpIsSuggested);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<Recipe>> search(final String q) {
    final String _sql = "SELECT * FROM recipes WHERE name LIKE '%' || ? || '%' OR category LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    _argIndex = 2;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"recipes"}, false, new Callable<List<Recipe>>() {
      @Override
      @Nullable
      public List<Recipe> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
          final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
          final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
          final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
          final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
          final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
          final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Recipe _item;
            _item = new Recipe();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpEmoji;
            if (_cursor.isNull(_cursorIndexOfEmoji)) {
              _tmpEmoji = null;
            } else {
              _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
            }
            _item.setEmoji(_tmpEmoji);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.setCategory(_tmpCategory);
            final String _tmpCookTime;
            if (_cursor.isNull(_cursorIndexOfCookTime)) {
              _tmpCookTime = null;
            } else {
              _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
            }
            _item.setCookTime(_tmpCookTime);
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            _item.setDifficulty(_tmpDifficulty);
            final int _tmpServings;
            _tmpServings = _cursor.getInt(_cursorIndexOfServings);
            _item.setServings(_tmpServings);
            final int _tmpCalories;
            _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
            _item.setCalories(_tmpCalories);
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.setDescription(_tmpDescription);
            final String _tmpImageRes;
            if (_cursor.isNull(_cursorIndexOfImageRes)) {
              _tmpImageRes = null;
            } else {
              _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
            }
            _item.setImageRes(_tmpImageRes);
            final List<String> _tmpIngredients;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfIngredients)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfIngredients);
            }
            _tmpIngredients = Converters.fromString(_tmp);
            _item.setIngredients(_tmpIngredients);
            final List<String> _tmpSteps;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSteps)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
            }
            _tmpSteps = Converters.fromString(_tmp_1);
            _item.setSteps(_tmpSteps);
            final float _tmpTotalRating;
            _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
            _item.setTotalRating(_tmpTotalRating);
            final int _tmpRatingCount;
            _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
            _item.setRatingCount(_tmpRatingCount);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            _item.setFeatured(_tmpIsFeatured);
            final boolean _tmpIsSuggested;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
            _tmpIsSuggested = _tmp_3 != 0;
            _item.setSuggested(_tmpIsSuggested);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<Recipe> getAllRecipesSync() {
    final String _sql = "SELECT * FROM recipes ORDER BY isFeatured DESC, ratingCount DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item;
        _item = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item.setSuggested(_tmpIsSuggested);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Recipe> getFeaturedRecipesSync() {
    final String _sql = "SELECT * FROM recipes WHERE isFeatured = 1 ORDER BY CASE WHEN ratingCount > 0 THEN totalRating/ratingCount ELSE 0 END DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item;
        _item = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item.setSuggested(_tmpIsSuggested);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Recipe> getSuggestedRecipesSync() {
    final String _sql = "SELECT * FROM recipes WHERE isSuggested = 1 ORDER BY RANDOM() LIMIT 5";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item;
        _item = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item.setSuggested(_tmpIsSuggested);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Recipe> getByCategorySync(final String cat) {
    final String _sql = "SELECT * FROM recipes WHERE category = ? ORDER BY isFeatured DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (cat == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, cat);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item;
        _item = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item.setSuggested(_tmpIsSuggested);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Recipe> searchSync(final String q) {
    final String _sql = "SELECT * FROM recipes WHERE name LIKE '%' || ? || '%' OR category LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    _argIndex = 2;
    if (q == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, q);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item;
        _item = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item.setSuggested(_tmpIsSuggested);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Recipe> getByIds(final List<Integer> ids) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM recipes WHERE id IN (");
    final int _inputSize = ids == null ? 1 : ids.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    if (ids == null) {
      _statement.bindNull(_argIndex);
    } else {
      for (Integer _item : ids) {
        if (_item == null) {
          _statement.bindNull(_argIndex);
        } else {
          _statement.bindLong(_argIndex, _item);
        }
        _argIndex++;
      }
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final List<Recipe> _result = new ArrayList<Recipe>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Recipe _item_1;
        _item_1 = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item_1.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _item_1.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _item_1.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _item_1.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _item_1.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _item_1.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _item_1.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _item_1.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _item_1.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _item_1.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _item_1.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _item_1.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _item_1.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _item_1.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _item_1.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _item_1.setSuggested(_tmpIsSuggested);
        _result.add(_item_1);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Recipe getById(final int id) {
    final String _sql = "SELECT * FROM recipes WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfEmoji = CursorUtil.getColumnIndexOrThrow(_cursor, "emoji");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfCookTime = CursorUtil.getColumnIndexOrThrow(_cursor, "cookTime");
      final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
      final int _cursorIndexOfServings = CursorUtil.getColumnIndexOrThrow(_cursor, "servings");
      final int _cursorIndexOfCalories = CursorUtil.getColumnIndexOrThrow(_cursor, "calories");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfImageRes = CursorUtil.getColumnIndexOrThrow(_cursor, "imageRes");
      final int _cursorIndexOfIngredients = CursorUtil.getColumnIndexOrThrow(_cursor, "ingredients");
      final int _cursorIndexOfSteps = CursorUtil.getColumnIndexOrThrow(_cursor, "steps");
      final int _cursorIndexOfTotalRating = CursorUtil.getColumnIndexOrThrow(_cursor, "totalRating");
      final int _cursorIndexOfRatingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "ratingCount");
      final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
      final int _cursorIndexOfIsSuggested = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuggested");
      final Recipe _result;
      if (_cursor.moveToFirst()) {
        _result = new Recipe();
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _result.setId(_tmpId);
        final String _tmpName;
        if (_cursor.isNull(_cursorIndexOfName)) {
          _tmpName = null;
        } else {
          _tmpName = _cursor.getString(_cursorIndexOfName);
        }
        _result.setName(_tmpName);
        final String _tmpEmoji;
        if (_cursor.isNull(_cursorIndexOfEmoji)) {
          _tmpEmoji = null;
        } else {
          _tmpEmoji = _cursor.getString(_cursorIndexOfEmoji);
        }
        _result.setEmoji(_tmpEmoji);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        _result.setCategory(_tmpCategory);
        final String _tmpCookTime;
        if (_cursor.isNull(_cursorIndexOfCookTime)) {
          _tmpCookTime = null;
        } else {
          _tmpCookTime = _cursor.getString(_cursorIndexOfCookTime);
        }
        _result.setCookTime(_tmpCookTime);
        final String _tmpDifficulty;
        if (_cursor.isNull(_cursorIndexOfDifficulty)) {
          _tmpDifficulty = null;
        } else {
          _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
        }
        _result.setDifficulty(_tmpDifficulty);
        final int _tmpServings;
        _tmpServings = _cursor.getInt(_cursorIndexOfServings);
        _result.setServings(_tmpServings);
        final int _tmpCalories;
        _tmpCalories = _cursor.getInt(_cursorIndexOfCalories);
        _result.setCalories(_tmpCalories);
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        _result.setDescription(_tmpDescription);
        final String _tmpImageRes;
        if (_cursor.isNull(_cursorIndexOfImageRes)) {
          _tmpImageRes = null;
        } else {
          _tmpImageRes = _cursor.getString(_cursorIndexOfImageRes);
        }
        _result.setImageRes(_tmpImageRes);
        final List<String> _tmpIngredients;
        final String _tmp;
        if (_cursor.isNull(_cursorIndexOfIngredients)) {
          _tmp = null;
        } else {
          _tmp = _cursor.getString(_cursorIndexOfIngredients);
        }
        _tmpIngredients = Converters.fromString(_tmp);
        _result.setIngredients(_tmpIngredients);
        final List<String> _tmpSteps;
        final String _tmp_1;
        if (_cursor.isNull(_cursorIndexOfSteps)) {
          _tmp_1 = null;
        } else {
          _tmp_1 = _cursor.getString(_cursorIndexOfSteps);
        }
        _tmpSteps = Converters.fromString(_tmp_1);
        _result.setSteps(_tmpSteps);
        final float _tmpTotalRating;
        _tmpTotalRating = _cursor.getFloat(_cursorIndexOfTotalRating);
        _result.setTotalRating(_tmpTotalRating);
        final int _tmpRatingCount;
        _tmpRatingCount = _cursor.getInt(_cursorIndexOfRatingCount);
        _result.setRatingCount(_tmpRatingCount);
        final boolean _tmpIsFeatured;
        final int _tmp_2;
        _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
        _tmpIsFeatured = _tmp_2 != 0;
        _result.setFeatured(_tmpIsFeatured);
        final boolean _tmpIsSuggested;
        final int _tmp_3;
        _tmp_3 = _cursor.getInt(_cursorIndexOfIsSuggested);
        _tmpIsSuggested = _tmp_3 != 0;
        _result.setSuggested(_tmpIsSuggested);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
