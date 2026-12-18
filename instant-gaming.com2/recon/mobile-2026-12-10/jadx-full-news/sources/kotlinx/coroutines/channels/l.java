package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.UndeliveredElementException;
import x8.u;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class l extends BufferedChannel {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f15129q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final BufferOverflow f15130r;

    public l(int i10, BufferOverflow bufferOverflow, m8.l lVar) {
        super(i10, lVar);
        this.f15129q = i10;
        this.f15130r = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.m.b(BufferedChannel.class).b() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    static /* synthetic */ Object o1(l lVar, Object obj, e8.c cVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        Object objQ1 = lVar.q1(obj, true);
        if (!(objQ1 instanceof h.a)) {
            return z7.m.f18828a;
        }
        h.e(objQ1);
        m8.l lVar2 = lVar.f15088c;
        if (lVar2 == null || (undeliveredElementExceptionC = u.c(lVar2, obj, null, 2, null)) == null) {
            throw lVar.j0();
        }
        z7.a.a(undeliveredElementExceptionC, lVar.j0());
        throw undeliveredElementExceptionC;
    }

    private final Object p1(Object obj, boolean z10) {
        m8.l lVar;
        UndeliveredElementException undeliveredElementExceptionC;
        Object objT = super.t(obj);
        if (h.i(objT) || h.h(objT)) {
            return objT;
        }
        if (!z10 || (lVar = this.f15088c) == null || (undeliveredElementExceptionC = u.c(lVar, obj, null, 2, null)) == null) {
            return h.f15123b.c(z7.m.f18828a);
        }
        throw undeliveredElementExceptionC;
    }

    private final Object q1(Object obj, boolean z10) {
        return this.f15130r == BufferOverflow.DROP_LATEST ? p1(obj, z10) : e1(obj);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    public Object i(Object obj, e8.c cVar) {
        return o1(this, obj, cVar);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    public Object t(Object obj) {
        return q1(obj, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected boolean x0() {
        return this.f15130r == BufferOverflow.DROP_OLDEST;
    }
}
