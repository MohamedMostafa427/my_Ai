package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class x implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.t f6013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ListenableFuture f6014d;

    public x(androidx.lifecycle.t state, ListenableFuture future) {
        kotlin.jvm.internal.j.f(state, "state");
        kotlin.jvm.internal.j.f(future, "future");
        this.f6013c = state;
        this.f6014d = future;
    }

    @Override // androidx.work.w
    public ListenableFuture getResult() {
        return this.f6014d;
    }
}
