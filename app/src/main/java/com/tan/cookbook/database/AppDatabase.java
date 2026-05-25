package com.tan.cookbook.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.tan.cookbook.models.CookingNote;
import com.tan.cookbook.models.Recipe;
import com.tan.cookbook.models.SavedRecipe;
import com.tan.cookbook.models.SearchHistory;
import com.tan.cookbook.models.User;
import com.tan.cookbook.utils.DataSeeder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
        entities = {Recipe.class, User.class, SavedRecipe.class,
                    CookingNote.class, SearchHistory.class},
        version = 1,
        exportSchema = false
)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;
    private static final ExecutorService dbExecutor = Executors.newFixedThreadPool(2);

    public abstract RecipeDao recipeDao();
    public abstract UserDao userDao();
    public abstract SavedRecipeDao savedRecipeDao();
    public abstract CookingNoteDao cookingNoteDao();
    public abstract SearchHistoryDao searchHistoryDao();

    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    final Context appCtx = context.getApplicationContext();
                    INSTANCE = Room.databaseBuilder(appCtx, AppDatabase.class, "tan_cookbook.db")
                            .addCallback(new Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    dbExecutor.execute(() -> {
                                        AppDatabase database = INSTANCE;
                                        if (database != null) {
                                            DataSeeder.seed(database);
                                        }
                                    });
                                }
                            })
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    public static ExecutorService getExecutor() {
        return dbExecutor;
    }
}
