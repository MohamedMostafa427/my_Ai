package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f3007a;

    public b(int i10) {
        this.f3007a = new AtomicInteger(i10);
    }

    public final int a() {
        return this.f3007a.decrementAndGet();
    }

    public final int b() {
        return this.f3007a.get();
    }

    public final int c() {
        return this.f3007a.getAndIncrement();
    }

    public final int d() {
        return this.f3007a.incrementAndGet();
    }
}
