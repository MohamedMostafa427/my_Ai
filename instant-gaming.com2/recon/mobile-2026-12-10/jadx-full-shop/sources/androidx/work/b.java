package androidx.work;

import com.google.android.gms.common.api.Api;
import java.util.concurrent.Executor;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0075b f5458v = new C0075b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f5459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.d f5460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.a f5462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0 f5463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f5464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f5465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p0.a f5466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p0.a f5467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p0.a f5468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p0.a f5469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f5470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f5471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f5472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f5473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f5474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f5477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f5478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final f0 f5479u;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f5480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private kotlin.coroutines.d f5481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n0 f5482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l f5483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f5484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.work.a f5485f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d0 f5486g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p0.a f5487h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private p0.a f5488i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p0.a f5489j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p0.a f5490k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f5491l;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5494o;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private f0 f5499t;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f5492m = 600000;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f5493n = 4;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5495p = Api.BaseClientBuilder.API_PRIORITY_OTHER;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f5496q = 20;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f5497r = 8;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f5498s = true;

        public final b a() {
            return new b(this);
        }

        public final androidx.work.a b() {
            return this.f5485f;
        }

        public final int c() {
            return this.f5497r;
        }

        public final String d() {
            return this.f5491l;
        }

        public final Executor e() {
            return this.f5480a;
        }

        public final p0.a f() {
            return this.f5487h;
        }

        public final l g() {
            return this.f5483d;
        }

        public final int h() {
            return this.f5493n;
        }

        public final boolean i() {
            return this.f5498s;
        }

        public final int j() {
            return this.f5495p;
        }

        public final int k() {
            return this.f5496q;
        }

        public final int l() {
            return this.f5494o;
        }

        public final long m() {
            return this.f5492m;
        }

        public final d0 n() {
            return this.f5486g;
        }

        public final p0.a o() {
            return this.f5488i;
        }

        public final Executor p() {
            return this.f5484e;
        }

        public final f0 q() {
            return this.f5499t;
        }

        public final kotlin.coroutines.d r() {
            return this.f5481b;
        }

        public final p0.a s() {
            return this.f5490k;
        }

        public final n0 t() {
            return this.f5482c;
        }

        public final p0.a u() {
            return this.f5489j;
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0075b {
        public /* synthetic */ C0075b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0075b() {
        }
    }

    public b(a builder) {
        kotlin.jvm.internal.j.f(builder, "builder");
        kotlin.coroutines.d dVarR = builder.r();
        Executor executorE = builder.e();
        if (executorE == null) {
            executorE = dVarR != null ? c.d(dVarR) : null;
            if (executorE == null) {
                executorE = c.e(false);
            }
        }
        this.f5459a = executorE;
        if (dVarR == null) {
            dVarR = builder.e() != null ? n1.b(executorE) : y0.a();
        }
        this.f5460b = dVarR;
        this.f5477s = builder.p() == null;
        Executor executorP = builder.p();
        this.f5461c = executorP == null ? c.e(true) : executorP;
        androidx.work.a aVarB = builder.b();
        this.f5462d = aVarB == null ? new e0() : aVarB;
        n0 n0VarT = builder.t();
        this.f5463e = n0VarT == null ? h.f5531a : n0VarT;
        l lVarG = builder.g();
        this.f5464f = lVarG == null ? u.f6008a : lVarG;
        d0 d0VarN = builder.n();
        this.f5465g = d0VarN == null ? new androidx.work.impl.d() : d0VarN;
        this.f5472n = builder.h();
        this.f5473o = builder.l();
        this.f5474p = builder.j();
        this.f5476r = builder.k();
        this.f5466h = builder.f();
        this.f5467i = builder.o();
        this.f5468j = builder.u();
        this.f5469k = builder.s();
        this.f5470l = builder.d();
        this.f5471m = builder.m();
        this.f5475q = builder.c();
        this.f5478t = builder.i();
        f0 f0VarQ = builder.q();
        this.f5479u = f0VarQ == null ? c.f() : f0VarQ;
    }

    public final androidx.work.a a() {
        return this.f5462d;
    }

    public final int b() {
        return this.f5475q;
    }

    public final String c() {
        return this.f5470l;
    }

    public final Executor d() {
        return this.f5459a;
    }

    public final p0.a e() {
        return this.f5466h;
    }

    public final l f() {
        return this.f5464f;
    }

    public final int g() {
        return this.f5474p;
    }

    public final int h() {
        return this.f5476r;
    }

    public final int i() {
        return this.f5473o;
    }

    public final int j() {
        return this.f5472n;
    }

    public final long k() {
        return this.f5471m;
    }

    public final d0 l() {
        return this.f5465g;
    }

    public final p0.a m() {
        return this.f5467i;
    }

    public final Executor n() {
        return this.f5461c;
    }

    public final f0 o() {
        return this.f5479u;
    }

    public final kotlin.coroutines.d p() {
        return this.f5460b;
    }

    public final p0.a q() {
        return this.f5469k;
    }

    public final n0 r() {
        return this.f5463e;
    }

    public final p0.a s() {
        return this.f5468j;
    }

    public final boolean t() {
        return this.f5478t;
    }
}
