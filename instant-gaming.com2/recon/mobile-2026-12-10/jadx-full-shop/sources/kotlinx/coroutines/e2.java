package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 extends kotlin.coroutines.a implements u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e2 f15158c = new e2();

    private e2() {
        super(u1.f15361f);
    }

    @Override // kotlinx.coroutines.u1
    public boolean b() {
        return true;
    }

    @Override // kotlinx.coroutines.u1
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.u1
    public a1 n(m8.l lVar) {
        return f2.f15169a;
    }

    @Override // kotlinx.coroutines.u1
    public CancellationException p() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.u1
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.u1
    public s u0(u uVar) {
        return f2.f15169a;
    }

    @Override // kotlinx.coroutines.u1
    public a1 z(boolean z10, boolean z11, m8.l lVar) {
        return f2.f15169a;
    }

    @Override // kotlinx.coroutines.u1, kotlinx.coroutines.channels.p
    public void d(CancellationException cancellationException) {
    }
}
