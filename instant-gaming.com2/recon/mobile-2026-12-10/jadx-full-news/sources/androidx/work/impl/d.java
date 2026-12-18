package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.work.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f5656a = l0.h.a(Looper.getMainLooper());

    @Override // androidx.work.d0
    public void a(long j10, Runnable runnable) {
        this.f5656a.postDelayed(runnable, j10);
    }

    @Override // androidx.work.d0
    public void b(Runnable runnable) {
        this.f5656a.removeCallbacks(runnable);
    }
}
