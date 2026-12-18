package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15067b = AtomicIntegerFieldUpdater.newUpdater(a0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f15068a;

    public a0(Throwable th, boolean z10) {
        this.f15068a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f15067b.get(this) == 1;
    }

    public final boolean c() {
        return f15067b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return n0.a(this) + '[' + this.f15068a + ']';
    }

    public /* synthetic */ a0(Throwable th, boolean z10, int i10, kotlin.jvm.internal.f fVar) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
