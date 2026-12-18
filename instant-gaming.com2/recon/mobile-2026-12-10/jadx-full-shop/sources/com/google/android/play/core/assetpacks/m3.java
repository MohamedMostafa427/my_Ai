package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f11005c = new c6.f0("PackageStateCache");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11007b = -1;

    m3(Context context) {
        this.f11006a = context;
    }

    public final synchronized int a() {
        if (this.f11007b == -1) {
            try {
                this.f11007b = this.f11006a.getPackageManager().getPackageInfo(this.f11006a.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                f11005c.b("The current version of the app could not be retrieved", new Object[0]);
            }
        }
        return this.f11007b;
    }
}
