package com.tan.cookbook.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME      = "tan_cookbook_prefs";
    private static final String KEY_USER_ID    = "user_id";
    private static final String KEY_EMAIL      = "user_email";
    private static final String KEY_DARK_MODE  = "dark_mode";
    private static final String KEY_NOTIF      = "notifications";
    private static final String KEY_REMINDER   = "reminder";
    private static final String KEY_LANGUAGE   = "language";
    private static final String KEY_AVATAR     = "avatar_index";

    private static SessionManager instance;
    private final SharedPreferences prefs;

    private SessionManager(Context ctx) {
        prefs = ctx.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized SessionManager getInstance(Context context) {
        if (instance == null) instance = new SessionManager(context);
        return instance;
    }

    // --- User ---
    public void saveUserId(int id)          { prefs.edit().putInt(KEY_USER_ID, id).apply(); }
    public int  getUserId()                 { return prefs.getInt(KEY_USER_ID, -1); }
    public boolean isLoggedIn()             { return getUserId() != -1; }
    public void saveUserEmail(String email) { prefs.edit().putString(KEY_EMAIL, email).apply(); }
    public String getUserEmail()            { return prefs.getString(KEY_EMAIL, ""); }

    public void logout() {
        prefs.edit().remove(KEY_USER_ID).remove(KEY_EMAIL).apply();
    }

    // --- Avatar ---
    public void setAvatarIndex(int i) { prefs.edit().putInt(KEY_AVATAR, i).apply(); }
    public int  getAvatarIndex()      { return prefs.getInt(KEY_AVATAR, 0); }

    // --- Settings ---
    public void setDarkMode(boolean v)      { prefs.edit().putBoolean(KEY_DARK_MODE, v).apply(); }
    public boolean isDarkMode()             { return prefs.getBoolean(KEY_DARK_MODE, false); }
    public void setNotifications(boolean v) { prefs.edit().putBoolean(KEY_NOTIF, v).apply(); }
    public boolean isNotificationsOn()      { return prefs.getBoolean(KEY_NOTIF, true); }
    public void setReminder(boolean v)      { prefs.edit().putBoolean(KEY_REMINDER, v).apply(); }
    public boolean isReminderOn()           { return prefs.getBoolean(KEY_REMINDER, false); }
    public void setLanguage(String v)       { prefs.edit().putString(KEY_LANGUAGE, v).apply(); }
    public String getLanguage()             { return prefs.getString(KEY_LANGUAGE, "Tiếng Việt"); }
    public void clearAll()                  { prefs.edit().clear().apply(); }
}