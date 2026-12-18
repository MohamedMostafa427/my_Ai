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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Closeable {
    public static final C0213b G = new C0213b(null);
    private static final r9.g H;
    private long A;
    private long B;
    private final Socket C;
    private final okhttp3.internal.http2.d D;
    private final d E;
    private final Set F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16250a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f16251c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f16252e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f16253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o9.e f16257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final o9.d f16258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o9.d f16259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o9.d f16260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r9.f f16261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f16262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f16263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f16264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f16265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f16266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final r9.g f16268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r9.g f16269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f16270y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f16271z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o9.e f16273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f16274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f16275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public w9.e f16276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public w9.d f16277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f16278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r9.f f16279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16280i;

        public a(boolean z10, o9.e taskRunner) {
            kotlin.jvm.internal.j.f(taskRunner, "taskRunner");
            this.f16272a = z10;
            this.f16273b = taskRunner;
            this.f16278g = c.f16282b;
            this.f16279h = r9.f.f17222b;
        }

        public final b a() {
            return new b(this);
        }

        public final boolean b() {
            return this.f16272a;
        }

        public final String c() {
            String str = this.f16275d;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.j.u("connectionName");
            return null;
        }

        public final c d() {
            return this.f16278g;
        }

        public final int e() {
            return this.f16280i;
        }

        public final r9.f f() {
            return this.f16279h;
        }

        public final w9.d g() {
            w9.d dVar = this.f16277f;
            if (dVar != null) {
                return dVar;
            }
            kotlin.jvm.internal.j.u("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.f16274c;
            if (socket != null) {
                return socket;
            }
            kotlin.jvm.internal.j.u("socket");
            return null;
        }

        public final w9.e i() {
            w9.e eVar = this.f16276e;
            if (eVar != null) {
                return eVar;
            }
            kotlin.jvm.internal.j.u("source");
            return null;
        }

        public final o9.e j() {
            return this.f16273b;
        }

        public final a k(c listener) {
            kotlin.jvm.internal.j.f(listener, "listener");
            this.f16278g = listener;
            return this;
        }

        public final a l(int i10) {
            this.f16280i = i10;
            return this;
        }

        public final void m(String str) {
            kotlin.jvm.internal.j.f(str, "<set-?>");
            this.f16275d = str;
        }

        public final void n(w9.d dVar) {
            kotlin.jvm.internal.j.f(dVar, "<set-?>");
            this.f16277f = dVar;
        }

        public final void o(Socket socket) {
            kotlin.jvm.internal.j.f(socket, "<set-?>");
            this.f16274c = socket;
        }

        public final void p(w9.e eVar) {
            kotlin.jvm.internal.j.f(eVar, "<set-?>");
            this.f16276e = eVar;
        }

        public final a q(Socket socket, String peerName, w9.e source, w9.d sink) {
            String str;
            kotlin.jvm.internal.j.f(socket, "socket");
            kotlin.jvm.internal.j.f(peerName, "peerName");
            kotlin.jvm.internal.j.f(source, "source");
            kotlin.jvm.internal.j.f(sink, "sink");
            o(socket);
            if (this.f16272a) {
                str = l9.d.f15547i + ' ' + peerName;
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0213b {
        public /* synthetic */ C0213b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final r9.g a() {
            return b.H;
        }

        private C0213b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0214b f16281a = new C0214b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16282b = new a();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a extends c {
            a() {
            }

            @Override // okhttp3.internal.http2.b.c
            public void b(r9.d stream) {
                kotlin.jvm.internal.j.f(stream, "stream");
                stream.d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$c$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0214b {
            public /* synthetic */ C0214b(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0214b() {
            }
        }

        public void a(b connection, r9.g settings) {
            kotlin.jvm.internal.j.f(connection, "connection");
            kotlin.jvm.internal.j.f(settings, "settings");
        }

        public abstract void b(r9.d dVar);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16296f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ w9.c f16297g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16298h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f16299i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, b bVar, int i10, w9.c cVar, int i11, boolean z11) {
            super(str, z10);
            this.f16295e = bVar;
            this.f16296f = i10;
            this.f16297g = cVar;
            this.f16298h = i11;
            this.f16299i = z11;
        }

        @Override // o9.a
        public long f() {
            try {
                boolean zA = this.f16295e.f16261p.a(this.f16296f, this.f16297g, this.f16298h, this.f16299i);
                if (zA) {
                    this.f16295e.H0().y(this.f16296f, ErrorCode.CANCEL);
                }
                if (!zA && !this.f16299i) {
                    return -1L;
                }
                synchronized (this.f16295e) {
                    this.f16295e.F.remove(Integer.valueOf(this.f16296f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class f extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f16302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f16303h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z10, b bVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f16300e = bVar;
            this.f16301f = i10;
            this.f16302g = list;
            this.f16303h = z11;
        }

        @Override // o9.a
        public long f() {
            boolean zC = this.f16300e.f16261p.c(this.f16301f, this.f16302g, this.f16303h);
            if (zC) {
                try {
                    this.f16300e.H0().y(this.f16301f, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zC && !this.f16303h) {
                return -1L;
            }
            synchronized (this.f16300e) {
                this.f16300e.F.remove(Integer.valueOf(this.f16301f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class g extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16304e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16305f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f16306g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, b bVar, int i10, List list) {
            super(str, z10);
            this.f16304e = bVar;
            this.f16305f = i10;
            this.f16306g = list;
        }

        @Override // o9.a
        public long f() {
            if (!this.f16304e.f16261p.b(this.f16305f, this.f16306g)) {
                return -1L;
            }
            try {
                this.f16304e.H0().y(this.f16305f, ErrorCode.CANCEL);
                synchronized (this.f16304e) {
                    this.f16304e.F.remove(Integer.valueOf(this.f16305f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class h extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16308f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ErrorCode f16309g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, b bVar, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f16307e = bVar;
            this.f16308f = i10;
            this.f16309g = errorCode;
        }

        @Override // o9.a
        public long f() {
            this.f16307e.f16261p.d(this.f16308f, this.f16309g);
            synchronized (this.f16307e) {
                this.f16307e.F.remove(Integer.valueOf(this.f16308f));
                m mVar = m.f18844a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class i extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16310e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, b bVar) {
            super(str, z10);
            this.f16310e = bVar;
        }

        @Override // o9.a
        public long f() {
            this.f16310e.a1(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class j extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16311e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f16312f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, b bVar, long j10) {
            super(str, false, 2, null);
            this.f16311e = bVar;
            this.f16312f = j10;
        }

        @Override // o9.a
        public long f() {
            boolean z10;
            synchronized (this.f16311e) {
                if (this.f16311e.f16263r < this.f16311e.f16262q) {
                    z10 = true;
                } else {
                    this.f16311e.f16262q++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f16311e.d0(null);
                return -1L;
            }
            this.f16311e.a1(false, 1, 0);
            return this.f16312f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class k extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16313e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16314f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ErrorCode f16315g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, b bVar, int i10, ErrorCode errorCode) {
            super(str, z10);
            this.f16313e = bVar;
            this.f16314f = i10;
            this.f16315g = errorCode;
        }

        @Override // o9.a
        public long f() {
            try {
                this.f16313e.b1(this.f16314f, this.f16315g);
                return -1L;
            } catch (IOException e10) {
                this.f16313e.d0(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class l extends o9.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f16316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f16317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f16318g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, b bVar, int i10, long j10) {
            super(str, z10);
            this.f16316e = bVar;
            this.f16317f = i10;
            this.f16318g = j10;
        }

        @Override // o9.a
        public long f() {
            try {
                this.f16316e.H0().E(this.f16317f, this.f16318g);
                return -1L;
            } catch (IOException e10) {
                this.f16316e.d0(e10);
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
        kotlin.jvm.internal.j.f(builder, "builder");
        boolean zB = builder.b();
        this.f16250a = zB;
        this.f16251c = builder.d();
        this.f16252e = new LinkedHashMap();
        String strC = builder.c();
        this.f16253h = strC;
        this.f16255j = builder.b() ? 3 : 2;
        o9.e eVarJ = builder.j();
        this.f16257l = eVarJ;
        o9.d dVarI = eVarJ.i();
        this.f16258m = dVarI;
        this.f16259n = eVarJ.i();
        this.f16260o = eVarJ.i();
        this.f16261p = builder.f();
        r9.g gVar = new r9.g();
        if (builder.b()) {
            gVar.h(7, 16777216);
        }
        this.f16268w = gVar;
        r9.g gVar2 = H;
        this.f16269x = gVar2;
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
                            if (this.f16255j > 1073741823) {
                                try {
                                    U0(ErrorCode.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f16256k) {
                                    throw new ConnectionShutdownException();
                                }
                                int i11 = this.f16255j;
                                this.f16255j = i11 + 2;
                                r9.d dVar = new r9.d(i11, this, z11, false, null);
                                boolean z12 = !z10 || this.A >= this.B || dVar.r() >= dVar.q();
                                if (dVar.u()) {
                                    this.f16252e.put(Integer.valueOf(i11), dVar);
                                }
                                m mVar = m.f18844a;
                                if (i10 == 0) {
                                    this.D.n(z11, i11, list);
                                } else {
                                    if (this.f16250a) {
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
            eVar = o9.e.f15964i;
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
        if (this.f16256k) {
            return false;
        }
        return this.f16265t >= this.f16264s || j10 < this.f16267v;
    }

    public final r9.d K0(List requestHeaders, boolean z10) {
        kotlin.jvm.internal.j.f(requestHeaders, "requestHeaders");
        return J0(0, requestHeaders, z10);
    }

    public final void L0(int i10, w9.e source, int i11, boolean z10) {
        kotlin.jvm.internal.j.f(source, "source");
        w9.c cVar = new w9.c();
        long j10 = i11;
        source.B0(j10);
        source.h0(cVar, j10);
        this.f16259n.i(new e(this.f16253h + '[' + i10 + "] onData", true, this, i10, cVar, i11, z10), 0L);
    }

    public final void M0(int i10, List requestHeaders, boolean z10) {
        kotlin.jvm.internal.j.f(requestHeaders, "requestHeaders");
        this.f16259n.i(new f(this.f16253h + '[' + i10 + "] onHeaders", true, this, i10, requestHeaders, z10), 0L);
    }

    public final void N0(int i10, List requestHeaders) throws Throwable {
        Throwable th;
        kotlin.jvm.internal.j.f(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.F.contains(Integer.valueOf(i10))) {
                    this.F.add(Integer.valueOf(i10));
                    this.f16259n.i(new g(this.f16253h + '[' + i10 + "] onRequest", true, this, i10, requestHeaders), 0L);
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
        kotlin.jvm.internal.j.f(errorCode, "errorCode");
        this.f16259n.i(new h(this.f16253h + '[' + i10 + "] onReset", true, this, i10, errorCode), 0L);
    }

    public final boolean P0(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final synchronized r9.d Q0(int i10) {
        r9.d dVar;
        dVar = (r9.d) this.f16252e.remove(Integer.valueOf(i10));
        kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return dVar;
    }

    public final void R0() {
        synchronized (this) {
            long j10 = this.f16265t;
            long j11 = this.f16264s;
            if (j10 < j11) {
                return;
            }
            this.f16264s = j11 + 1;
            this.f16267v = System.nanoTime() + ((long) 1000000000);
            m mVar = m.f18844a;
            this.f16258m.i(new i(this.f16253h + " ping", true, this), 0L);
        }
    }

    public final void S0(int i10) {
        this.f16254i = i10;
    }

    public final void T0(r9.g gVar) {
        kotlin.jvm.internal.j.f(gVar, "<set-?>");
        this.f16269x = gVar;
    }

    public final void U0(ErrorCode statusCode) {
        kotlin.jvm.internal.j.f(statusCode, "statusCode");
        synchronized (this.D) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.f16256k) {
                    return;
                }
                this.f16256k = true;
                int i10 = this.f16254i;
                ref$IntRef.element = i10;
                m mVar = m.f18844a;
                this.D.k(i10, statusCode, l9.d.f15539a);
            }
        }
    }

    public final void V0(boolean z10, o9.e taskRunner) {
        kotlin.jvm.internal.j.f(taskRunner, "taskRunner");
        if (z10) {
            this.D.b();
            this.D.z(this.f16268w);
            int iC = this.f16268w.c();
            if (iC != 65535) {
                this.D.E(0, iC - 65535);
            }
        }
        taskRunner.i().i(new o9.c(this.f16253h, true, this.E), 0L);
    }

    public final synchronized void X0(long j10) {
        long j11 = this.f16270y + j10;
        this.f16270y = j11;
        long j12 = j11 - this.f16271z;
        if (j12 >= this.f16268w.c() / 2) {
            d1(0, j12);
            this.f16271z += j12;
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
                                if (!this.f16252e.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                kotlin.jvm.internal.j.d(this, "null cannot be cast to non-null type java.lang.Object");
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
                m mVar = m.f18844a;
            }
            j10 -= j13;
            this.D.d(z10 && j10 == 0, i10, cVar, iMin);
        }
    }

    public final void Z0(int i10, boolean z10, List alternating) {
        kotlin.jvm.internal.j.f(alternating, "alternating");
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
        kotlin.jvm.internal.j.f(statusCode, "statusCode");
        this.D.y(i10, statusCode);
    }

    public final void c0(ErrorCode connectionCode, ErrorCode streamCode, IOException iOException) {
        int i10;
        Object[] array;
        kotlin.jvm.internal.j.f(connectionCode, "connectionCode");
        kotlin.jvm.internal.j.f(streamCode, "streamCode");
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            U0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f16252e.isEmpty()) {
                    array = null;
                } else {
                    array = this.f16252e.values().toArray(new r9.d[0]);
                    this.f16252e.clear();
                }
                m mVar = m.f18844a;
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
        this.f16258m.n();
        this.f16259n.n();
        this.f16260o.n();
    }

    public final void c1(int i10, ErrorCode errorCode) {
        kotlin.jvm.internal.j.f(errorCode, "errorCode");
        this.f16258m.i(new k(this.f16253h + '[' + i10 + "] writeSynReset", true, this, i10, errorCode), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c0(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void d1(int i10, long j10) {
        this.f16258m.i(new l(this.f16253h + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final boolean f0() {
        return this.f16250a;
    }

    public final void flush() {
        this.D.flush();
    }

    public final String i0() {
        return this.f16253h;
    }

    public final int j0() {
        return this.f16254i;
    }

    public final c q0() {
        return this.f16251c;
    }

    public final int s0() {
        return this.f16255j;
    }

    public final r9.g u0() {
        return this.f16268w;
    }

    public final r9.g w0() {
        return this.f16269x;
    }

    public final synchronized r9.d y0(int i10) {
        return (r9.d) this.f16252e.get(Integer.valueOf(i10));
    }

    public final Map z0() {
        return this.f16252e;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class d implements okhttp3.internal.http2.c.InterfaceC0217c, m8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okhttp3.internal.http2.c f16283a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f16284c;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16285e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Ref$ObjectRef f16286f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, b bVar, Ref$ObjectRef ref$ObjectRef) {
                super(str, z10);
                this.f16285e = bVar;
                this.f16286f = ref$ObjectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // o9.a
            public long f() {
                this.f16285e.q0().a(this.f16285e, (r9.g) this.f16286f.element);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$d$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0215b extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16287e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ r9.d f16288f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0215b(String str, boolean z10, b bVar, r9.d dVar) {
                super(str, z10);
                this.f16287e = bVar;
                this.f16288f = dVar;
            }

            @Override // o9.a
            public long f() {
                try {
                    this.f16287e.q0().b(this.f16288f);
                    return -1L;
                } catch (IOException e10) {
                    s9.j.f17368a.g().j("Http2Connection.Listener failure for " + this.f16287e.i0(), 4, e10);
                    try {
                        this.f16288f.d(ErrorCode.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class c extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f16289e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f16290f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f16291g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, b bVar, int i10, int i11) {
                super(str, z10);
                this.f16289e = bVar;
                this.f16290f = i10;
                this.f16291g = i11;
            }

            @Override // o9.a
            public long f() {
                this.f16289e.a1(true, this.f16290f, this.f16291g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.b$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0216d extends o9.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f16292e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f16293f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ r9.g f16294g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0216d(String str, boolean z10, d dVar, boolean z11, r9.g gVar) {
                super(str, z10);
                this.f16292e = dVar;
                this.f16293f = z11;
                this.f16294g = gVar;
            }

            @Override // o9.a
            public long f() {
                this.f16292e.n(this.f16293f, this.f16294g);
                return -1L;
            }
        }

        public d(b bVar, okhttp3.internal.http2.c reader) {
            kotlin.jvm.internal.j.f(reader, "reader");
            this.f16284c = bVar;
            this.f16283a = reader;
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void a(boolean z10, r9.g settings) {
            kotlin.jvm.internal.j.f(settings, "settings");
            this.f16284c.f16258m.i(new C0216d(this.f16284c.i0() + " applyAndAckSettings", true, this, z10, settings), 0L);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void c(boolean z10, int i10, int i11, List headerBlock) {
            kotlin.jvm.internal.j.f(headerBlock, "headerBlock");
            if (this.f16284c.P0(i10)) {
                this.f16284c.M0(i10, headerBlock, z10);
                return;
            }
            b bVar = this.f16284c;
            synchronized (bVar) {
                r9.d dVarY0 = bVar.y0(i10);
                if (dVarY0 != null) {
                    m mVar = m.f18844a;
                    dVarY0.x(l9.d.P(headerBlock), z10);
                    return;
                }
                if (bVar.f16256k) {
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
                bVar.f16257l.i().i(new C0215b(bVar.i0() + '[' + i10 + "] onStream", true, bVar, dVar), 0L);
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void d(int i10, long j10) {
            if (i10 == 0) {
                b bVar = this.f16284c;
                synchronized (bVar) {
                    bVar.B = bVar.G0() + j10;
                    kotlin.jvm.internal.j.d(bVar, "null cannot be cast to non-null type java.lang.Object");
                    bVar.notifyAll();
                    m mVar = m.f18844a;
                }
                return;
            }
            r9.d dVarY0 = this.f16284c.y0(i10);
            if (dVarY0 != null) {
                synchronized (dVarY0) {
                    dVarY0.a(j10);
                    m mVar2 = m.f18844a;
                }
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void g(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f16284c.f16258m.i(new c(this.f16284c.i0() + " ping", true, this.f16284c, i10, i11), 0L);
                return;
            }
            b bVar = this.f16284c;
            synchronized (bVar) {
                try {
                    if (i10 == 1) {
                        bVar.f16263r++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            bVar.f16266u++;
                            kotlin.jvm.internal.j.d(bVar, "null cannot be cast to non-null type java.lang.Object");
                            bVar.notifyAll();
                        }
                        m mVar = m.f18844a;
                    } else {
                        bVar.f16265t++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void i(int i10, ErrorCode errorCode) {
            kotlin.jvm.internal.j.f(errorCode, "errorCode");
            if (this.f16284c.P0(i10)) {
                this.f16284c.O0(i10, errorCode);
                return;
            }
            r9.d dVarQ0 = this.f16284c.Q0(i10);
            if (dVarQ0 != null) {
                dVarQ0.y(errorCode);
            }
        }

        @Override // m8.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            o();
            return m.f18844a;
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void k(boolean z10, int i10, w9.e source, int i11) {
            kotlin.jvm.internal.j.f(source, "source");
            if (this.f16284c.P0(i10)) {
                this.f16284c.L0(i10, source, i11, z10);
                return;
            }
            r9.d dVarY0 = this.f16284c.y0(i10);
            if (dVarY0 == null) {
                this.f16284c.c1(i10, ErrorCode.PROTOCOL_ERROR);
                long j10 = i11;
                this.f16284c.X0(j10);
                source.skip(j10);
                return;
            }
            dVarY0.w(source, i11);
            if (z10) {
                dVarY0.x(l9.d.f15540b, true);
            }
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void l(int i10, int i11, List requestHeaders) throws Throwable {
            kotlin.jvm.internal.j.f(requestHeaders, "requestHeaders");
            this.f16284c.N0(i11, requestHeaders);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void m(int i10, ErrorCode errorCode, ByteString debugData) {
            int i11;
            Object[] array;
            kotlin.jvm.internal.j.f(errorCode, "errorCode");
            kotlin.jvm.internal.j.f(debugData, "debugData");
            debugData.t();
            b bVar = this.f16284c;
            synchronized (bVar) {
                array = bVar.z0().values().toArray(new r9.d[0]);
                bVar.f16256k = true;
                m mVar = m.f18844a;
            }
            for (r9.d dVar : (r9.d[]) array) {
                if (dVar.j() > i10 && dVar.t()) {
                    dVar.y(ErrorCode.REFUSED_STREAM);
                    this.f16284c.Q0(dVar.j());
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
            kotlin.jvm.internal.j.f(settings, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            okhttp3.internal.http2.d dVarH0 = this.f16284c.H0();
            b bVar = this.f16284c;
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
                        bVar.f16260o.i(new a(bVar.i0() + " onSettings", true, bVar, ref$ObjectRef), 0L);
                        m mVar = m.f18844a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    bVar.H0().a((r9.g) ref$ObjectRef.element);
                } catch (IOException e10) {
                    bVar.d0(e10);
                }
                m mVar2 = m.f18844a;
            }
            if (dVarArr != null) {
                for (r9.d dVar : dVarArr) {
                    synchronized (dVar) {
                        dVar.a(jC);
                        m mVar3 = m.f18844a;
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
                    this.f16283a.d(this);
                    while (this.f16283a.b(false, this)) {
                    }
                    ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                    try {
                        this.f16284c.c0(errorCode3, ErrorCode.CANCEL, null);
                        errorCode = errorCode3;
                    } catch (IOException e11) {
                        e10 = e11;
                        ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                        b bVar = this.f16284c;
                        bVar.c0(errorCode4, errorCode4, e10);
                        errorCode = bVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f16284c.c0(errorCode, errorCode2, e10);
                    l9.d.m(this.f16283a);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.f16284c.c0(errorCode, errorCode2, e10);
                l9.d.m(this.f16283a);
                throw th;
            }
            errorCode2 = this.f16283a;
            l9.d.m(errorCode2);
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void b() {
        }

        @Override // okhttp3.internal.http2.c.InterfaceC0217c
        public void h(int i10, int i11, int i12, boolean z10) {
        }
    }
}
