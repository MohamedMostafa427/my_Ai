package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f3066a;

    public b(boolean z10) {
        this.f3066a = new AtomicBoolean(z10);
    }

    public final boolean a() {
        return this.f3066a.get();
    }

    public final void b(boolean z10) {
        this.f3066a.set(z10);
    }
}
