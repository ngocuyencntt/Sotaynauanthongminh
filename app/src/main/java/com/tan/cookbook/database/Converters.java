package com.tan.cookbook.database;

import androidx.room.TypeConverter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Converters {
    private static final Gson gson = new Gson();

    @TypeConverter
    public static List<String> fromString(String value) {
        if (value == null || value.isEmpty()) {
            return new ArrayList<>();
        }
        Type listType = new TypeToken<List<String>>() {}.getType();
        List<String> list = gson.fromJson(value, listType);
        return list != null ? list : new ArrayList<>();
    }

    @TypeConverter
    public static String fromList(List<String> list) {
        if (list == null) {
            return gson.toJson(new ArrayList<>());
        }
        return gson.toJson(list);
    }
}