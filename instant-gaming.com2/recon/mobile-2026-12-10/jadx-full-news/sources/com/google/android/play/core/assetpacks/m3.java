package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f10991c = new c6.f0("PackageStateCache");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10993b = -1;

    m3(Context context) {
        this.f10992a = context;
    }

    public final synchronized int a() {
        if (this.f10993b == -1) {
            try {
                this.f10993b = this.f10992a.getPackageManager().getPackageInfo(this.f10992a.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                f10991c.b("The current version of the app could not be retrieved", new Object[0]);
            }
        }
        return this.f10993b;
    }
}
