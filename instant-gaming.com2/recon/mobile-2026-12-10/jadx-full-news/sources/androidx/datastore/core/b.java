package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f3012a;

    public b(int i10) {
        this.f3012a = new AtomicInteger(i10);
    }

    public final int a() {
        return this.f3012a.decrementAndGet();
    }

    public final int b() {
        return this.f3012a.get();
    }

    public final int c() {
        return this.f3012a.getAndIncrement();
    }

    public final int d() {
        return this.f3012a.incrementAndGet();
    }
}
