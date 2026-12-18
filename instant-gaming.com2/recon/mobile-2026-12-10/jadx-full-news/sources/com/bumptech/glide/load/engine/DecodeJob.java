package com.bumptech.glide.load.engine;

import android.os.Process;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class DecodeJob implements com.bumptech.glide.load.engine.e.a, Runnable, Comparable, q3.a.f {
    public static final u2.c M = u2.c.e("glide_thread_priority_override");
    private com.bumptech.glide.e A;
    private Supplier B;
    private Thread C;
    private u2.b D;
    private u2.b E;
    private Object F;
    private DataSource G;
    private com.bumptech.glide.load.data.d H;
    private volatile com.bumptech.glide.load.engine.e I;
    private volatile boolean J;
    private volatile boolean K;
    private boolean L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f6752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p0.d f6753i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.bumptech.glide.d f6756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private u2.b f6757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Priority f6758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k f6759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private w2.a f6762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u2.d f6763s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f6764t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6765u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Stage f6766v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RunReason f6767w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f6768x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6769y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f6770z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f f6749a = new com.bumptech.glide.load.engine.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6750c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q3.c f6751e = q3.c.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f6754j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f6755k = new f();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f6784c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f6784c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6784c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f6783b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6783b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6783b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6783b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6783b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f6782a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6782a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6782a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface b {
        void a(GlideException glideException);

        void c(w2.c cVar, DataSource dataSource, boolean z10);

        void d(DecodeJob decodeJob);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class c implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSource f6785a;

        c(DataSource dataSource) {
            this.f6785a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        public w2.c a(w2.c cVar) {
            return DecodeJob.this.y(this.f6785a, cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u2.b f6787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u2.f f6788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f6789c;

        d() {
        }

        void a() {
            this.f6787a = null;
            this.f6788b = null;
            this.f6789c = null;
        }

        void b(e eVar, u2.d dVar) {
            q3.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f6787a, new com.bumptech.glide.load.engine.d(this.f6788b, this.f6789c, dVar));
            } finally {
                this.f6789c.h();
                q3.b.e();
            }
        }

        boolean c() {
            return this.f6789c != null;
        }

        void d(u2.b bVar, u2.f fVar, p pVar) {
            this.f6787a = bVar;
            this.f6788b = fVar;
            this.f6789c = pVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface e {
        y2.a a();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6792c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f6792c || z10 || this.f6791b) && this.f6790a;
        }

        synchronized boolean b() {
            this.f6791b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f6792c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f6790a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f6791b = false;
            this.f6790a = false;
            this.f6792c = false;
        }
    }

    DecodeJob(e eVar, p0.d dVar) {
        this.f6752h = eVar;
        this.f6753i = dVar;
    }

    private void A() {
        this.f6755k.e();
        this.f6754j.a();
        this.f6749a.a();
        this.J = false;
        this.f6756l = null;
        this.f6757m = null;
        this.f6763s = null;
        this.f6758n = null;
        this.f6759o = null;
        this.f6764t = null;
        this.f6766v = null;
        this.I = null;
        this.C = null;
        this.D = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.f6768x = 0L;
        this.K = false;
        this.f6770z = null;
        this.f6750c.clear();
        this.f6753i.a(this);
    }

    private void B(RunReason runReason) {
        this.f6767w = runReason;
        this.f6764t.d(this);
    }

    private void C() {
        if (!this.A.a(com.bumptech.glide.c.d.class)) {
            throw new IllegalStateException("OverrideGlideThreadPriority experiment is not enabled.");
        }
        Supplier supplier = this.B;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException unused) {
            this.B = null;
        }
    }

    private void D() {
        this.C = Thread.currentThread();
        this.f6768x = p3.g.b();
        boolean zB = false;
        while (!this.K && this.I != null && !(zB = this.I.b())) {
            this.f6766v = m(this.f6766v);
            this.I = l();
            if (this.f6766v == Stage.SOURCE) {
                B(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f6766v == Stage.FINISHED || this.K) && !zB) {
            v();
        }
    }

    private w2.c E(Object obj, DataSource dataSource, o oVar) {
        u2.d dVarN = n(dataSource);
        com.bumptech.glide.load.data.e eVarL = this.f6756l.h().l(obj);
        try {
            return oVar.a(eVarL, dVarN, this.f6760p, this.f6761q, new c(dataSource));
        } finally {
            eVarL.b();
        }
    }

    private void F() {
        int i10 = a.f6782a[this.f6767w.ordinal()];
        if (i10 == 1) {
            this.f6766v = m(Stage.INITIALIZE);
            this.I = l();
            D();
        } else if (i10 == 2) {
            D();
        } else {
            if (i10 == 3) {
                k();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f6767w);
        }
    }

    private void G() {
        Throwable th;
        this.f6751e.c();
        if (!this.J) {
            this.J = true;
            return;
        }
        if (this.f6750c.isEmpty()) {
            th = null;
        } else {
            List list = this.f6750c;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private w2.c i(com.bumptech.glide.load.data.d dVar, Object obj, DataSource dataSource) {
        if (obj == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = p3.g.b();
            w2.c cVarJ = j(obj, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + cVarJ, jB);
            }
            return cVarJ;
        } finally {
            dVar.b();
        }
    }

    private w2.c j(Object obj, DataSource dataSource) {
        return E(obj, dataSource, this.f6749a.h(obj.getClass()));
    }

    private void k() {
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.f6768x, "data: " + this.F + ", cache key: " + this.D + ", fetcher: " + this.H);
        }
        w2.c cVarI = null;
        if (this.A.a(com.bumptech.glide.c.d.class) && (supplier = this.B) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.B.get()).intValue());
            } catch (IllegalArgumentException | SecurityException unused) {
                this.B = null;
            }
        }
        try {
            cVarI = i(this.H, this.F, this.G);
        } catch (GlideException e10) {
            e10.i(this.E, this.G);
            this.f6750c.add(e10);
        }
        if (cVarI != null) {
            u(cVarI, this.G, this.L);
        } else {
            D();
        }
    }

    private com.bumptech.glide.load.engine.e l() {
        int i10 = a.f6783b[this.f6766v.ordinal()];
        if (i10 == 1) {
            return new q(this.f6749a, this);
        }
        if (i10 == 2) {
            return new com.bumptech.glide.load.engine.b(this.f6749a, this);
        }
        if (i10 == 3) {
            return new t(this.f6749a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f6766v);
    }

    private Stage m(Stage stage) {
        int i10 = a.f6783b[stage.ordinal()];
        if (i10 == 1) {
            return this.f6762r.a() ? Stage.DATA_CACHE : m(Stage.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f6769y ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return Stage.FINISHED;
        }
        if (i10 == 5) {
            return this.f6762r.b() ? Stage.RESOURCE_CACHE : m(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    private u2.d n(DataSource dataSource) {
        u2.d dVar = this.f6763s;
        boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f6749a.x();
        u2.c cVar = com.bumptech.glide.load.resource.bitmap.k.f7027j;
        Boolean bool = (Boolean) dVar.c(cVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return dVar;
        }
        u2.d dVar2 = new u2.d();
        dVar2.d(this.f6763s);
        dVar2.e(cVar, Boolean.valueOf(z10));
        return dVar2;
    }

    private int o() {
        return this.f6758n.ordinal();
    }

    private void r(String str, long j10) {
        s(str, j10, null);
    }

    private void s(String str, long j10, String str2) {
        p3.g.a(j10);
        Objects.toString(this.f6759o);
        if (str2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(", ");
            sb.append(str2);
        }
        Thread.currentThread().getName();
    }

    private void t(w2.c cVar, DataSource dataSource, boolean z10) {
        if (this.A.a(com.bumptech.glide.c.d.class)) {
            C();
        }
        G();
        this.f6764t.c(cVar, dataSource, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(w2.c cVar, DataSource dataSource, boolean z10) {
        p pVar;
        q3.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (cVar instanceof w2.b) {
                ((w2.b) cVar).b();
            }
            if (this.f6754j.c()) {
                cVar = p.f(cVar);
                pVar = cVar;
            } else {
                pVar = 0;
            }
            t(cVar, dataSource, z10);
            this.f6766v = Stage.ENCODE;
            try {
                if (this.f6754j.c()) {
                    this.f6754j.b(this.f6752h, this.f6763s);
                }
                if (pVar != 0) {
                    pVar.h();
                }
                w();
                q3.b.e();
            } catch (Throwable th) {
                if (pVar != 0) {
                    pVar.h();
                }
                throw th;
            }
        } catch (Throwable th2) {
            q3.b.e();
            throw th2;
        }
    }

    private void v() {
        if (this.A.a(com.bumptech.glide.c.d.class)) {
            C();
        }
        G();
        this.f6764t.a(new GlideException("Failed to load resource", new ArrayList(this.f6750c)));
        x();
    }

    private void w() {
        if (this.f6755k.b()) {
            A();
        }
    }

    private void x() {
        if (this.f6755k.c()) {
            A();
        }
    }

    boolean H() {
        Stage stageM = m(Stage.INITIALIZE);
        return stageM == Stage.RESOURCE_CACHE || stageM == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void a(u2.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(bVar, dataSource, dVar.a());
        this.f6750c.add(glideException);
        if (Thread.currentThread() != this.C) {
            B(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            D();
        }
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6751e;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2) {
        this.D = bVar;
        this.F = obj;
        this.H = dVar;
        this.G = dataSource;
        this.E = bVar2;
        this.L = bVar != this.f6749a.c().get(0);
        if (Thread.currentThread() != this.C) {
            B(RunReason.DECODE_DATA);
            return;
        }
        q3.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            k();
        } finally {
            q3.b.e();
        }
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d() {
        B(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    public void g() {
        this.K = true;
        com.bumptech.glide.load.engine.e eVar = this.I;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(DecodeJob decodeJob) {
        int iO = o() - decodeJob.o();
        return iO == 0 ? this.f6765u - decodeJob.f6765u : iO;
    }

    DecodeJob q(com.bumptech.glide.d dVar, Object obj, k kVar, u2.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, w2.a aVar, Map map, boolean z10, boolean z11, boolean z12, u2.d dVar2, b bVar2, int i12) {
        this.f6749a.v(dVar, obj, bVar, i10, i11, aVar, cls, cls2, priority, dVar2, map, z10, z11, this.f6752h);
        this.f6756l = dVar;
        this.f6757m = bVar;
        this.f6758n = priority;
        this.f6759o = kVar;
        this.f6760p = i10;
        this.f6761q = i11;
        this.f6762r = aVar;
        this.f6769y = z12;
        this.f6763s = dVar2;
        this.f6764t = bVar2;
        this.f6765u = i12;
        this.f6767w = RunReason.INITIALIZE;
        this.f6770z = obj;
        this.A = dVar.f();
        this.B = (Supplier) dVar2.c(M);
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        q3.b.c("DecodeJob#run(reason=%s, model=%s)", this.f6767w, this.f6770z);
        com.bumptech.glide.load.data.d dVar = this.H;
        try {
            try {
                try {
                    if (this.K) {
                        v();
                        if (dVar != null) {
                            dVar.b();
                        }
                        q3.b.e();
                        return;
                    }
                    F();
                    if (dVar != null) {
                        dVar.b();
                    }
                    q3.b.e();
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Objects.toString(this.f6766v);
                    }
                    if (this.f6766v != Stage.ENCODE) {
                        this.f6750c.add(th);
                        v();
                    }
                    if (!this.K) {
                        throw th;
                    }
                    throw th;
                }
            } catch (CallbackException e10) {
                throw e10;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            q3.b.e();
            throw th2;
        }
    }

    w2.c y(DataSource dataSource, w2.c cVar) {
        w2.c cVarB;
        u2.g gVar;
        EncodeStrategy encodeStrategyB;
        u2.b cVar2;
        Class<?> cls = cVar.get().getClass();
        u2.f fVarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            u2.g gVarS = this.f6749a.s(cls);
            gVar = gVarS;
            cVarB = gVarS.b(this.f6756l, cVar, this.f6760p, this.f6761q);
        } else {
            cVarB = cVar;
            gVar = null;
        }
        if (!cVar.equals(cVarB)) {
            cVar.a();
        }
        if (this.f6749a.w(cVarB)) {
            fVarN = this.f6749a.n(cVarB);
            encodeStrategyB = fVarN.b(this.f6763s);
        } else {
            encodeStrategyB = EncodeStrategy.NONE;
        }
        u2.f fVar = fVarN;
        if (!this.f6762r.d(!this.f6749a.y(this.D), dataSource, encodeStrategyB)) {
            return cVarB;
        }
        if (fVar == null) {
            throw new Registry.NoResultEncoderAvailableException(cVarB.get().getClass());
        }
        int i10 = a.f6784c[encodeStrategyB.ordinal()];
        if (i10 == 1) {
            cVar2 = new com.bumptech.glide.load.engine.c(this.D, this.f6757m);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
            }
            cVar2 = new r(this.f6749a.b(), this.D, this.f6757m, this.f6760p, this.f6761q, gVar, cls, this.f6763s);
        }
        p pVarF = p.f(cVarB);
        this.f6754j.d(cVar2, fVar, pVarF);
        return pVarF;
    }

    void z(boolean z10) {
        if (this.f6755k.d(z10)) {
            A();
        }
    }
}
