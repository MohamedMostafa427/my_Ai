package r9;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.k;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.r;
import w9.u;
import w9.w;
import w9.x;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f17170o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.internal.http2.b f17172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f17175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f17176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f17177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f17179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f17180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0238d f17181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0238d f17182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ErrorCode f17183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f17184n;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17185a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w9.c f17186c = new w9.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r f17187e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f17188h;

        public b(boolean z10) {
            this.f17185a = z10;
        }

        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            d dVar = d.this;
            synchronized (dVar) {
                try {
                    dVar.s().v();
                    while (dVar.r() >= dVar.q() && !this.f17185a && !this.f17188h && dVar.h() == null) {
                        try {
                            dVar.D();
                        } catch (Throwable th) {
                            dVar.s().C();
                            throw th;
                        }
                    }
                    dVar.s().C();
                    dVar.c();
                    jMin = Math.min(dVar.q() - dVar.r(), this.f17186c.size());
                    dVar.B(dVar.r() + jMin);
                    z11 = z10 && jMin == this.f17186c.size();
                    m mVar = m.f18828a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d.this.s().v();
            try {
                d.this.g().Y0(d.this.j(), z11, this.f17186c, jMin);
            } finally {
                d.this.s().C();
            }
        }

        public final boolean b() {
            return this.f17188h;
        }

        @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            if (l9.d.f15530h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            d dVar2 = d.this;
            synchronized (dVar2) {
                if (this.f17188h) {
                    return;
                }
                boolean z10 = dVar2.h() == null;
                m mVar = m.f18828a;
                if (!d.this.o().f17185a) {
                    boolean z11 = this.f17186c.size() > 0;
                    if (this.f17187e != null) {
                        while (this.f17186c.size() > 0) {
                            a(false);
                        }
                        okhttp3.internal.http2.b bVarG = d.this.g();
                        int iJ = d.this.j();
                        r rVar = this.f17187e;
                        k.c(rVar);
                        bVarG.Z0(iJ, z10, l9.d.O(rVar));
                    } else if (z11) {
                        while (this.f17186c.size() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        d.this.g().Y0(d.this.j(), true, null, 0L);
                    }
                }
                synchronized (d.this) {
                    this.f17188h = true;
                    m mVar2 = m.f18828a;
                }
                d.this.g().flush();
                d.this.b();
            }
        }

        public final boolean d() {
            return this.f17185a;
        }

        @Override // w9.u, java.io.Flushable
        public void flush() throws IOException {
            d dVar = d.this;
            if (l9.d.f15530h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            d dVar2 = d.this;
            synchronized (dVar2) {
                dVar2.c();
                m mVar = m.f18828a;
            }
            while (this.f17186c.size() > 0) {
                a(false);
                d.this.g().flush();
            }
        }

        @Override // w9.u
        public x i() {
            return d.this.s();
        }

        @Override // w9.u
        public void r0(w9.c source, long j10) throws IOException {
            k.f(source, "source");
            d dVar = d.this;
            if (!l9.d.f15530h || !Thread.holdsLock(dVar)) {
                this.f17186c.r0(source, j10);
                while (this.f17186c.size() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class c implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f17190a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17191c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final w9.c f17192e = new w9.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final w9.c f17193h = new w9.c();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private r f17194i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f17195j;

        public c(long j10, boolean z10) {
            this.f17190a = j10;
            this.f17191c = z10;
        }

        private final void k(long j10) {
            d dVar = d.this;
            if (!l9.d.f15530h || !Thread.holdsLock(dVar)) {
                d.this.g().X0(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
        }

        public final boolean a() {
            return this.f17195j;
        }

        public final boolean b() {
            return this.f17191c;
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            d dVar = d.this;
            synchronized (dVar) {
                this.f17195j = true;
                size = this.f17193h.size();
                this.f17193h.d();
                k.d(dVar, "null cannot be cast to non-null type java.lang.Object");
                dVar.notifyAll();
                m mVar = m.f18828a;
            }
            if (size > 0) {
                k(size);
            }
            d.this.b();
        }

        public final void d(w9.e source, long j10) throws EOFException {
            boolean z10;
            boolean z11;
            k.f(source, "source");
            d dVar = d.this;
            if (l9.d.f15530h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (d.this) {
                    z10 = this.f17191c;
                    z11 = this.f17193h.size() + j11 > this.f17190a;
                    m mVar = m.f18828a;
                }
                if (z11) {
                    source.skip(j11);
                    d.this.f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j11);
                    return;
                }
                long jH0 = source.h0(this.f17192e, j11);
                if (jH0 == -1) {
                    throw new EOFException();
                }
                j11 -= jH0;
                d dVar2 = d.this;
                synchronized (dVar2) {
                    try {
                        if (this.f17195j) {
                            this.f17192e.d();
                        } else {
                            boolean z12 = this.f17193h.size() == 0;
                            this.f17193h.w0(this.f17192e);
                            if (z12) {
                                k.d(dVar2, "null cannot be cast to non-null type java.lang.Object");
                                dVar2.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            k(j10);
        }

        public final void e(boolean z10) {
            this.f17191c = z10;
        }

        public final void f(r rVar) {
            this.f17194i = rVar;
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            IOException iOExceptionI;
            boolean z10;
            long jH0;
            k.f(sink, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            while (true) {
                d dVar = d.this;
                synchronized (dVar) {
                    dVar.m().v();
                    try {
                        if (dVar.h() == null || this.f17191c) {
                            iOExceptionI = null;
                        } else {
                            iOExceptionI = dVar.i();
                            if (iOExceptionI == null) {
                                ErrorCode errorCodeH = dVar.h();
                                k.c(errorCodeH);
                                iOExceptionI = new StreamResetException(errorCodeH);
                            }
                        }
                        if (this.f17195j) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.f17193h.size() > j11) {
                            w9.c cVar = this.f17193h;
                            jH0 = cVar.h0(sink, Math.min(j10, cVar.size()));
                            dVar.A(dVar.l() + jH0);
                            long jL = dVar.l() - dVar.k();
                            if (iOExceptionI == null && jL >= dVar.g().u0().c() / 2) {
                                dVar.g().d1(dVar.j(), jL);
                                dVar.z(dVar.l());
                            }
                        } else {
                            if (!this.f17191c && iOExceptionI == null) {
                                dVar.D();
                                z10 = true;
                            }
                            jH0 = -1;
                        }
                        dVar.m().C();
                        m mVar = m.f18828a;
                    } catch (Throwable th) {
                        dVar.m().C();
                        throw th;
                    }
                    throw th;
                }
                if (!z10) {
                    if (jH0 != -1) {
                        return jH0;
                    }
                    if (iOExceptionI == null) {
                        return -1L;
                    }
                    throw iOExceptionI;
                }
                j11 = 0;
            }
        }

        @Override // w9.w
        public x i() {
            return d.this.m();
        }
    }

    /* JADX INFO: renamed from: r9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class C0238d extends w9.b {
        public C0238d() {
        }

        @Override // w9.b
        protected void B() {
            d.this.f(ErrorCode.CANCEL);
            d.this.g().R0();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // w9.b
        protected IOException x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public d(int i10, okhttp3.internal.http2.b connection, boolean z10, boolean z11, r rVar) {
        k.f(connection, "connection");
        this.f17171a = i10;
        this.f17172b = connection;
        this.f17176f = connection.w0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f17177g = arrayDeque;
        this.f17179i = new c(connection.u0().c(), z11);
        this.f17180j = new b(z10);
        this.f17181k = new C0238d();
        this.f17182l = new C0238d();
        if (rVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(rVar);
        }
    }

    private final boolean e(ErrorCode errorCode, IOException iOException) {
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f17183m != null) {
                return false;
            }
            this.f17183m = errorCode;
            this.f17184n = iOException;
            k.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f17179i.b() && this.f17180j.d()) {
                return false;
            }
            m mVar = m.f18828a;
            this.f17172b.Q0(this.f17171a);
            return true;
        }
    }

    public final void A(long j10) {
        this.f17173c = j10;
    }

    public final void B(long j10) {
        this.f17175e = j10;
    }

    public final synchronized r C() {
        Object objRemoveFirst;
        this.f17181k.v();
        while (this.f17177g.isEmpty() && this.f17183m == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f17181k.C();
                throw th;
            }
        }
        this.f17181k.C();
        if (this.f17177g.isEmpty()) {
            IOException iOException = this.f17184n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f17183m;
            k.c(errorCode);
            throw new StreamResetException(errorCode);
        }
        objRemoveFirst = this.f17177g.removeFirst();
        k.e(objRemoveFirst, "headersQueue.removeFirst()");
        return (r) objRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            k.d(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final x E() {
        return this.f17182l;
    }

    public final void a(long j10) {
        this.f17176f += j10;
        if (j10 > 0) {
            k.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean zU;
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.f17179i.b() && this.f17179i.a() && (this.f17180j.d() || this.f17180j.b());
                zU = u();
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(ErrorCode.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.f17172b.Q0(this.f17171a);
        }
    }

    public final void c() throws IOException {
        if (this.f17180j.b()) {
            throw new IOException("stream closed");
        }
        if (this.f17180j.d()) {
            throw new IOException("stream finished");
        }
        if (this.f17183m != null) {
            IOException iOException = this.f17184n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f17183m;
            k.c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void d(ErrorCode rstStatusCode, IOException iOException) {
        k.f(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, iOException)) {
            this.f17172b.b1(this.f17171a, rstStatusCode);
        }
    }

    public final void f(ErrorCode errorCode) {
        k.f(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.f17172b.c1(this.f17171a, errorCode);
        }
    }

    public final okhttp3.internal.http2.b g() {
        return this.f17172b;
    }

    public final synchronized ErrorCode h() {
        return this.f17183m;
    }

    public final IOException i() {
        return this.f17184n;
    }

    public final int j() {
        return this.f17171a;
    }

    public final long k() {
        return this.f17174d;
    }

    public final long l() {
        return this.f17173c;
    }

    public final C0238d m() {
        return this.f17181k;
    }

    public final u n() {
        synchronized (this) {
            try {
                if (!this.f17178h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f17180j;
    }

    public final b o() {
        return this.f17180j;
    }

    public final c p() {
        return this.f17179i;
    }

    public final long q() {
        return this.f17176f;
    }

    public final long r() {
        return this.f17175e;
    }

    public final C0238d s() {
        return this.f17182l;
    }

    public final boolean t() {
        return this.f17172b.f0() == ((this.f17171a & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f17183m != null) {
                return false;
            }
            if (this.f17179i.b() || this.f17179i.a()) {
                if ((this.f17180j.d() || this.f17180j.b()) && this.f17178h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final x v() {
        return this.f17181k;
    }

    public final void w(w9.e source, int i10) {
        k.f(source, "source");
        if (!l9.d.f15530h || !Thread.holdsLock(this)) {
            this.f17179i.d(source, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(r headers, boolean z10) {
        boolean zU;
        k.f(headers, "headers");
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f17178h && z10) {
                    this.f17179i.f(headers);
                } else {
                    this.f17178h = true;
                    this.f17177g.add(headers);
                }
                if (z10) {
                    this.f17179i.e(true);
                }
                zU = u();
                k.d(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.f17172b.Q0(this.f17171a);
    }

    public final synchronized void y(ErrorCode errorCode) {
        k.f(errorCode, "errorCode");
        if (this.f17183m == null) {
            this.f17183m = errorCode;
            k.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.f17174d = j10;
    }
}
