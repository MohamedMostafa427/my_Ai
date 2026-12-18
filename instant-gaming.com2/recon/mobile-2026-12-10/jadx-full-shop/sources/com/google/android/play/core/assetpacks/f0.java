package com.google.android.play.core.assetpacks;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c6.f0 f10848c = new c6.f0("AssetPackStateListenerRegistryV2");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f10849a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f10850b = new Handler(Looper.getMainLooper());

    f0() {
    }

    final synchronized void a(AssetPackState assetPackState) {
        Iterator it = new HashSet(this.f10849a).iterator();
        while (it.hasNext()) {
            ((h6.a) it.next()).a(assetPackState);
        }
    }

    final void b(final AssetPackState assetPackState) {
        this.f10850b.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f10836a.a(assetPackState);
            }
        });
    }
}
