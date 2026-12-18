package com.google.android.play.core.assetpacks;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class AssetPackExtractionService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    x f10772a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f10772a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        v1.a(getApplicationContext()).b(this);
    }
}
