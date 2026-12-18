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
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import okhttp3.CertificatePinner;
import okhttp3.o;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements okhttp3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f16171a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f16172c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16173e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f16174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f16175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f16176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f16177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f16178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f16179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RealConnection f16180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private okhttp3.internal.connection.c f16182p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f16183q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f16184r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16185s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile boolean f16186t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile okhttp3.internal.connection.c f16187u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile RealConnection f16188v;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okhttp3.f f16189a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile AtomicInteger f16190c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f16191e;

        public a(e eVar, okhttp3.f responseCallback) {
            j.f(responseCallback, "responseCallback");
            this.f16191e = eVar;
            this.f16189a = responseCallback;
            this.f16190c = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            j.f(executorService, "executorService");
            o oVarN = this.f16191e.m().n();
            if (l9.d.f15546h && Thread.holdsLock(oVarN)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + oVarN);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f16191e.w(interruptedIOException);
                    this.f16189a.onFailure(this.f16191e, interruptedIOException);
                    this.f16191e.m().n().f(this);
                }
            } catch (Throwable th) {
                this.f16191e.m().n().f(this);
                throw th;
            }
        }

        public final e b() {
            return this.f16191e;
        }

        public final AtomicInteger c() {
            return this.f16190c;
        }

        public final String d() {
            return this.f16191e.r().i().h();
        }

        public final void e(a other) {
            j.f(other, "other");
            this.f16190c = other.f16190c;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            w wVarM;
            String str = "OkHttp " + this.f16191e.x();
            e eVar = this.f16191e;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.f16176j.v();
                try {
                    try {
                        z10 = true;
                        try {
                            this.f16189a.onResponse(eVar, eVar.s());
                            wVarM = eVar.m();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                s9.j.f17368a.g().j("Callback failure for " + eVar.D(), 4, e10);
                            } else {
                                this.f16189a.onFailure(eVar, e10);
                            }
                            wVarM = eVar.m();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                z7.a.a(iOException, th);
                                this.f16189a.onFailure(eVar, iOException);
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f16192a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            j.f(referent, "referent");
            this.f16192a = obj;
        }

        public final Object a() {
            return this.f16192a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends w9.b {
        c() {
        }

        @Override // w9.b
        protected void B() {
            e.this.cancel();
        }
    }

    public e(w client, x originalRequest, boolean z10) {
        j.f(client, "client");
        j.f(originalRequest, "originalRequest");
        this.f16171a = client;
        this.f16172c = originalRequest;
        this.f16173e = z10;
        this.f16174h = client.k().a();
        this.f16175i = client.p().a(this);
        c cVar = new c();
        cVar.g(client.h(), TimeUnit.MILLISECONDS);
        this.f16176j = cVar;
        this.f16177k = new AtomicBoolean();
        this.f16185s = true;
    }

    private final IOException C(IOException iOException) {
        if (this.f16181o || !this.f16176j.w()) {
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
        sb.append(this.f16173e ? "web socket" : "call");
        sb.append(" to ");
        sb.append(x());
        return sb.toString();
    }

    private final IOException g(IOException iOException) {
        Socket socketY;
        boolean z10 = l9.d.f15546h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.f16180n;
        if (realConnection != null) {
            if (z10 && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                socketY = y();
            }
            if (this.f16180n == null) {
                if (socketY != null) {
                    l9.d.n(socketY);
                }
                this.f16175i.k(this, realConnection);
            } else if (socketY != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionC = C(iOException);
        if (iOException == null) {
            this.f16175i.c(this);
            return iOExceptionC;
        }
        q qVar = this.f16175i;
        j.c(iOExceptionC);
        qVar.d(this, iOExceptionC);
        return iOExceptionC;
    }

    private final void h() {
        this.f16178l = s9.j.f17368a.g().h("response.body().close()");
        this.f16175i.e(this);
    }

    private final okhttp3.a j(s sVar) {
        SSLSocketFactory sSLSocketFactoryF;
        HostnameVerifier hostnameVerifierT;
        CertificatePinner certificatePinnerI;
        if (sVar.i()) {
            sSLSocketFactoryF = this.f16171a.F();
            hostnameVerifierT = this.f16171a.t();
            certificatePinnerI = this.f16171a.i();
        } else {
            sSLSocketFactoryF = null;
            hostnameVerifierT = null;
            certificatePinnerI = null;
        }
        return new okhttp3.a(sVar.h(), sVar.n(), this.f16171a.o(), this.f16171a.E(), sSLSocketFactoryF, hostnameVerifierT, certificatePinnerI, this.f16171a.A(), this.f16171a.z(), this.f16171a.y(), this.f16171a.l(), this.f16171a.B());
    }

    public final void A(RealConnection realConnection) {
        this.f16188v = realConnection;
    }

    public final void B() {
        if (this.f16181o) {
            throw new IllegalStateException("Check failed.");
        }
        this.f16181o = true;
        this.f16176j.w();
    }

    @Override // okhttp3.e
    public x a() {
        return this.f16172c;
    }

    @Override // okhttp3.e
    public void b(okhttp3.f responseCallback) {
        j.f(responseCallback, "responseCallback");
        if (!this.f16177k.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        h();
        this.f16171a.n().a(new a(this, responseCallback));
    }

    @Override // okhttp3.e
    public z c() {
        if (!this.f16177k.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f16176j.v();
        h();
        try {
            this.f16171a.n().b(this);
            return s();
        } finally {
            this.f16171a.n().g(this);
        }
    }

    @Override // okhttp3.e
    public void cancel() {
        if (this.f16186t) {
            return;
        }
        this.f16186t = true;
        okhttp3.internal.connection.c cVar = this.f16187u;
        if (cVar != null) {
            cVar.b();
        }
        RealConnection realConnection = this.f16188v;
        if (realConnection != null) {
            realConnection.d();
        }
        this.f16175i.f(this);
    }

    public final void f(RealConnection connection) {
        j.f(connection, "connection");
        if (!l9.d.f15546h || Thread.holdsLock(connection)) {
            if (this.f16180n != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f16180n = connection;
            connection.n().add(new b(this, this.f16178l));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f16171a, this.f16172c, this.f16173e);
    }

    public final void k(x request, boolean z10) {
        j.f(request, "request");
        if (this.f16182p != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f16184r) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f16183q) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f18844a;
        }
        if (z10) {
            this.f16179m = new d(this.f16174h, j(request.i()), this, this.f16175i);
        }
    }

    public final void l(boolean z10) {
        okhttp3.internal.connection.c cVar;
        synchronized (this) {
            if (!this.f16185s) {
                throw new IllegalStateException("released");
            }
            m mVar = m.f18844a;
        }
        if (z10 && (cVar = this.f16187u) != null) {
            cVar.d();
        }
        this.f16182p = null;
    }

    public final w m() {
        return this.f16171a;
    }

    public final RealConnection n() {
        return this.f16180n;
    }

    public final q o() {
        return this.f16175i;
    }

    public final boolean p() {
        return this.f16173e;
    }

    public final okhttp3.internal.connection.c q() {
        return this.f16182p;
    }

    public final x r() {
        return this.f16172c;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    public final z s() {
        ArrayList arrayList = new ArrayList();
        k.z(arrayList, this.f16171a.u());
        arrayList.add(new p9.j(this.f16171a));
        arrayList.add(new p9.a(this.f16171a.m()));
        this.f16171a.g();
        arrayList.add(new n9.a(null));
        arrayList.add(okhttp3.internal.connection.a.f16138a);
        if (!this.f16173e) {
            k.z(arrayList, this.f16171a.v());
        }
        arrayList.add(new p9.b(this.f16173e));
        p9.g gVar = new p9.g(this, arrayList, 0, null, this.f16172c, this.f16171a.j(), this.f16171a.C(), this.f16171a.H());
        boolean z10 = false;
        try {
            try {
                z zVarB = gVar.b(this.f16172c);
                if (u()) {
                    l9.d.m(zVarB);
                    throw new IOException("Canceled");
                }
                w(null);
                return zVarB;
            } catch (IOException e10) {
                z10 = true;
                IOException iOExceptionW = w(e10);
                j.d(iOExceptionW, "null cannot be cast to non-null type kotlin.Throwable");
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
        j.f(chain, "chain");
        synchronized (this) {
            if (!this.f16185s) {
                throw new IllegalStateException("released");
            }
            if (this.f16184r) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f16183q) {
                throw new IllegalStateException("Check failed.");
            }
            m mVar = m.f18844a;
        }
        d dVar = this.f16179m;
        j.c(dVar);
        okhttp3.internal.connection.c cVar = new okhttp3.internal.connection.c(this, this.f16175i, dVar, dVar.a(this.f16171a, chain));
        this.f16182p = cVar;
        this.f16187u = cVar;
        synchronized (this) {
            this.f16183q = true;
            this.f16184r = true;
        }
        if (this.f16186t) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public boolean u() {
        return this.f16186t;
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
        j.f(exchange, "exchange");
        if (j.a(exchange, this.f16187u)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.f16183q) {
                            if (z10) {
                                this.f16183q = false;
                            }
                            if (z11) {
                                this.f16184r = false;
                            }
                            z14 = this.f16183q;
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
                        } else if (z11 || !this.f16184r) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.f16183q = false;
                            }
                            if (z11) {
                                this.f16184r = false;
                            }
                            z14 = this.f16183q;
                            if (z14 || this.f16184r) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f16184r && !this.f16185s) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        m mVar = m.f18844a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    m mVar2 = m.f18844a;
                }
            }
            if (z12) {
                this.f16187u = null;
                RealConnection realConnection = this.f16180n;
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
                if (this.f16185s) {
                    this.f16185s = false;
                    if (!this.f16183q && !this.f16184r) {
                        z10 = true;
                    }
                }
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? g(iOException) : iOException;
    }

    public final String x() {
        return this.f16172c.i().p();
    }

    public final Socket y() {
        RealConnection realConnection = this.f16180n;
        j.c(realConnection);
        if (l9.d.f15546h && !Thread.holdsLock(realConnection)) {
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
            if (j.a(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i10);
        this.f16180n = null;
        if (listN.isEmpty()) {
            realConnection.B(System.nanoTime());
            if (this.f16174h.c(realConnection)) {
                return realConnection.D();
            }
        }
        return null;
    }

    public final boolean z() {
        d dVar = this.f16179m;
        j.c(dVar);
        return dVar.e();
    }
}
