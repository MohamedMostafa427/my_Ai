package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15083b = AtomicIntegerFieldUpdater.newUpdater(a0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f15084a;

    public a0(Throwable th, boolean z10) {
        this.f15084a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f15083b.get(this) == 1;
    }

    public final boolean c() {
        return f15083b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return n0.a(this) + '[' + this.f15084a + ']';
    }

    public /* synthetic */ a0(Throwable th, boolean z10, int i10, kotlin.jvm.internal.f fVar) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
