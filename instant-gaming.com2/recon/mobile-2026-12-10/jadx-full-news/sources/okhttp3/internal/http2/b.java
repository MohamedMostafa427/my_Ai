package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.ByteString;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Closeable {
    public static final C0212b G = new C0212b(null);
    private static final r9.g H;
    private long A;
    private long B;
    private final Socket C;
    private final okhttp3.internal.http2.d D;
    private final d E;
    private final Set F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16234a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f16235c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16236e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f16237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o9.e f16241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final o9.d f16242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o9.d f16243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o9.d f16244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r9.f f16245p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f16246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f16247r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16248s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f16249t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f16250u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16251v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final r9.g f16252w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r9.g f16253x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f16254y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f16255z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o9.e f16257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f16258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f16259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public w9.e f16260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public w9.d f16261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f16262g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r9.f f16263h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16264i;

        public a(boolean z10, o9.e taskRunner) {
            kotlin.jvm.internal.k.f(taskRunner, "taskRunner");
            this.f16256a = z10;
            this.f16257b = taskRunner;
            this.f16262g = c.f16266b;
            this.f16263h = r9.f.f17206b;
        }

        public final b a() {
            return new b(this);
        }

        public final boolean b() {
            return this.f16256a;
        }

        public final String c() {
            String str = this.f16259d;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.k.u("connectionName");
            return null;
        }

        public final c d() {
            return this.f16262g;
        }

        public final int e() {
            return this.f16264i;
        }

        public final r9.f f() {
            return this.f16263h;
        }

        public final w9.d g() {
            w9.d dVar = this.f16261f;
            if (dVar != null) {
                return dVar;
            }
            kotlin.jvm.internal.k.u("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.f16258c;
            if (socket != null) {
                return socket;
            }
            kotlin.jvm.internal.k.u("socket");
            return null;
        }

        public final w9.e i() {
            w9.e eVar = this.f16260e;
            if (eVar != null) {
                return eVar;
            }
            kotlin.jvm.internal.k.u("source");
            return null;
        }

        public final o9.e j() {
            return this.f16257b;
        }

        public final a k(c listener) {
            kotlin.jvm.internal.k.f(listener, "listener");
            this.f16262g = listener;
            return this;
        }

        public final a l(int i10) {
            this.f16264i = i10;
            return this;
        }

        public final void m(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f16259d = str;
        }

        public final void n(w9.d dVar) {
            kotlin.jvm.internal.k.f(dVar, "<set-?>");
            this.f16261f = dVar;
        }

        public final void o(Socket socket) {
            kotlin.jvm.internal.k.f(socket, "<set-?>");
            this.f16258c = socket;
        }

        public final void p(w9.e eVar) {
            kotlin.jvm.internal.k.f(eVar, "<set-?>");
            this.f16260e = eVar;
        }

        public final a q(Socket socket, String peerName, w9.e source, w9.d sink) {
            String str;
            kotlin.jvm.internal.k.f(socket, "socket");
            kotlin.jvm.internal.k.f(peerName, "peerName");
            kotlin.jvm.internal.k.f(source, "source");
            kotlin.jvm.internal.k.f(sink, "sink");
            o(socket);
            if (this.f16256a) {
                str = l9.d.f15531i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m(str);
            p(source);
            n(sink);
            return this;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0212b {
        public /* synthetic */ C0212b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final r9.g a() {
            return b.H;
        }

        private C0212b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0213b f16265a = new C0213b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16266b = new a();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a extends c {
            a() {
            }

            @Override // okhttp3.internal.http2.b.c
            public void b(r9.d stream) {
                kotlin.jvm.internal.k.f(stream, "stream");
                stream.d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0213b {
            public /* synthetic */ C0213b(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0213b() {
            }
        }

        public void a(b connection, r9.g settings) {
            kotlin.jvm.internal.k.f(connection, "connection");
            kotlin.jvm.internal.k.f(settings, "settings");
        }

        public abstract void b(r9.d dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class e extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ w9.c f16281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16282h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f16283i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, b bVar, int i10, w9.c cVar, int i11, boolean z11) {
            super(str, z10);
            this.f16279e = bVar;
            this.f16280f = i10;
            this.f16281g = cVar;
            this.f16282h = i11;
            this.f16283i = z11;
        }

        @Override // o9.a
        public long f() {
            try {
                boolean zA = this.f16279e.f16245p.a(this.f16280f, this.f16281g, this.f16282h, this.f16283i);
                if (zA) {
                    this.f16279e.H0().y(this.f16280f, ErrorCode.CANCEL);
                }
                if (!zA && !this.f16283i) {
                    return -1L;
                }
                synchronized (this.f16279e) {
                    this.f16279e.F.remove(Integer.valueOf(this.f16280f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class f extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16285f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f16286g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f16287h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z10, b bVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f16284e = bVar;
            this.f16285f = i10;
            this.f16286g = list;
            this.f16287h = z11;
        }

        @Override // o9.a
        public long f() {
            boolean zC = this.f16284e.f16245p.c(this.f16285f, this.f16286g, this.f16287h);
            if (zC) {
                try {
                    this.f16284e.H0().y(this.f16285f, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zC && !this.f16287h) {
                return -1L;
            }
            synchronized (this.f16284e) {
                this.f16284e.F.remove(Integer.valueOf(this.f16285f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class g extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f16290g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, b bVar, int i10, List list) {
            super(str, z10);
            this.f16288e = bVar;
            this.f16289f = i10;
            this.f16290g = list;
        }

        @Override // o9.a
        public long f() {
            if (!this.f16288e.f16245p.b(this.f16289f, this.f16290g)) {
                return -1L;
            }
            try {
                this.f16288e.H0().y(this.f16289f, ErrorCode.CANCEL);
                synchronized (this.f16288e) {
                    this.f16288e.F.remove(Integer.valueOf(this.f16289f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class h extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16292f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ErrorCode f16293g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, b bVar, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f16291e = bVar;
            this.f16292f = i10;
            this.f16293g = errorCode;
        }

        @Override // o9.a
        public long f() {
            this.f16291e.f16245p.d(this.f16292f, this.f16293g);
            synchronized (this.f16291e) {
                this.f16291e.F.remove(Integer.valueOf(this.f16292f));
                m mVar = m.f18828a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class i extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16294e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, b bVar) {
            super(str, z10);
            this.f16294e = bVar;
        }

        @Override // o9.a
        public long f() {
            this.f16294e.a1(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class j extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f16296f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, b bVar, long j10) {
            super(str, false, 2, null);
            this.f16295e = bVar;
            this.f16296f = j10;
        }

        @Override // o9.a
        public long f() {
            boolean z10;
            synchronized (this.f16295e) {
                if (this.f16295e.f16247r < this.f16295e.f16246q) {
                    z10 = true;
                } else {
                    this.f16295e.f16246q++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f16295e.d0(null);
                return -1L;
            }
            this.f16295e.a1(false, 1, 0);
            return this.f16296f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class k extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ErrorCode f16299g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, b bVar, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f16297e = bVar;
            this.f16298f = i10;
            this.f16299g = errorCode;
        }

        @Override // o9.a
        public long f() {
            try {
                this.f16297e.b1(this.f16298f, this.f16299g);
                return -1L;
            } catch (IOException e10) {
                this.f16297e.d0(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class l extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f16302g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, b bVar, int i10, long j10) {
            super(str, z10);
            this.f16300e = bVar;
            this.f16301f = i10;
            this.f16302g = j10;
        }

        @Override // o9.a
        public long f() {
            try {
                this.f16300e.H0().E(this.f16301f, this.f16302g);
                return -1L;
            } catch (IOException e10) {
                this.f16300e.d0(e10);
                return -1L;
            }
        }
    }

    static {
        r9.g gVar = new r9.g();
        gVar.h(7, 65535);
        gVar.h(5, 16384);
        H = gVar;
    }

    public b(a builder) {
        kotlin.jvm.internal.k.f(builder, "builder");
        boolean zB = builder.b();
        this.f16234a = zB;
        this.f16235c = builder.d();
        this.f16236e = new LinkedHashMap();
        String strC = builder.c();
        this.f16237h = strC;
        this.f16239j = builder.b() ? 3 : 2;
        o9.e eVarJ = builder.j();
        this.f16241l = eVarJ;
        o9.d dVarI = eVarJ.i();
        this.f16242m = dVarI;
        this.f16243n = eVarJ.i();
        this.f16244o = eVarJ.i();
        this.f16245p = builder.f();
        r9.g gVar = new r9.g();
        if (builder.b()) {
            gVar.h(7, 16777216);
        }
        this.f16252w = gVar;
        r9.g gVar2 = H;
        this.f16253x = gVar2;
        this.B = gVar2.c();
        this.C = builder.h();
        this.D = new okhttp3.internal.http2.d(builder.g(), zB);
        this.E = new d(this, new okhttp3.internal.http2.c(builder.i(), zB));
        this.F = new LinkedHashSet();
        if (builder.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.e());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    private final r9.d J0(int i10, List list, boolean z10) throws Throwable {
        Throwable th;
        boolean z11 = !z10;
        synchronized (this.D) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f16239j > 1073741823) {
                                try {
                                    U0(ErrorCode.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f16240k) {
                                    throw new ConnectionShutdownException();
                                }
                                int i11 = this.f16239j;
                                this.f16239j = i11 + 2;
                                r9.d dVar = new r9.d(i11, this, z11, false, null);
                                boolean z12 = !z10 || this.A >= this.B || dVar.r() >= dVar.q();
                                if (dVar.u()) {
                                    this.f16236e.put(Integer.valueOf(i11), dVar);
                                }
                                m mVar = m.f18828a;
                                if (i10 == 0) {
                                    this.D.n(z11, i11, list);
                                } else {
                                    if (this.f16234a) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.D.x(i10, i11, list);
                                }
                                if (z12) {
                                    this.D.flush();
                                }
                                return dVar;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public static /* synthetic */ void W0(b bVar, boolean z10, o9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar = o9.e.f15948i;
        }
        bVar.V0(z10, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        c0(errorCode, errorCode, iOException);
    }

    public final long G0() {
        return this.B;
    }

    public final okhttp3.internal.http2.d H0() {
        return this.D;
    }

    public final synchronized boolean I0(long j10) {
        if (this.f16240k) {
            return false;
        }
        return this.f16249t >= this.f16248s || j10 < this.f16251v;
    }

    public final r9.d K0(List requestHeaders, boolean z10) {
        kotlin.jvm.internal.k.f(requestHeaders, "requestHeaders");
        return J0(0, requestHeaders, z10);
    }

    public final void L0(int i10, w9.e source, int i11, boolean z10) {
        kotlin.jvm.internal.k.f(source, "source");
        w9.c cVar = new w9.c();
        long j10 = i11;
        source.B0(j10);
        source.h0(cVar, j10);
        this.f16243n.i(new e(this.f16237h + '[' + i10 + "] onData", true, this, i10, cVar, i11, z10), 0L);
    }

    public final void M0(int i10, List requestHeaders, boolean z10) {
        kotlin.jvm.internal.k.f(requestHeaders, "requestHeaders");
        this.f16243n.i(new f(this.f16237h + '[' + i10 + "] onHeaders", true, this, i10, requestHeaders, z10), 0L);
    }

    public final void N0(int i10, List requestHeaders) throws Throwable {
        Throwable th;
        kotlin.jvm.internal.k.f(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.F.contains(Integer.valueOf(i10))) {
                    this.F.add(Integer.valueOf(i10));
                    this.f16243n.i(new g(this.f16237h + '[' + i10 + "] onRequest", true, this, i10, requestHeaders), 0L);
                    return;
                }
                try {
                    c1(i10, ErrorCode.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    public final void O0(int i10, ErrorCode errorCode) {
        kotlin.jvm.internal.k.f(errorCode, "errorCode");
        this.f16243n.i(new h(this.f16237h + '[' + i10 + "] onReset", true, this, i10, errorCode), 0L);
    }

    public final boolean P0(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final synchronized r9.d Q0(int i10) {
        r9.d dVar;
        dVar = (r9.d) this.f16236e.remove(Integer.valueOf(i10));
        kotlin.jvm.internal.k.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return dVar;
    }

    public final void R0() {
        synchronized (this) {
            long j10 = this.f16249t;
            long j11 = this.f16248s;
            if (j10 < j11) {
                return;
            }
            this.f16248s = j11 + 1;
            this.f16251v = System.nanoTime() + ((long) 1000000000);
            m mVar = m.f18828a;
            this.f16242m.i(new i(this.f16237h + " ping", true, this), 0L);
        }
    }

    public final void S0(int i10) {
        this.f16238i = i10;
    }

    public final void T0(r9.g gVar) {
        kotlin.jvm.internal.k.f(gVar, "<set-?>");
        this.f16253x = gVar;
    }

    public final void U0(ErrorCode statusCode) {
        kotlin.jvm.internal.k.f(statusCode, "statusCode");
        synchronized (this.D) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.f16240k) {
                    return;
                }
                this.f16240k = true;
                int i10 = this.f16238i;
                ref$IntRef.element = i10;
                m mVar = m.f18828a;
                this.D.k(i10, statusCode, l9.d.f15523a);
            }
        }
    }

    public final void V0(boolean z10, o9.e taskRunner) {
        kotlin.jvm.internal.k.f(taskRunner, "taskRunner");
        if (z10) {
            this.D.b();
            this.D.z(this.f16252w);
            int iC = this.f16252w.c();
            if (iC != 65535) {
                this.D.E(0, iC - 65535);
            }
        }
        taskRunner.i().i(new o9.c(this.f16237h, true, this.E), 0L);
    }

    public final synchronized void X0(long j10) {
        long j11 = this.f16254y + j10;
        this.f16254y = j11;
        long j12 = j11 - this.f16255z;
        if (j12 >= this.f16252w.c() / 2) {
            d1(0, j12);
            this.f16255z += j12;
        }
    }

    public final void Y0(int i10, boolean z10, w9.c cVar, long j10) {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.D.d(z10, i10, cVar, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.A;
                            j12 = this.B;
                            if (j11 >= j12) {
                                if (!this.f16236e.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                kotlin.jvm.internal.k.d(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.D.o());
                j13 = iMin;
                this.A += j13;
                m mVar = m.f18828a;
            }
            j10 -= j13;
            this.D.d(z10 && j10 == 0, i10, cVar, iMin);
        }
    }

    public final void Z0(int i10, boolean z10, List alternating) {
        kotlin.jvm.internal.k.f(alternating, "alternating");
        this.D.n(z10, i10, alternating);
    }

    public final void a1(boolean z10, int i10, int i11) {
        try {
            this.D.p(z10, i10, i11);
        } catch (IOException e10) {
            d0(e10);
        }
    }

    public final void b1(int i10, ErrorCode statusCode) {
        kotlin.jvm.internal.k.f(statusCode, "statusCode");
        this.D.y(i10, statusCode);
    }

    public final void c0(ErrorCode connectionCode, ErrorCode streamCode, IOException iOException) {
        int i10;
        Object[] array;
        kotlin.jvm.internal.k.f(connectionCode, "connectionCode");
        kotlin.jvm.internal.k.f(streamCode, "streamCode");
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            U0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f16236e.isEmpty()) {
                    array = null;
                } else {
                    array = this.f16236e.values().toArray(new r9.d[0]);
                    this.f16236e.clear();
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
        r9.d[] dVarArr = (r9.d[]) array;
        if (dVarArr != null) {
            for (r9.d dVar : dVarArr) {
                try {
                    dVar.d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.D.close();
        } catch (IOException unused3) {
        }
        try {
            this.C.close();
        } catch (IOException unused4) {
        }
        this.f16242m.n();
        this.f16243n.n();
        this.f16244o.n();
    }

    public final void c1(int i10, ErrorCode errorCode) {
        kotlin.jvm.internal.k.f(errorCode, "errorCode");
        this.f16242m.i(new k(this.f16237h + '[' + i10 + "] writeSynReset", true, this, i10, errorCode), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c0(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void d1(int i10, long j10) {
        this.f16242m.i(new l(this.f16237h + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final boolean f0() {
        return this.f16234a;
    }

    public final void flush() {
        this.D.flush();
    }

    public final String i0() {
        return this.f16237h;
    }

    public final int j0() {
        return this.f16238i;
    }

    public final c q0() {
        return this.f16235c;
    }

    public final int s0() {
        return this.f16239j;
    }

    public final r9.g u0() {
        return this.f16252w;
    }

    public final r9.g w0() {
        return this.f16253x;
    }

    public final synchronized r9.d y0(int i10) {
        return (r9.d) this.f16236e.get(Integer.valueOf(i10));
    }

    public final Map z0() {
        return this.f16236e;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class d implements okhttp3.internal.http2.c.InterfaceC0216c, m8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okhttp3.internal.http2.c f16267a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f16268c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16269e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Ref$ObjectRef f16270f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, b bVar, Ref$ObjectRef ref$ObjectRef) {
                super(str, z10);
                this.f16269e = bVar;
                this.f16270f = ref$ObjectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // o9.a
            public long f() {
                this.f16269e.q0().a(this.f16269e, (r9.g) this.f16270f.element);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$d$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0214b extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16271e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ r9.d f16272f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0214b(String str, boolean z10, b bVar, r9.d dVar) {
                super(str, z10);
                this.f16271e = bVar;
                this.f16272f = dVar;
            }

            @Override // o9.a
            public long f() {
                try {
                    this.f16271e.q0().b(this.f16272f);
                    return -1L;
                } catch (IOException e10) {
                    s9.j.f17352a.g().j("Http2Connection.Listener failure for " + this.f16271e.i0(), 4, e10);
                    try {
                        this.f16272f.d(ErrorCode.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class c extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16273e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f16274f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f16275g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, b bVar, int i10, int i11) {
                super(str, z10);
                this.f16273e = bVar;
                this.f16274f = i10;
                this.f16275g = i11;
            }

            @Override // o9.a
            public long f() {
                this.f16273e.a1(true, this.f16274f, this.f16275g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0215d extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f16276e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f16277f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ r9.g f16278g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0215d(String str, boolean z10, d dVar, boolean z11, r9.g gVar) {
                super(str, z10);
                this.f16276e = dVar;
                this.f16277f = z11;
                this.f16278g = gVar;
            }

            @Override // o9.a
            public long f() {
                this.f16276e.n(this.f16277f, this.f16278g);
                return -1L;
            }
        }

        public d(b bVar, okhttp3.internal.http2.c reader) {
            kotlin.jvm.internal.k.f(reader, "reader");
            this.f16268c = bVar;
            this.f16267a = reader;
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void a(boolean z10, r9.g settings) {
            kotlin.jvm.internal.k.f(settings, "settings");
            this.f16268c.f16242m.i(new C0215d(this.f16268c.i0() + " applyAndAckSettings", true, this, z10, settings), 0L);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void c(boolean z10, int i10, int i11, List headerBlock) {
            kotlin.jvm.internal.k.f(headerBlock, "headerBlock");
            if (this.f16268c.P0(i10)) {
                this.f16268c.M0(i10, headerBlock, z10);
                return;
            }
            b bVar = this.f16268c;
            synchronized (bVar) {
                r9.d dVarY0 = bVar.y0(i10);
                if (dVarY0 != null) {
                    m mVar = m.f18828a;
                    dVarY0.x(l9.d.P(headerBlock), z10);
                    return;
                }
                if (bVar.f16240k) {
                    return;
                }
                if (i10 <= bVar.j0()) {
                    return;
                }
                if (i10 % 2 == bVar.s0() % 2) {
                    return;
                }
                r9.d dVar = new r9.d(i10, bVar, false, z10, l9.d.P(headerBlock));
                bVar.S0(i10);
                bVar.z0().put(Integer.valueOf(i10), dVar);
                bVar.f16241l.i().i(new C0214b(bVar.i0() + '[' + i10 + "] onStream", true, bVar, dVar), 0L);
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void d(int i10, long j10) {
            if (i10 == 0) {
                b bVar = this.f16268c;
                synchronized (bVar) {
                    bVar.B = bVar.G0() + j10;
                    kotlin.jvm.internal.k.d(bVar, "null cannot be cast to non-null type java.lang.Object");
                    bVar.notifyAll();
                    m mVar = m.f18828a;
                }
                return;
            }
            r9.d dVarY0 = this.f16268c.y0(i10);
            if (dVarY0 != null) {
                synchronized (dVarY0) {
                    dVarY0.a(j10);
                    m mVar2 = m.f18828a;
                }
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void g(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f16268c.f16242m.i(new c(this.f16268c.i0() + " ping", true, this.f16268c, i10, i11), 0L);
                return;
            }
            b bVar = this.f16268c;
            synchronized (bVar) {
                try {
                    if (i10 == 1) {
                        bVar.f16247r++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            bVar.f16250u++;
                            kotlin.jvm.internal.k.d(bVar, "null cannot be cast to non-null type java.lang.Object");
                            bVar.notifyAll();
                        }
                        m mVar = m.f18828a;
                    } else {
                        bVar.f16249t++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void i(int i10, ErrorCode errorCode) {
            kotlin.jvm.internal.k.f(errorCode, "errorCode");
            if (this.f16268c.P0(i10)) {
                this.f16268c.O0(i10, errorCode);
                return;
            }
            r9.d dVarQ0 = this.f16268c.Q0(i10);
            if (dVarQ0 != null) {
                dVarQ0.y(errorCode);
            }
        }

        @Override // m8.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            o();
            return m.f18828a;
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void k(boolean z10, int i10, w9.e source, int i11) {
            kotlin.jvm.internal.k.f(source, "source");
            if (this.f16268c.P0(i10)) {
                this.f16268c.L0(i10, source, i11, z10);
                return;
            }
            r9.d dVarY0 = this.f16268c.y0(i10);
            if (dVarY0 == null) {
                this.f16268c.c1(i10, ErrorCode.PROTOCOL_ERROR);
                long j10 = i11;
                this.f16268c.X0(j10);
                source.skip(j10);
                return;
            }
            dVarY0.w(source, i11);
            if (z10) {
                dVarY0.x(l9.d.f15524b, true);
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void l(int i10, int i11, List requestHeaders) throws Throwable {
            kotlin.jvm.internal.k.f(requestHeaders, "requestHeaders");
            this.f16268c.N0(i11, requestHeaders);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void m(int i10, ErrorCode errorCode, ByteString debugData) {
            int i11;
            Object[] array;
            kotlin.jvm.internal.k.f(errorCode, "errorCode");
            kotlin.jvm.internal.k.f(debugData, "debugData");
            debugData.t();
            b bVar = this.f16268c;
            synchronized (bVar) {
                array = bVar.z0().values().toArray(new r9.d[0]);
                bVar.f16240k = true;
                m mVar = m.f18828a;
            }
            for (r9.d dVar : (r9.d[]) array) {
                if (dVar.j() > i10 && dVar.t()) {
                    dVar.y(ErrorCode.REFUSED_STREAM);
                    this.f16268c.Q0(dVar.j());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, r9.g] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void n(boolean z10, r9.g settings) {
            ?? r13;
            long jC;
            int i10;
            r9.d[] dVarArr;
            kotlin.jvm.internal.k.f(settings, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            okhttp3.internal.http2.d dVarH0 = this.f16268c.H0();
            b bVar = this.f16268c;
            synchronized (dVarH0) {
                synchronized (bVar) {
                    try {
                        r9.g gVarW0 = bVar.w0();
                        if (z10) {
                            r13 = settings;
                        } else {
                            r9.g gVar = new r9.g();
                            gVar.g(gVarW0);
                            gVar.g(settings);
                            r13 = gVar;
                        }
                        ref$ObjectRef.element = r13;
                        jC = ((long) r13.c()) - ((long) gVarW0.c());
                        dVarArr = (jC == 0 || bVar.z0().isEmpty()) ? null : (r9.d[]) bVar.z0().values().toArray(new r9.d[0]);
                        bVar.T0((r9.g) ref$ObjectRef.element);
                        bVar.f16244o.i(new a(bVar.i0() + " onSettings", true, bVar, ref$ObjectRef), 0L);
                        m mVar = m.f18828a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    bVar.H0().a((r9.g) ref$ObjectRef.element);
                } catch (IOException e10) {
                    bVar.d0(e10);
                }
                m mVar2 = m.f18828a;
            }
            if (dVarArr != null) {
                for (r9.d dVar : dVarArr) {
                    synchronized (dVar) {
                        dVar.a(jC);
                        m mVar3 = m.f18828a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.c] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void o() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.f16267a.d(this);
                    while (this.f16267a.b(false, this)) {
                    }
                    ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                    try {
                        this.f16268c.c0(errorCode3, ErrorCode.CANCEL, null);
                        errorCode = errorCode3;
                    } catch (IOException e11) {
                        e10 = e11;
                        ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                        b bVar = this.f16268c;
                        bVar.c0(errorCode4, errorCode4, e10);
                        errorCode = bVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f16268c.c0(errorCode, errorCode2, e10);
                    l9.d.m(this.f16267a);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.f16268c.c0(errorCode, errorCode2, e10);
                l9.d.m(this.f16267a);
                throw th;
            }
            errorCode2 = this.f16267a;
            l9.d.m(errorCode2);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void b() {
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0216c
        public void h(int i10, int i11, int i12, boolean z10) {
        }
    }
}
