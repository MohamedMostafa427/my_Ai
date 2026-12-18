package com.google.android.play.core.assetpacks;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f10834c = new c6.f0("AssetPackStateListenerRegistryV2");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f10835a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10836b = new Handler(Looper.getMainLooper());

    f0() {
    }

    final synchronized void a(AssetPackState assetPackState) {
        Iterator it = new HashSet(this.f10835a).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(assetPackState);
        }
    }

    final void b(final AssetPackState assetPackState) {
        this.f10836b.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f10822a.a(assetPackState);
            }
        });
    }
}
