package com.google.android.play.core.assetpacks;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class AssetPackExtractionService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    x f10758a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f10758a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        v1.a(getApplicationContext()).b(this);
    }
}
