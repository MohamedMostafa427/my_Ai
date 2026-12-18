package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.w2;
import x8.u;
import x8.x;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BufferedChannel f15143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f15144f;

    public i(long j10, i iVar, BufferedChannel bufferedChannel, int i10) {
        super(j10, iVar, i10);
        this.f15143e = bufferedChannel;
        this.f15144f = new AtomicReferenceArray(BufferedChannelKt.f15110b * 2);
    }

    private final void E(int i10, Object obj) {
        z().set(i10 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f15144f;
    }

    public final Object A(int i10) {
        return z().get(i10 * 2);
    }

    public final Object B(int i10) {
        return z().get((i10 * 2) + 1);
    }

    public final void C(int i10, boolean z10) {
        if (z10) {
            y().n1((this.f18602c * ((long) BufferedChannelKt.f15110b)) + ((long) i10));
        }
        t();
    }

    public final Object D(int i10) {
        Object objA = A(i10);
        w(i10);
        return objA;
    }

    public final void F(int i10, Object obj) {
        z().set((i10 * 2) + 1, obj);
    }

    public final void G(int i10, Object obj) {
        E(i10, obj);
    }

    @Override // x8.x
    public int r() {
        return BufferedChannelKt.f15110b;
    }

    @Override // x8.x
    public void s(int i10, Throwable th, kotlin.coroutines.d dVar) {
        m8.l lVar;
        m8.l lVar2;
        int i11 = BufferedChannelKt.f15110b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objA = A(i10);
        while (true) {
            Object objB = B(i10);
            if ((objB instanceof w2) || (objB instanceof r)) {
                if (v(i10, objB, z10 ? BufferedChannelKt.f15118j : BufferedChannelKt.f15119k)) {
                    w(i10);
                    C(i10, !z10);
                    if (!z10 || (lVar = y().f15104c) == null) {
                        return;
                    }
                    u.a(lVar, objA, dVar);
                    return;
                }
            } else {
                if (objB == BufferedChannelKt.f15118j || objB == BufferedChannelKt.f15119k) {
                    break;
                }
                if (objB != BufferedChannelKt.f15115g && objB != BufferedChannelKt.f15114f) {
                    if (objB == BufferedChannelKt.f15117i || objB == BufferedChannelKt.f15112d || objB == BufferedChannelKt.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objB).toString());
                }
            }
        }
        w(i10);
        if (!z10 || (lVar2 = y().f15104c) == null) {
            return;
        }
        u.a(lVar2, objA, dVar);
    }

    public final boolean v(int i10, Object obj, Object obj2) {
        return com.google.android.gms.internal.measurement.b.a(z(), (i10 * 2) + 1, obj, obj2);
    }

    public final void w(int i10) {
        E(i10, null);
    }

    public final Object x(int i10, Object obj) {
        return z().getAndSet((i10 * 2) + 1, obj);
    }

    public final BufferedChannel y() {
        BufferedChannel bufferedChannel = this.f15143e;
        kotlin.jvm.internal.j.c(bufferedChannel);
        return bufferedChannel;
    }
}
