package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class w implements Cloneable {
    public static final b H = new b(null);
    private static final List I = l9.d.w(Protocol.HTTP_2, Protocol.HTTP_1_1);
    private static final List J = l9.d.w(k.f16352i, k.f16354k);
    private final int A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final long F;
    private final okhttp3.internal.connection.g G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f16444a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f16445c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f16446e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q.c f16448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f16449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final okhttp3.b f16450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f16451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f16452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f16453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p f16454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Proxy f16455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ProxySelector f16456q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final okhttp3.b f16457r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final SocketFactory f16458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SSLSocketFactory f16459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final X509TrustManager f16460u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f16461v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f16462w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HostnameVerifier f16463x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CertificatePinner f16464y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final v9.c f16465z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        private int A;
        private long B;
        private okhttp3.internal.connection.g C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f16466a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private j f16467b = new j();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16468c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f16469d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q.c f16470e = l9.d.g(q.f16392b);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16471f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private okhttp3.b f16472g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f16473h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16474i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private m f16475j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p f16476k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Proxy f16477l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ProxySelector f16478m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private okhttp3.b f16479n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private SocketFactory f16480o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SSLSocketFactory f16481p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private X509TrustManager f16482q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f16483r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f16484s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private HostnameVerifier f16485t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private CertificatePinner f16486u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private v9.c f16487v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f16488w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f16489x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f16490y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f16491z;

        public a() {
            okhttp3.b bVar = okhttp3.b.f16016b;
            this.f16472g = bVar;
            this.f16473h = true;
            this.f16474i = true;
            this.f16475j = m.f16378b;
            this.f16476k = p.f16389b;
            this.f16479n = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.j.e(socketFactory, "getDefault()");
            this.f16480o = socketFactory;
            b bVar2 = w.H;
            this.f16483r = bVar2.a();
            this.f16484s = bVar2.b();
            this.f16485t = v9.d.f17776a;
            this.f16486u = CertificatePinner.f15976d;
            this.f16489x = 10000;
            this.f16490y = 10000;
            this.f16491z = 10000;
            this.B = 1024L;
        }

        public final ProxySelector A() {
            return this.f16478m;
        }

        public final int B() {
            return this.f16490y;
        }

        public final boolean C() {
            return this.f16471f;
        }

        public final okhttp3.internal.connection.g D() {
            return this.C;
        }

        public final SocketFactory E() {
            return this.f16480o;
        }

        public final SSLSocketFactory F() {
            return this.f16481p;
        }

        public final int G() {
            return this.f16491z;
        }

        public final X509TrustManager H() {
            return this.f16482q;
        }

        public final a I(long j10, TimeUnit unit) {
            kotlin.jvm.internal.j.f(unit, "unit");
            this.f16490y = l9.d.k("timeout", j10, unit);
            return this;
        }

        public final a J(boolean z10) {
            this.f16471f = z10;
            return this;
        }

        public final w a() {
            return new w(this);
        }

        public final a b(long j10, TimeUnit unit) {
            kotlin.jvm.internal.j.f(unit, "unit");
            this.f16489x = l9.d.k("timeout", j10, unit);
            return this;
        }

        public final a c(boolean z10) {
            this.f16473h = z10;
            return this;
        }

        public final a d(boolean z10) {
            this.f16474i = z10;
            return this;
        }

        public final okhttp3.b e() {
            return this.f16472g;
        }

        public final c f() {
            return null;
        }

        public final int g() {
            return this.f16488w;
        }

        public final v9.c h() {
            return this.f16487v;
        }

        public final CertificatePinner i() {
            return this.f16486u;
        }

        public final int j() {
            return this.f16489x;
        }

        public final j k() {
            return this.f16467b;
        }

        public final List l() {
            return this.f16483r;
        }

        public final m m() {
            return this.f16475j;
        }

        public final o n() {
            return this.f16466a;
        }

        public final p o() {
            return this.f16476k;
        }

        public final q.c p() {
            return this.f16470e;
        }

        public final boolean q() {
            return this.f16473h;
        }

        public final boolean r() {
            return this.f16474i;
        }

        public final HostnameVerifier s() {
            return this.f16485t;
        }

        public final List t() {
            return this.f16468c;
        }

        public final long u() {
            return this.B;
        }

        public final List v() {
            return this.f16469d;
        }

        public final int w() {
            return this.A;
        }

        public final List x() {
            return this.f16484s;
        }

        public final Proxy y() {
            return this.f16477l;
        }

        public final okhttp3.b z() {
            return this.f16479n;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a() {
            return w.J;
        }

        public final List b() {
            return w.I;
        }

        private b() {
        }
    }

    public w(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorA;
        kotlin.jvm.internal.j.f(builder, "builder");
        this.f16444a = builder.n();
        this.f16445c = builder.k();
        this.f16446e = l9.d.S(builder.t());
        this.f16447h = l9.d.S(builder.v());
        this.f16448i = builder.p();
        this.f16449j = builder.C();
        this.f16450k = builder.e();
        this.f16451l = builder.q();
        this.f16452m = builder.r();
        this.f16453n = builder.m();
        builder.f();
        this.f16454o = builder.o();
        this.f16455p = builder.y();
        if (builder.y() != null) {
            proxySelectorA = u9.a.f17694a;
        } else {
            proxySelectorA = builder.A();
            proxySelectorA = proxySelectorA == null ? ProxySelector.getDefault() : proxySelectorA;
            if (proxySelectorA == null) {
                proxySelectorA = u9.a.f17694a;
            }
        }
        this.f16456q = proxySelectorA;
        this.f16457r = builder.z();
        this.f16458s = builder.E();
        List listL = builder.l();
        this.f16461v = listL;
        this.f16462w = builder.x();
        this.f16463x = builder.s();
        this.A = builder.g();
        this.B = builder.j();
        this.C = builder.B();
        this.D = builder.G();
        this.E = builder.w();
        this.F = builder.u();
        okhttp3.internal.connection.g gVarD = builder.D();
        this.G = gVarD == null ? new okhttp3.internal.connection.g() : gVarD;
        if (listL == null || !listL.isEmpty()) {
            Iterator it = listL.iterator();
            while (it.hasNext()) {
                if (((k) it.next()).f()) {
                    if (builder.F() != null) {
                        this.f16459t = builder.F();
                        v9.c cVarH = builder.h();
                        kotlin.jvm.internal.j.c(cVarH);
                        this.f16465z = cVarH;
                        X509TrustManager x509TrustManagerH = builder.H();
                        kotlin.jvm.internal.j.c(x509TrustManagerH);
                        this.f16460u = x509TrustManagerH;
                        CertificatePinner certificatePinnerI = builder.i();
                        kotlin.jvm.internal.j.c(cVarH);
                        this.f16464y = certificatePinnerI.e(cVarH);
                    } else {
                        s9.j.a aVar = s9.j.f17368a;
                        X509TrustManager x509TrustManagerO = aVar.g().o();
                        this.f16460u = x509TrustManagerO;
                        s9.j jVarG = aVar.g();
                        kotlin.jvm.internal.j.c(x509TrustManagerO);
                        this.f16459t = jVarG.n(x509TrustManagerO);
                        v9.c.a aVar2 = v9.c.f17775a;
                        kotlin.jvm.internal.j.c(x509TrustManagerO);
                        v9.c cVarA = aVar2.a(x509TrustManagerO);
                        this.f16465z = cVarA;
                        CertificatePinner certificatePinnerI2 = builder.i();
                        kotlin.jvm.internal.j.c(cVarA);
                        this.f16464y = certificatePinnerI2.e(cVarA);
                    }
                }
            }
            this.f16459t = null;
            this.f16465z = null;
            this.f16460u = null;
            this.f16464y = CertificatePinner.f15976d;
        } else {
            this.f16459t = null;
            this.f16465z = null;
            this.f16460u = null;
            this.f16464y = CertificatePinner.f15976d;
        }
        G();
    }

    private final void G() {
        List list = this.f16446e;
        kotlin.jvm.internal.j.d(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f16446e).toString());
        }
        List list2 = this.f16447h;
        kotlin.jvm.internal.j.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f16447h).toString());
        }
        List list3 = this.f16461v;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((k) it.next()).f()) {
                    if (this.f16459t == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f16465z == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f16460u == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f16459t != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f16465z != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f16460u != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.j.a(this.f16464y, CertificatePinner.f15976d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final okhttp3.b A() {
        return this.f16457r;
    }

    public final ProxySelector B() {
        return this.f16456q;
    }

    public final int C() {
        return this.C;
    }

    public final boolean D() {
        return this.f16449j;
    }

    public final SocketFactory E() {
        return this.f16458s;
    }

    public final SSLSocketFactory F() {
        SSLSocketFactory sSLSocketFactory = this.f16459t;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int H() {
        return this.D;
    }

    public Object clone() {
        return super.clone();
    }

    public final okhttp3.b f() {
        return this.f16450k;
    }

    public final c g() {
        return null;
    }

    public final int h() {
        return this.A;
    }

    public final CertificatePinner i() {
        return this.f16464y;
    }

    public final int j() {
        return this.B;
    }

    public final j k() {
        return this.f16445c;
    }

    public final List l() {
        return this.f16461v;
    }

    public final m m() {
        return this.f16453n;
    }

    public final o n() {
        return this.f16444a;
    }

    public final p o() {
        return this.f16454o;
    }

    public final q.c p() {
        return this.f16448i;
    }

    public final boolean q() {
        return this.f16451l;
    }

    public final boolean r() {
        return this.f16452m;
    }

    public final okhttp3.internal.connection.g s() {
        return this.G;
    }

    public final HostnameVerifier t() {
        return this.f16463x;
    }

    public final List u() {
        return this.f16446e;
    }

    public final List v() {
        return this.f16447h;
    }

    public e w(x request) {
        kotlin.jvm.internal.j.f(request, "request");
        return new okhttp3.internal.connection.e(this, request, false);
    }

    public final int x() {
        return this.E;
    }

    public final List y() {
        return this.f16462w;
    }

    public final Proxy z() {
        return this.f16455p;
    }

    public w() {
        this(new a());
    }
}
