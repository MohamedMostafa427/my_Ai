package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.k;
import okhttp3.CertificatePinner;
import okhttp3.o;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import s9.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements okhttp3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f16155a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f16156c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16157e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f16158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f16159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f16160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f16161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f16162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f16163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RealConnection f16164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private okhttp3.internal.connection.c f16166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16167q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16168r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16169s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile boolean f16170t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile okhttp3.internal.connection.c f16171u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile RealConnection f16172v;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okhttp3.f f16173a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile AtomicInteger f16174c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f16175e;

        public a(e eVar, okhttp3.f responseCallback) {
            k.f(responseCallback, "responseCallback");
            this.f16175e = eVar;
            this.f16173a = responseCallback;
            this.f16174c = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            k.f(executorService, "executorService");
            o oVarN = this.f16175e.m().n();
            if (l9.d.f15530h && Thread.holdsLock(oVarN)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + oVarN);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f16175e.w(interruptedIOException);
                    this.f16173a.onFailure(this.f16175e, interruptedIOException);
                    this.f16175e.m().n().f(this);
                }
            } catch (Throwable th) {
                this.f16175e.m().n().f(this);
                throw th;
            }
        }

        public final e b() {
            return this.f16175e;
        }

        public final AtomicInteger c() {
            return this.f16174c;
        }

        public final String d() {
            return this.f16175e.r().i().h();
        }

        public final void e(a other) {
            k.f(other, "other");
            this.f16174c = other.f16174c;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            w wVarM;
            String str = "OkHttp " + this.f16175e.x();
            e eVar = this.f16175e;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.f16160j.v();
                try {
                    try {
                        z10 = true;
                        try {
                            this.f16173a.onResponse(eVar, eVar.s());
                            wVarM = eVar.m();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                j.f17352a.g().j("Callback failure for " + eVar.D(), 4, e10);
                            } else {
                                this.f16173a.onFailure(eVar, e10);
                            }
                            wVarM = eVar.m();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                z7.a.a(iOException, th);
                                this.f16173a.onFailure(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.m().n().f(this);
                        throw th3;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th4) {
                    z10 = false;
                    th = th4;
                }
                wVarM.n().f(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f16176a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            k.f(referent, "referent");
            this.f16176a = obj;
        }

        public final Object a() {
            return this.f16176a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c extends w9.b {
        c() {
        }

        @Override // w9.b
        protected void B() {
            e.this.cancel();
        }
    }

    public e(w client, x originalRequest, boolean z10) {
        k.f(client, "client");
        k.f(originalRequest, "originalRequest");
        this.f16155a = client;
        this.f16156c = originalRequest;
        this.f16157e = z10;
        this.f16158h = client.k().a();
        this.f16159i = client.p().a(this);
        c cVar = new c();
        cVar.g(client.h(), TimeUnit.MILLISECONDS);
        this.f16160j = cVar;
        this.f16161k = new AtomicBoolean();
        this.f16169s = true;
    }

    private final IOException C(IOException iOException) {
        if (this.f16165o || !this.f16160j.w()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String D() {
        StringBuilder sb = new StringBuilder();
        sb.append(u() ? "canceled " : "");
        sb.append(this.f16157e ? "web socket" : "call");
        sb.append(" to ");
        sb.append(x());
        return sb.toString();
    }

    private final IOException g(IOException iOException) {
        Socket socketY;
        boolean z10 = l9.d.f15530h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.f16164n;
        if (realConnection != null) {
            if (z10 && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                socketY = y();
            }
            if (this.f16164n == null) {
                if (socketY != null) {
                    l9.d.n(socketY);
                }
                this.f16159i.k(this, realConnection);
            } else if (socketY != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionC = C(iOException);
        if (iOException == null) {
            this.f16159i.c(this);
            return iOExceptionC;
        }
        q qVar = this.f16159i;
        k.c(iOExceptionC);
        qVar.d(this, iOExceptionC);
        return iOExceptionC;
    }

    private final void h() {
        this.f16162l = j.f17352a.g().h("response.body().close()");
        this.f16159i.e(this);
    }

    private final okhttp3.a j(s sVar) {
        SSLSocketFactory sSLSocketFactoryF;
        HostnameVerifier hostnameVerifierT;
        CertificatePinner certificatePinnerI;
        if (sVar.i()) {
            sSLSocketFactoryF = this.f16155a.F();
            hostnameVerifierT = this.f16155a.t();
            certificatePinnerI = this.f16155a.i();
        } else {
            sSLSocketFactoryF = null;
            hostnameVerifierT = null;
            certificatePinnerI = null;
        }
        return new okhttp3.a(sVar.h(), sVar.m(), this.f16155a.o(), this.f16155a.E(), sSLSocketFactoryF, hostnameVerifierT, certificatePinnerI, this.f16155a.A(), this.f16155a.z(), this.f16155a.y(), this.f16155a.l(), this.f16155a.B());
    }

    public final void A(RealConnection realConnection) {
        this.f16172v = realConnection;
    }

    public final void B() {
        if (this.f16165o) {
            throw new IllegalStateException("Check failed.");
        }
        this.f16165o = true;
        this.f16160j.w();
    }

    @Override // okhttp3.e
    public x a() {
        return this.f16156c;
    }

    @Override // okhttp3.e
    public void b(okhttp3.f responseCallback) {
        k.f(responseCallback, "responseCallback");
        if (!this.f16161k.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        h();
        this.f16155a.n().a(new a(this, responseCallback));
    }

    @Override // okhttp3.e
    public z c() {
        if (!this.f16161k.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f16160j.v();
        h();
        try {
            this.f16155a.n().b(this);
            return s();
        } finally {
            this.f16155a.n().g(this);
        }
    }

    @Override // okhttp3.e
    public void cancel() {
        if (this.f16170t) {
            return;
        }
        this.f16170t = true;
        okhttp3.internal.connection.c cVar = this.f16171u;
        if (cVar != null) {
            cVar.b();
        }
        RealConnection realConnection = this.f16172v;
        if (realConnection != null) {
            realConnection.d();
        }
        this.f16159i.f(this);
    }

    public final void f(RealConnection connection) {
        k.f(connection, "connection");
        if (!l9.d.f15530h || Thread.holdsLock(connection)) {
            if (this.f16164n != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f16164n = connection;
            connection.n().add(new b(this, this.f16162l));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f16155a, this.f16156c, this.f16157e);
    }

    public final void k(x request, boolean z10) {
        k.f(request, "request");
        if (this.f16166p != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f16168r) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f16167q) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f18828a;
        }
        if (z10) {
            this.f16163m = new d(this.f16158h, j(request.i()), this, this.f16159i);
        }
    }

    public final void l(boolean z10) {
        okhttp3.internal.connection.c cVar;
        synchronized (this) {
            if (!this.f16169s) {
                throw new IllegalStateException("released");
            }
            m mVar = m.f18828a;
        }
        if (z10 && (cVar = this.f16171u) != null) {
            cVar.d();
        }
        this.f16166p = null;
    }

    public final w m() {
        return this.f16155a;
    }

    public final RealConnection n() {
        return this.f16164n;
    }

    public final q o() {
        return this.f16159i;
    }

    public final boolean p() {
        return this.f16157e;
    }

    public final okhttp3.internal.connection.c q() {
        return this.f16166p;
    }

    public final x r() {
        return this.f16156c;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    public final z s() {
        ArrayList arrayList = new ArrayList();
        kotlin.collections.k.z(arrayList, this.f16155a.u());
        arrayList.add(new p9.j(this.f16155a));
        arrayList.add(new p9.a(this.f16155a.m()));
        this.f16155a.g();
        arrayList.add(new n9.a(null));
        arrayList.add(okhttp3.internal.connection.a.f16122a);
        if (!this.f16157e) {
            kotlin.collections.k.z(arrayList, this.f16155a.v());
        }
        arrayList.add(new p9.b(this.f16157e));
        p9.g gVar = new p9.g(this, arrayList, 0, null, this.f16156c, this.f16155a.j(), this.f16155a.C(), this.f16155a.H());
        boolean z10 = false;
        try {
            try {
                z zVarB = gVar.b(this.f16156c);
                if (u()) {
                    l9.d.m(zVarB);
                    throw new IOException("Canceled");
                }
                w(null);
                return zVarB;
            } catch (IOException e10) {
                z10 = true;
                IOException iOExceptionW = w(e10);
                k.d(iOExceptionW, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionW;
            }
        } catch (Throwable th) {
            if (!z10) {
                w(null);
            }
            throw th;
        }
        if (!z10) {
            w(null);
        }
        throw th;
    }

    public final okhttp3.internal.connection.c t(p9.g chain) throws IOException {
        k.f(chain, "chain");
        synchronized (this) {
            if (!this.f16169s) {
                throw new IllegalStateException("released");
            }
            if (this.f16168r) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f16167q) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f18828a;
        }
        d dVar = this.f16163m;
        k.c(dVar);
        okhttp3.internal.connection.c cVar = new okhttp3.internal.connection.c(this, this.f16159i, dVar, dVar.a(this.f16155a, chain));
        this.f16166p = cVar;
        this.f16171u = cVar;
        synchronized (this) {
            this.f16167q = true;
            this.f16168r = true;
        }
        if (this.f16170t) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public boolean u() {
        return this.f16170t;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException v(okhttp3.internal.connection.c exchange, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        k.f(exchange, "exchange");
        if (k.a(exchange, this.f16171u)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.f16167q) {
                            if (z10) {
                                this.f16167q = false;
                            }
                            if (z11) {
                                this.f16168r = false;
                            }
                            z14 = this.f16167q;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.f16168r) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.f16167q = false;
                            }
                            if (z11) {
                                this.f16168r = false;
                            }
                            z14 = this.f16167q;
                            if (z14 || this.f16168r) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f16168r && !this.f16169s) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        m mVar = m.f18828a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    m mVar2 = m.f18828a;
                }
            }
            if (z12) {
                this.f16171u = null;
                RealConnection realConnection = this.f16164n;
                if (realConnection != null) {
                    realConnection.s();
                }
            }
            if (z13) {
                return g(iOException);
            }
        }
        return iOException;
    }

    public final IOException w(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f16169s) {
                    this.f16169s = false;
                    if (!this.f16167q && !this.f16168r) {
                        z10 = true;
                    }
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? g(iOException) : iOException;
    }

    public final String x() {
        return this.f16156c.i().o();
    }

    public final Socket y() {
        RealConnection realConnection = this.f16164n;
        k.c(realConnection);
        if (l9.d.f15530h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List listN = realConnection.n();
        Iterator it = listN.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (k.a(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i10);
        this.f16164n = null;
        if (listN.isEmpty()) {
            realConnection.B(System.nanoTime());
            if (this.f16158h.c(realConnection)) {
                return realConnection.D();
            }
        }
        return null;
    }

    public final boolean z() {
        d dVar = this.f16163m;
        k.c(dVar);
        return dVar.e();
    }
}
