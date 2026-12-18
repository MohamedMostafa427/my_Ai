package okhttp3;

import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f16492a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Protocol f16493c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f16494e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handshake f16496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r f16497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a0 f16498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z f16499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f16500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f16501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f16502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f16503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final okhttp3.internal.connection.c f16504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f16505r;

    public z(x request, Protocol protocol, String message, int i10, Handshake handshake, r headers, a0 a0Var, z zVar, z zVar2, z zVar3, long j10, long j11, okhttp3.internal.connection.c cVar) {
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(protocol, "protocol");
        kotlin.jvm.internal.k.f(message, "message");
        kotlin.jvm.internal.k.f(headers, "headers");
        this.f16492a = request;
        this.f16493c = protocol;
        this.f16494e = message;
        this.f16495h = i10;
        this.f16496i = handshake;
        this.f16497j = headers;
        this.f16498k = a0Var;
        this.f16499l = zVar;
        this.f16500m = zVar2;
        this.f16501n = zVar3;
        this.f16502o = j10;
        this.f16503p = j11;
        this.f16504q = cVar;
    }

    public static /* synthetic */ String p(z zVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return zVar.o(str, str2);
    }

    public final z E() {
        return this.f16499l;
    }

    public final a F() {
        return new a(this);
    }

    public final z J() {
        return this.f16501n;
    }

    public final Protocol U() {
        return this.f16493c;
    }

    public final long V() {
        return this.f16503p;
    }

    public final x Z() {
        return this.f16492a;
    }

    public final a0 a() {
        return this.f16498k;
    }

    public final d b() {
        d dVar = this.f16505r;
        if (dVar != null) {
            return dVar;
        }
        d dVarB = d.f16006n.b(this.f16497j);
        this.f16505r = dVarB;
        return dVarB;
    }

    public final long c0() {
        return this.f16502o;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a0 a0Var = this.f16498k;
        if (a0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        a0Var.close();
    }

    public final z d() {
        return this.f16500m;
    }

    public final List e() {
        String str;
        r rVar = this.f16497j;
        int i10 = this.f16495h;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return kotlin.collections.k.l();
            }
            str = "Proxy-Authenticate";
        }
        return p9.e.a(rVar, str);
    }

    public final int f() {
        return this.f16495h;
    }

    public final okhttp3.internal.connection.c k() {
        return this.f16504q;
    }

    public final Handshake n() {
        return this.f16496i;
    }

    public final String o(String name, String str) {
        kotlin.jvm.internal.k.f(name, "name");
        String strC = this.f16497j.c(name);
        return strC == null ? str : strC;
    }

    public String toString() {
        return "Response{protocol=" + this.f16493c + ", code=" + this.f16495h + ", message=" + this.f16494e + ", url=" + this.f16492a.i() + '}';
    }

    public final r x() {
        return this.f16497j;
    }

    public final boolean y() {
        int i10 = this.f16495h;
        return 200 <= i10 && i10 < 300;
    }

    public final String z() {
        return this.f16494e;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private x f16506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Protocol f16507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16509d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handshake f16510e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r.a f16511f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a0 f16512g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private z f16513h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private z f16514i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private z f16515j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f16516k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f16517l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private okhttp3.internal.connection.c f16518m;

        public a() {
            this.f16508c = -1;
            this.f16511f = new r.a();
        }

        private final void e(z zVar) {
            if (zVar != null && zVar.a() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(String str, z zVar) {
            if (zVar != null) {
                if (zVar.a() != null) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (zVar.E() != null) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (zVar.d() != null) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (zVar.J() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(value, "value");
            this.f16511f.a(name, value);
            return this;
        }

        public a b(a0 a0Var) {
            this.f16512g = a0Var;
            return this;
        }

        public z c() {
            int i10 = this.f16508c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f16508c).toString());
            }
            x xVar = this.f16506a;
            if (xVar == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f16507b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f16509d;
            if (str != null) {
                return new z(xVar, protocol, str, i10, this.f16510e, this.f16511f.e(), this.f16512g, this.f16513h, this.f16514i, this.f16515j, this.f16516k, this.f16517l, this.f16518m);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(z zVar) {
            f("cacheResponse", zVar);
            this.f16514i = zVar;
            return this;
        }

        public a g(int i10) {
            this.f16508c = i10;
            return this;
        }

        public final int h() {
            return this.f16508c;
        }

        public a i(Handshake handshake) {
            this.f16510e = handshake;
            return this;
        }

        public a j(String name, String value) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(value, "value");
            this.f16511f.h(name, value);
            return this;
        }

        public a k(r headers) {
            kotlin.jvm.internal.k.f(headers, "headers");
            this.f16511f = headers.g();
            return this;
        }

        public final void l(okhttp3.internal.connection.c deferredTrailers) {
            kotlin.jvm.internal.k.f(deferredTrailers, "deferredTrailers");
            this.f16518m = deferredTrailers;
        }

        public a m(String message) {
            kotlin.jvm.internal.k.f(message, "message");
            this.f16509d = message;
            return this;
        }

        public a n(z zVar) {
            f("networkResponse", zVar);
            this.f16513h = zVar;
            return this;
        }

        public a o(z zVar) {
            e(zVar);
            this.f16515j = zVar;
            return this;
        }

        public a p(Protocol protocol) {
            kotlin.jvm.internal.k.f(protocol, "protocol");
            this.f16507b = protocol;
            return this;
        }

        public a q(long j10) {
            this.f16517l = j10;
            return this;
        }

        public a r(x request) {
            kotlin.jvm.internal.k.f(request, "request");
            this.f16506a = request;
            return this;
        }

        public a s(long j10) {
            this.f16516k = j10;
            return this;
        }

        public a(z response) {
            kotlin.jvm.internal.k.f(response, "response");
            this.f16508c = -1;
            this.f16506a = response.Z();
            this.f16507b = response.U();
            this.f16508c = response.f();
            this.f16509d = response.z();
            this.f16510e = response.n();
            this.f16511f = response.x().g();
            this.f16512g = response.a();
            this.f16513h = response.E();
            this.f16514i = response.d();
            this.f16515j = response.J();
            this.f16516k = response.c0();
            this.f16517l = response.V();
            this.f16518m = response.k();
        }
    }
}
