package com.instantgaming.android.Activities.Widget;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class NewsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        k.f(intent, "intent");
        ArrayList arrayList = new ArrayList();
        if (intent.hasExtra("news_items") && (arrayList = intent.getParcelableArrayListExtra("news_items")) == null) {
            arrayList = new ArrayList();
        }
        Context applicationContext = getApplicationContext();
        k.e(applicationContext, "getApplicationContext(...)");
        return new NewsWidgetListDataProvider(applicationContext, arrayList, intent);
    }
}
