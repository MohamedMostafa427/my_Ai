package com.instantgaming.android.Activities.Widget;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class WidgetNotification {
    public static final int WIDGET_REQUEST_CODE = 191001;

    public static void clearWidgetUpdate(Context context) {
        ((AlarmManager) context.getSystemService("alarm")).cancel(getWidgetAlarmIntent(context));
    }

    private static int[] getActiveWidgetIds(Context context) {
        return AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) NewsAppWidget.class));
    }

    private static PendingIntent getWidgetAlarmIntent(Context context) {
        return PendingIntent.getBroadcast(context, WIDGET_REQUEST_CODE, new Intent(context, (Class<?>) NewsAppWidget.class).setAction(NewsAppWidget.Companion.getACTION_AUTO_UPDATE()).putExtra("appWidgetIds", getActiveWidgetIds(context)), 335544320);
    }

    public static void scheduleWidgetUpdate(Context context) {
        if (getActiveWidgetIds(context) == null || getActiveWidgetIds(context).length <= 0) {
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent widgetAlarmIntent = getWidgetAlarmIntent(context);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        alarmManager.setInexactRepeating(1, calendar.getTimeInMillis(), 3600000L, widgetAlarmIntent);
    }
}
