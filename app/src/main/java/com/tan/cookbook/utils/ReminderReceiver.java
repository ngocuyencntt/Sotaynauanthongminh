package com.tan.cookbook.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ReminderReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        NotificationHelper.showSuggestion(context,
                "🍳 Đã đến giờ nấu ăn!",
                "Hôm nay bạn sẽ nấu món gì? Mở Tan để xem gợi ý nhé!");
    }
}