package com.instantgaming.android.Activities.Widget;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class NewsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        j.f(intent, "intent");
        ArrayList arrayList = new ArrayList();
        if (intent.hasExtra("news_items") && (arrayList = intent.getParcelableArrayListExtra("news_items")) == null) {
            arrayList = new ArrayList();
        }
        Context applicationContext = getApplicationContext();
        j.e(applicationContext, "getApplicationContext(...)");
        return new NewsWidgetListDataProvider(applicationContext, arrayList, intent);
    }
}
