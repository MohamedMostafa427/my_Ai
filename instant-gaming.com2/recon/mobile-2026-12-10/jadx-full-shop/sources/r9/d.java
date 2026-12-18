package r9;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.j;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.r;
import w9.u;
import w9.w;
import w9.x;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f17186o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.internal.http2.b f17188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f17191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f17192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f17193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f17195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f17196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0239d f17197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0239d f17198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ErrorCode f17199m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f17200n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17201a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w9.c f17202c = new w9.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r f17203e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f17204h;

        public b(boolean z10) {
            this.f17201a = z10;
        }

        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            d dVar = d.this;
            synchronized (dVar) {
                try {
                    dVar.s().v();
                    while (dVar.r() >= dVar.q() && !this.f17201a && !this.f17204h && dVar.h() == null) {
                        try {
                            dVar.D();
                        } catch (Throwable th) {
                            dVar.s().C();
                            throw th;
                        }
                    }
                    dVar.s().C();
                    dVar.c();
                    jMin = Math.min(dVar.q() - dVar.r(), this.f17202c.size());
                    dVar.B(dVar.r() + jMin);
                    z11 = z10 && jMin == this.f17202c.size();
                    m mVar = m.f18844a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d.this.s().v();
            try {
                d.this.g().Y0(d.this.j(), z11, this.f17202c, jMin);
            } finally {
                d.this.s().C();
            }
        }

        public final boolean b() {
            return this.f17204h;
        }

        @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            if (l9.d.f15546h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            d dVar2 = d.this;
            synchronized (dVar2) {
                if (this.f17204h) {
                    return;
                }
                boolean z10 = dVar2.h() == null;
                m mVar = m.f18844a;
                if (!d.this.o().f17201a) {
                    boolean z11 = this.f17202c.size() > 0;
                    if (this.f17203e != null) {
                        while (this.f17202c.size() > 0) {
                            a(false);
                        }
                        okhttp3.internal.http2.b bVarG = d.this.g();
                        int iJ = d.this.j();
                        r rVar = this.f17203e;
                        j.c(rVar);
                        bVarG.Z0(iJ, z10, l9.d.O(rVar));
                    } else if (z11) {
                        while (this.f17202c.size() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        d.this.g().Y0(d.this.j(), true, null, 0L);
                    }
                }
                synchronized (d.this) {
                    this.f17204h = true;
                    m mVar2 = m.f18844a;
                }
                d.this.g().flush();
                d.this.b();
            }
        }

        public final boolean d() {
            return this.f17201a;
        }

        @Override // w9.u, java.io.Flushable
        public void flush() throws IOException {
            d dVar = d.this;
            if (l9.d.f15546h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            d dVar2 = d.this;
            synchronized (dVar2) {
                dVar2.c();
                m mVar = m.f18844a;
            }
            while (this.f17202c.size() > 0) {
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
            j.f(source, "source");
            d dVar = d.this;
            if (!l9.d.f15546h || !Thread.holdsLock(dVar)) {
                this.f17202c.r0(source, j10);
                while (this.f17202c.size() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class c implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f17206a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17207c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final w9.c f17208e = new w9.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final w9.c f17209h = new w9.c();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private r f17210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f17211j;

        public c(long j10, boolean z10) {
            this.f17206a = j10;
            this.f17207c = z10;
        }

        private final void k(long j10) {
            d dVar = d.this;
            if (!l9.d.f15546h || !Thread.holdsLock(dVar)) {
                d.this.g().X0(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
        }

        public final boolean a() {
            return this.f17211j;
        }

        public final boolean b() {
            return this.f17207c;
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            d dVar = d.this;
            synchronized (dVar) {
                this.f17211j = true;
                size = this.f17209h.size();
                this.f17209h.d();
                j.d(dVar, "null cannot be cast to non-null type java.lang.Object");
                dVar.notifyAll();
                m mVar = m.f18844a;
            }
            if (size > 0) {
                k(size);
            }
            d.this.b();
        }

        public final void d(w9.e source, long j10) throws EOFException {
            boolean z10;
            boolean z11;
            j.f(source, "source");
            d dVar = d.this;
            if (l9.d.f15546h && Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dVar);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (d.this) {
                    z10 = this.f17207c;
                    z11 = this.f17209h.size() + j11 > this.f17206a;
                    m mVar = m.f18844a;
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
                long jH0 = source.h0(this.f17208e, j11);
                if (jH0 == -1) {
                    throw new EOFException();
                }
                j11 -= jH0;
                d dVar2 = d.this;
                synchronized (dVar2) {
                    try {
                        if (this.f17211j) {
                            this.f17208e.d();
                        } else {
                            boolean z12 = this.f17209h.size() == 0;
                            this.f17209h.w0(this.f17208e);
                            if (z12) {
                                j.d(dVar2, "null cannot be cast to non-null type java.lang.Object");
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
            this.f17207c = z10;
        }

        public final void f(r rVar) {
            this.f17210i = rVar;
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            IOException iOExceptionI;
            boolean z10;
            long jH0;
            j.f(sink, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            while (true) {
                d dVar = d.this;
                synchronized (dVar) {
                    dVar.m().v();
                    try {
                        if (dVar.h() == null || this.f17207c) {
                            iOExceptionI = null;
                        } else {
                            iOExceptionI = dVar.i();
                            if (iOExceptionI == null) {
                                ErrorCode errorCodeH = dVar.h();
                                j.c(errorCodeH);
                                iOExceptionI = new StreamResetException(errorCodeH);
                            }
                        }
                        if (this.f17211j) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.f17209h.size() > j11) {
                            w9.c cVar = this.f17209h;
                            jH0 = cVar.h0(sink, Math.min(j10, cVar.size()));
                            dVar.A(dVar.l() + jH0);
                            long jL = dVar.l() - dVar.k();
                            if (iOExceptionI == null && jL >= dVar.g().u0().c() / 2) {
                                dVar.g().d1(dVar.j(), jL);
                                dVar.z(dVar.l());
                            }
                        } else {
                            if (!this.f17207c && iOExceptionI == null) {
                                dVar.D();
                                z10 = true;
                            }
                            jH0 = -1;
                        }
                        dVar.m().C();
                        m mVar = m.f18844a;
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class C0239d extends w9.b {
        public C0239d() {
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
        j.f(connection, "connection");
        this.f17187a = i10;
        this.f17188b = connection;
        this.f17192f = connection.w0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f17193g = arrayDeque;
        this.f17195i = new c(connection.u0().c(), z11);
        this.f17196j = new b(z10);
        this.f17197k = new C0239d();
        this.f17198l = new C0239d();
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
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f17199m != null) {
                return false;
            }
            this.f17199m = errorCode;
            this.f17200n = iOException;
            j.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f17195i.b() && this.f17196j.d()) {
                return false;
            }
            m mVar = m.f18844a;
            this.f17188b.Q0(this.f17187a);
            return true;
        }
    }

    public final void A(long j10) {
        this.f17189c = j10;
    }

    public final void B(long j10) {
        this.f17191e = j10;
    }

    public final synchronized r C() {
        Object objRemoveFirst;
        this.f17197k.v();
        while (this.f17193g.isEmpty() && this.f17199m == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f17197k.C();
                throw th;
            }
        }
        this.f17197k.C();
        if (this.f17193g.isEmpty()) {
            IOException iOException = this.f17200n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f17199m;
            j.c(errorCode);
            throw new StreamResetException(errorCode);
        }
        objRemoveFirst = this.f17193g.removeFirst();
        j.e(objRemoveFirst, "headersQueue.removeFirst()");
        return (r) objRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            j.d(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final x E() {
        return this.f17198l;
    }

    public final void a(long j10) {
        this.f17192f += j10;
        if (j10 > 0) {
            j.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean zU;
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.f17195i.b() && this.f17195i.a() && (this.f17196j.d() || this.f17196j.b());
                zU = u();
                m mVar = m.f18844a;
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
            this.f17188b.Q0(this.f17187a);
        }
    }

    public final void c() throws IOException {
        if (this.f17196j.b()) {
            throw new IOException("stream closed");
        }
        if (this.f17196j.d()) {
            throw new IOException("stream finished");
        }
        if (this.f17199m != null) {
            IOException iOException = this.f17200n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f17199m;
            j.c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void d(ErrorCode rstStatusCode, IOException iOException) {
        j.f(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, iOException)) {
            this.f17188b.b1(this.f17187a, rstStatusCode);
        }
    }

    public final void f(ErrorCode errorCode) {
        j.f(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.f17188b.c1(this.f17187a, errorCode);
        }
    }

    public final okhttp3.internal.http2.b g() {
        return this.f17188b;
    }

    public final synchronized ErrorCode h() {
        return this.f17199m;
    }

    public final IOException i() {
        return this.f17200n;
    }

    public final int j() {
        return this.f17187a;
    }

    public final long k() {
        return this.f17190d;
    }

    public final long l() {
        return this.f17189c;
    }

    public final C0239d m() {
        return this.f17197k;
    }

    public final u n() {
        synchronized (this) {
            try {
                if (!this.f17194h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f17196j;
    }

    public final b o() {
        return this.f17196j;
    }

    public final c p() {
        return this.f17195i;
    }

    public final long q() {
        return this.f17192f;
    }

    public final long r() {
        return this.f17191e;
    }

    public final C0239d s() {
        return this.f17198l;
    }

    public final boolean t() {
        return this.f17188b.f0() == ((this.f17187a & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f17199m != null) {
                return false;
            }
            if (this.f17195i.b() || this.f17195i.a()) {
                if ((this.f17196j.d() || this.f17196j.b()) && this.f17194h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final x v() {
        return this.f17197k;
    }

    public final void w(w9.e source, int i10) {
        j.f(source, "source");
        if (!l9.d.f15546h || !Thread.holdsLock(this)) {
            this.f17195i.d(source, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(r headers, boolean z10) {
        boolean zU;
        j.f(headers, "headers");
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f17194h && z10) {
                    this.f17195i.f(headers);
                } else {
                    this.f17194h = true;
                    this.f17193g.add(headers);
                }
                if (z10) {
                    this.f17195i.e(true);
                }
                zU = u();
                j.d(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.f17188b.Q0(this.f17187a);
    }

    public final synchronized void y(ErrorCode errorCode) {
        j.f(errorCode, "errorCode");
        if (this.f17199m == null) {
            this.f17199m = errorCode;
            j.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.f17190d = j10;
    }
}
