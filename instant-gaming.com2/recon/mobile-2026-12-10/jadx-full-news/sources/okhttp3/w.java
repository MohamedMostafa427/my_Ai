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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class w implements Cloneable {
    public static final b H = new b(null);
    private static final List I = l9.d.w(Protocol.HTTP_2, Protocol.HTTP_1_1);
    private static final List J = l9.d.w(k.f16336i, k.f16338k);
    private final int A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final long F;
    private final okhttp3.internal.connection.g G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f16428a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f16429c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f16430e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f16431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q.c f16432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f16433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final okhttp3.b f16434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f16435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f16436m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f16437n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p f16438o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Proxy f16439p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ProxySelector f16440q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final okhttp3.b f16441r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final SocketFactory f16442s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final SSLSocketFactory f16443t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final X509TrustManager f16444u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f16445v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f16446w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HostnameVerifier f16447x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CertificatePinner f16448y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final v9.c f16449z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        private int A;
        private long B;
        private okhttp3.internal.connection.g C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f16450a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private j f16451b = new j();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16452c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f16453d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q.c f16454e = l9.d.g(q.f16376b);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16455f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private okhttp3.b f16456g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f16457h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16458i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private m f16459j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p f16460k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Proxy f16461l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ProxySelector f16462m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private okhttp3.b f16463n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private SocketFactory f16464o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SSLSocketFactory f16465p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private X509TrustManager f16466q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f16467r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f16468s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private HostnameVerifier f16469t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private CertificatePinner f16470u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private v9.c f16471v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f16472w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f16473x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f16474y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f16475z;

        public a() {
            okhttp3.b bVar = okhttp3.b.f16000b;
            this.f16456g = bVar;
            this.f16457h = true;
            this.f16458i = true;
            this.f16459j = m.f16362b;
            this.f16460k = p.f16373b;
            this.f16463n = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.k.e(socketFactory, "getDefault()");
            this.f16464o = socketFactory;
            b bVar2 = w.H;
            this.f16467r = bVar2.a();
            this.f16468s = bVar2.b();
            this.f16469t = v9.d.f17761a;
            this.f16470u = CertificatePinner.f15960d;
            this.f16473x = 10000;
            this.f16474y = 10000;
            this.f16475z = 10000;
            this.B = 1024L;
        }

        public final boolean A() {
            return this.f16455f;
        }

        public final okhttp3.internal.connection.g B() {
            return this.C;
        }

        public final SocketFactory C() {
            return this.f16464o;
        }

        public final SSLSocketFactory D() {
            return this.f16465p;
        }

        public final int E() {
            return this.f16475z;
        }

        public final X509TrustManager F() {
            return this.f16466q;
        }

        public final a G(long j10, TimeUnit unit) {
            kotlin.jvm.internal.k.f(unit, "unit");
            this.f16474y = l9.d.k("timeout", j10, unit);
            return this;
        }

        public final w a() {
            return new w(this);
        }

        public final a b(long j10, TimeUnit unit) {
            kotlin.jvm.internal.k.f(unit, "unit");
            this.f16473x = l9.d.k("timeout", j10, unit);
            return this;
        }

        public final okhttp3.b c() {
            return this.f16456g;
        }

        public final c d() {
            return null;
        }

        public final int e() {
            return this.f16472w;
        }

        public final v9.c f() {
            return this.f16471v;
        }

        public final CertificatePinner g() {
            return this.f16470u;
        }

        public final int h() {
            return this.f16473x;
        }

        public final j i() {
            return this.f16451b;
        }

        public final List j() {
            return this.f16467r;
        }

        public final m k() {
            return this.f16459j;
        }

        public final o l() {
            return this.f16450a;
        }

        public final p m() {
            return this.f16460k;
        }

        public final q.c n() {
            return this.f16454e;
        }

        public final boolean o() {
            return this.f16457h;
        }

        public final boolean p() {
            return this.f16458i;
        }

        public final HostnameVerifier q() {
            return this.f16469t;
        }

        public final List r() {
            return this.f16452c;
        }

        public final long s() {
            return this.B;
        }

        public final List t() {
            return this.f16453d;
        }

        public final int u() {
            return this.A;
        }

        public final List v() {
            return this.f16468s;
        }

        public final Proxy w() {
            return this.f16461l;
        }

        public final okhttp3.b x() {
            return this.f16463n;
        }

        public final ProxySelector y() {
            return this.f16462m;
        }

        public final int z() {
            return this.f16474y;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        ProxySelector proxySelectorY;
        kotlin.jvm.internal.k.f(builder, "builder");
        this.f16428a = builder.l();
        this.f16429c = builder.i();
        this.f16430e = l9.d.S(builder.r());
        this.f16431h = l9.d.S(builder.t());
        this.f16432i = builder.n();
        this.f16433j = builder.A();
        this.f16434k = builder.c();
        this.f16435l = builder.o();
        this.f16436m = builder.p();
        this.f16437n = builder.k();
        builder.d();
        this.f16438o = builder.m();
        this.f16439p = builder.w();
        if (builder.w() != null) {
            proxySelectorY = u9.a.f17679a;
        } else {
            proxySelectorY = builder.y();
            proxySelectorY = proxySelectorY == null ? ProxySelector.getDefault() : proxySelectorY;
            if (proxySelectorY == null) {
                proxySelectorY = u9.a.f17679a;
            }
        }
        this.f16440q = proxySelectorY;
        this.f16441r = builder.x();
        this.f16442s = builder.C();
        List listJ = builder.j();
        this.f16445v = listJ;
        this.f16446w = builder.v();
        this.f16447x = builder.q();
        this.A = builder.e();
        this.B = builder.h();
        this.C = builder.z();
        this.D = builder.E();
        this.E = builder.u();
        this.F = builder.s();
        okhttp3.internal.connection.g gVarB = builder.B();
        this.G = gVarB == null ? new okhttp3.internal.connection.g() : gVarB;
        if (listJ == null || !listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                if (((k) it.next()).f()) {
                    if (builder.D() != null) {
                        this.f16443t = builder.D();
                        v9.c cVarF = builder.f();
                        kotlin.jvm.internal.k.c(cVarF);
                        this.f16449z = cVarF;
                        X509TrustManager x509TrustManagerF = builder.F();
                        kotlin.jvm.internal.k.c(x509TrustManagerF);
                        this.f16444u = x509TrustManagerF;
                        CertificatePinner certificatePinnerG = builder.g();
                        kotlin.jvm.internal.k.c(cVarF);
                        this.f16448y = certificatePinnerG.e(cVarF);
                    } else {
                        s9.j.a aVar = s9.j.f17352a;
                        X509TrustManager x509TrustManagerO = aVar.g().o();
                        this.f16444u = x509TrustManagerO;
                        s9.j jVarG = aVar.g();
                        kotlin.jvm.internal.k.c(x509TrustManagerO);
                        this.f16443t = jVarG.n(x509TrustManagerO);
                        v9.c.a aVar2 = v9.c.f17760a;
                        kotlin.jvm.internal.k.c(x509TrustManagerO);
                        v9.c cVarA = aVar2.a(x509TrustManagerO);
                        this.f16449z = cVarA;
                        CertificatePinner certificatePinnerG2 = builder.g();
                        kotlin.jvm.internal.k.c(cVarA);
                        this.f16448y = certificatePinnerG2.e(cVarA);
                    }
                }
            }
            this.f16443t = null;
            this.f16449z = null;
            this.f16444u = null;
            this.f16448y = CertificatePinner.f15960d;
        } else {
            this.f16443t = null;
            this.f16449z = null;
            this.f16444u = null;
            this.f16448y = CertificatePinner.f15960d;
        }
        G();
    }

    private final void G() {
        List list = this.f16430e;
        kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f16430e).toString());
        }
        List list2 = this.f16431h;
        kotlin.jvm.internal.k.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f16431h).toString());
        }
        List list3 = this.f16445v;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((k) it.next()).f()) {
                    if (this.f16443t == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f16449z == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f16444u == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f16443t != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f16449z != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f16444u != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.k.a(this.f16448y, CertificatePinner.f15960d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final okhttp3.b A() {
        return this.f16441r;
    }

    public final ProxySelector B() {
        return this.f16440q;
    }

    public final int C() {
        return this.C;
    }

    public final boolean D() {
        return this.f16433j;
    }

    public final SocketFactory E() {
        return this.f16442s;
    }

    public final SSLSocketFactory F() {
        SSLSocketFactory sSLSocketFactory = this.f16443t;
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
        return this.f16434k;
    }

    public final c g() {
        return null;
    }

    public final int h() {
        return this.A;
    }

    public final CertificatePinner i() {
        return this.f16448y;
    }

    public final int j() {
        return this.B;
    }

    public final j k() {
        return this.f16429c;
    }

    public final List l() {
        return this.f16445v;
    }

    public final m m() {
        return this.f16437n;
    }

    public final o n() {
        return this.f16428a;
    }

    public final p o() {
        return this.f16438o;
    }

    public final q.c p() {
        return this.f16432i;
    }

    public final boolean q() {
        return this.f16435l;
    }

    public final boolean r() {
        return this.f16436m;
    }

    public final okhttp3.internal.connection.g s() {
        return this.G;
    }

    public final HostnameVerifier t() {
        return this.f16447x;
    }

    public final List u() {
        return this.f16430e;
    }

    public final List v() {
        return this.f16431h;
    }

    public e w(x request) {
        kotlin.jvm.internal.k.f(request, "request");
        return new okhttp3.internal.connection.e(this, request, false);
    }

    public final int x() {
        return this.E;
    }

    public final List y() {
        return this.f16446w;
    }

    public final Proxy z() {
        return this.f16439p;
    }

    public w() {
        this(new a());
    }
}
