package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class x implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.t f6018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ListenableFuture f6019d;

    public x(androidx.lifecycle.t state, ListenableFuture future) {
        kotlin.jvm.internal.k.f(state, "state");
        kotlin.jvm.internal.k.f(future, "future");
        this.f6018c = state;
        this.f6019d = future;
    }

    @Override // androidx.work.w
    public ListenableFuture getResult() {
        return this.f6019d;
    }
}
