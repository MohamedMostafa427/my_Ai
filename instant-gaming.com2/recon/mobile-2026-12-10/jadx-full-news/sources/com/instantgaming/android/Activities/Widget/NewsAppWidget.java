package com.instantgaming.android.Activities.Widget;

import Model.NewsWidget.NewsItem;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.instantgaming.android.Activities.WebViewActivity;
import com.instantgaming.android.news.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class NewsAppWidget extends AppWidgetProvider {
    public static final Companion Companion = new Companion(null);
    private static final String ACTION_AUTO_UPDATE = "com.instantgaming.android.news.AUTO_UPDATE";

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String getACTION_AUTO_UPDATE() {
            return NewsAppWidget.ACTION_AUTO_UPDATE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRemoteAdapter(Context context, RemoteViews remoteViews, List<NewsItem> list, int i10, AppWidgetManager appWidgetManager) {
        Intent intent = new Intent(context, (Class<?>) NewsWidgetService.class);
        intent.putParcelableArrayListExtra("news_items", new ArrayList<>(list));
        intent.putExtra("appWidgetId", i10);
        intent.putExtra("appWidgetMaxHeight", appWidgetManager.getAppWidgetOptions(i10).getInt("appWidgetMaxHeight"));
        intent.setData(Uri.parse(intent.toUri(1)));
        remoteViews.setRemoteAdapter(R.id.news_widget_list, intent);
        remoteViews.setEmptyView(R.id.news_widget_list, R.id.empty_view);
        Intent intent2 = new Intent(context, (Class<?>) WebViewActivity.class);
        intent2.putExtra("appWidgetId", i10);
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.addFlags(65536);
        intent2.setData(Uri.parse(intent2.toUri(1)));
        remoteViews.setPendingIntentTemplate(R.id.news_widget_list, PendingIntent.getActivity(context, (int) System.currentTimeMillis(), new Intent(context, (Class<?>) WebViewActivity.class), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i10, Bundle bundle) {
        int[] appWidgetIds = null;
        if (appWidgetManager != null) {
            appWidgetIds = appWidgetManager.getAppWidgetIds(context != null ? new ComponentName(context, (Class<?>) NewsAppWidget.class) : null);
        }
        if (context != null && appWidgetManager != null && appWidgetIds != null) {
            appWidgetManager.updateAppWidget(i10, new RemoteViews(context.getPackageName(), R.layout.list_news_widget));
            onUpdate(context, appWidgetManager, appWidgetIds);
        }
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i10, bundle);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(context != null ? new ComponentName(context, (Class<?>) NewsAppWidget.class) : null);
        if (context != null) {
            k.c(appWidgetManager);
            k.c(appWidgetIds);
            onUpdate(context, appWidgetManager, appWidgetIds);
        }
        appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetIds, R.id.news_widget_list);
        super.onReceive(context, intent);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        k.f(context, "context");
        k.f(appWidgetManager, "appWidgetManager");
        k.f(appWidgetIds, "appWidgetIds");
        int length = appWidgetIds.length;
        int i10 = 0;
        while (i10 < length) {
            Context context2 = context;
            int[] iArr = appWidgetIds;
            i.d(o1.f15272a, y0.b(), null, new NewsAppWidget$onUpdate$1$1(context2, appWidgetManager, appWidgetIds[i10], this, iArr, null), 2, null);
            i10++;
            appWidgetIds = iArr;
            context = context2;
        }
        super.onUpdate(context, appWidgetManager, appWidgetIds);
    }
}
