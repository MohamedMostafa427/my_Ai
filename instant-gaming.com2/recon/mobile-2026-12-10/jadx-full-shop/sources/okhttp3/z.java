package okhttp3;

import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f16508a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Protocol f16509c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f16510e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handshake f16512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final r f16513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a0 f16514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z f16515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f16516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f16517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f16518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f16519p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final okhttp3.internal.connection.c f16520q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f16521r;

    public z(x request, Protocol protocol, String message, int i10, Handshake handshake, r headers, a0 a0Var, z zVar, z zVar2, z zVar3, long j10, long j11, okhttp3.internal.connection.c cVar) {
        kotlin.jvm.internal.j.f(request, "request");
        kotlin.jvm.internal.j.f(protocol, "protocol");
        kotlin.jvm.internal.j.f(message, "message");
        kotlin.jvm.internal.j.f(headers, "headers");
        this.f16508a = request;
        this.f16509c = protocol;
        this.f16510e = message;
        this.f16511h = i10;
        this.f16512i = handshake;
        this.f16513j = headers;
        this.f16514k = a0Var;
        this.f16515l = zVar;
        this.f16516m = zVar2;
        this.f16517n = zVar3;
        this.f16518o = j10;
        this.f16519p = j11;
        this.f16520q = cVar;
    }

    public static /* synthetic */ String p(z zVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return zVar.o(str, str2);
    }

    public final z E() {
        return this.f16515l;
    }

    public final a F() {
        return new a(this);
    }

    public final z J() {
        return this.f16517n;
    }

    public final Protocol U() {
        return this.f16509c;
    }

    public final long V() {
        return this.f16519p;
    }

    public final x Z() {
        return this.f16508a;
    }

    public final a0 a() {
        return this.f16514k;
    }

    public final d b() {
        d dVar = this.f16521r;
        if (dVar != null) {
            return dVar;
        }
        d dVarB = d.f16022n.b(this.f16513j);
        this.f16521r = dVarB;
        return dVarB;
    }

    public final long c0() {
        return this.f16518o;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a0 a0Var = this.f16514k;
        if (a0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        a0Var.close();
    }

    public final z d() {
        return this.f16516m;
    }

    public final List e() {
        String str;
        r rVar = this.f16513j;
        int i10 = this.f16511h;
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
        return this.f16511h;
    }

    public final okhttp3.internal.connection.c k() {
        return this.f16520q;
    }

    public final Handshake n() {
        return this.f16512i;
    }

    public final String o(String name, String str) {
        kotlin.jvm.internal.j.f(name, "name");
        String strC = this.f16513j.c(name);
        return strC == null ? str : strC;
    }

    public String toString() {
        return "Response{protocol=" + this.f16509c + ", code=" + this.f16511h + ", message=" + this.f16510e + ", url=" + this.f16508a.i() + '}';
    }

    public final r x() {
        return this.f16513j;
    }

    public final boolean y() {
        int i10 = this.f16511h;
        return 200 <= i10 && i10 < 300;
    }

    public final String z() {
        return this.f16510e;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private x f16522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Protocol f16523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handshake f16526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r.a f16527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a0 f16528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private z f16529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private z f16530i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private z f16531j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f16532k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f16533l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private okhttp3.internal.connection.c f16534m;

        public a() {
            this.f16524c = -1;
            this.f16527f = new r.a();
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
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            this.f16527f.a(name, value);
            return this;
        }

        public a b(a0 a0Var) {
            this.f16528g = a0Var;
            return this;
        }

        public z c() {
            int i10 = this.f16524c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f16524c).toString());
            }
            x xVar = this.f16522a;
            if (xVar == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f16523b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f16525d;
            if (str != null) {
                return new z(xVar, protocol, str, i10, this.f16526e, this.f16527f.e(), this.f16528g, this.f16529h, this.f16530i, this.f16531j, this.f16532k, this.f16533l, this.f16534m);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(z zVar) {
            f("cacheResponse", zVar);
            this.f16530i = zVar;
            return this;
        }

        public a g(int i10) {
            this.f16524c = i10;
            return this;
        }

        public final int h() {
            return this.f16524c;
        }

        public a i(Handshake handshake) {
            this.f16526e = handshake;
            return this;
        }

        public a j(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            this.f16527f.h(name, value);
            return this;
        }

        public a k(r headers) {
            kotlin.jvm.internal.j.f(headers, "headers");
            this.f16527f = headers.g();
            return this;
        }

        public final void l(okhttp3.internal.connection.c deferredTrailers) {
            kotlin.jvm.internal.j.f(deferredTrailers, "deferredTrailers");
            this.f16534m = deferredTrailers;
        }

        public a m(String message) {
            kotlin.jvm.internal.j.f(message, "message");
            this.f16525d = message;
            return this;
        }

        public a n(z zVar) {
            f("networkResponse", zVar);
            this.f16529h = zVar;
            return this;
        }

        public a o(z zVar) {
            e(zVar);
            this.f16531j = zVar;
            return this;
        }

        public a p(Protocol protocol) {
            kotlin.jvm.internal.j.f(protocol, "protocol");
            this.f16523b = protocol;
            return this;
        }

        public a q(long j10) {
            this.f16533l = j10;
            return this;
        }

        public a r(x request) {
            kotlin.jvm.internal.j.f(request, "request");
            this.f16522a = request;
            return this;
        }

        public a s(long j10) {
            this.f16532k = j10;
            return this;
        }

        public a(z response) {
            kotlin.jvm.internal.j.f(response, "response");
            this.f16524c = -1;
            this.f16522a = response.Z();
            this.f16523b = response.U();
            this.f16524c = response.f();
            this.f16525d = response.z();
            this.f16526e = response.n();
            this.f16527f = response.x().g();
            this.f16528g = response.a();
            this.f16529h = response.E();
            this.f16530i = response.d();
            this.f16531j = response.J();
            this.f16532k = response.c0();
            this.f16533l = response.V();
            this.f16534m = response.k();
        }
    }
}
