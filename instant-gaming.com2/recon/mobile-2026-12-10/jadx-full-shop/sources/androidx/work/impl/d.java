package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.work.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f5651a = l0.h.a(Looper.getMainLooper());

    @Override // androidx.work.d0
    public void a(long j10, Runnable runnable) {
        this.f5651a.postDelayed(runnable, j10);
    }

    @Override // androidx.work.d0
    public void b(Runnable runnable) {
        this.f5651a.removeCallbacks(runnable);
    }
}
