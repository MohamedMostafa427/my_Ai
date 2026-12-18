package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.y1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends kotlinx.coroutines.a implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d f15122h;

    public e(kotlin.coroutines.d dVar, d dVar2, boolean z10, boolean z11) {
        super(dVar, z10, z11);
        this.f15122h = dVar2;
    }

    @Override // kotlinx.coroutines.y1
    public void K(Throwable th) {
        CancellationException cancellationExceptionK0 = y1.K0(this, th, null, 1, null);
        this.f15122h.d(cancellationExceptionK0);
        I(cancellationExceptionK0);
    }

    protected final d W0() {
        return this.f15122h;
    }

    @Override // kotlinx.coroutines.y1, kotlinx.coroutines.u1, kotlinx.coroutines.channels.p
    public final void d(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(N(), null, this);
        }
        K(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.p
    public Object h() {
        return this.f15122h.h();
    }

    @Override // kotlinx.coroutines.channels.q
    public Object i(Object obj, e8.c cVar) {
        return this.f15122h.i(obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.p
    public f iterator() {
        return this.f15122h.iterator();
    }

    @Override // kotlinx.coroutines.channels.p
    public Object k(e8.c cVar) {
        return this.f15122h.k(cVar);
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean o(Throwable th) {
        return this.f15122h.o(th);
    }

    @Override // kotlinx.coroutines.channels.p
    public Object r(e8.c cVar) {
        Object objR = this.f15122h.r(cVar);
        kotlin.coroutines.intrinsics.a.f();
        return objR;
    }

    @Override // kotlinx.coroutines.channels.q
    public Object t(Object obj) {
        return this.f15122h.t(obj);
    }

    @Override // kotlinx.coroutines.channels.q
    public void u(m8.l lVar) {
        this.f15122h.u(lVar);
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean v() {
        return this.f15122h.v();
    }

    public final d V0() {
        return this;
    }
}
