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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    private final e f6765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p0.d f6766i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.bumptech.glide.d f6769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private u2.b f6770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Priority f6771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k f6772o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6773p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private w2.a f6775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u2.d f6776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b f6777t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6778u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Stage f6779v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RunReason f6780w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f6781x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f6782y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f6783z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f f6762a = new com.bumptech.glide.load.engine.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6763c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q3.c f6764e = q3.c.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f6767j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f6768k = new f();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f6797c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f6797c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6797c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f6796b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6796b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6796b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6796b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6796b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f6795a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6795a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6795a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface b {
        void a(GlideException glideException);

        void c(w2.c cVar, DataSource dataSource, boolean z10);

        void d(DecodeJob decodeJob);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataSource f6798a;

        c(DataSource dataSource) {
            this.f6798a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        public w2.c a(w2.c cVar) {
            return DecodeJob.this.y(this.f6798a, cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u2.b f6800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u2.f f6801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f6802c;

        d() {
        }

        void a() {
            this.f6800a = null;
            this.f6801b = null;
            this.f6802c = null;
        }

        void b(e eVar, u2.d dVar) {
            q3.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f6800a, new com.bumptech.glide.load.engine.d(this.f6801b, this.f6802c, dVar));
            } finally {
                this.f6802c.h();
                q3.b.e();
            }
        }

        boolean c() {
            return this.f6802c != null;
        }

        void d(u2.b bVar, u2.f fVar, p pVar) {
            this.f6800a = bVar;
            this.f6801b = fVar;
            this.f6802c = pVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface e {
        y2.a a();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6805c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f6805c || z10 || this.f6804b) && this.f6803a;
        }

        synchronized boolean b() {
            this.f6804b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f6805c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f6803a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f6804b = false;
            this.f6803a = false;
            this.f6805c = false;
        }
    }

    DecodeJob(e eVar, p0.d dVar) {
        this.f6765h = eVar;
        this.f6766i = dVar;
    }

    private void A() {
        this.f6768k.e();
        this.f6767j.a();
        this.f6762a.a();
        this.J = false;
        this.f6769l = null;
        this.f6770m = null;
        this.f6776s = null;
        this.f6771n = null;
        this.f6772o = null;
        this.f6777t = null;
        this.f6779v = null;
        this.I = null;
        this.C = null;
        this.D = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.f6781x = 0L;
        this.K = false;
        this.f6783z = null;
        this.f6763c.clear();
        this.f6766i.a(this);
    }

    private void B(RunReason runReason) {
        this.f6780w = runReason;
        this.f6777t.d(this);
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
        this.f6781x = p3.g.b();
        boolean zB = false;
        while (!this.K && this.I != null && !(zB = this.I.b())) {
            this.f6779v = m(this.f6779v);
            this.I = l();
            if (this.f6779v == Stage.SOURCE) {
                B(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f6779v == Stage.FINISHED || this.K) && !zB) {
            v();
        }
    }

    private w2.c E(Object obj, DataSource dataSource, o oVar) {
        u2.d dVarN = n(dataSource);
        com.bumptech.glide.load.data.e eVarL = this.f6769l.h().l(obj);
        try {
            return oVar.a(eVarL, dVarN, this.f6773p, this.f6774q, new c(dataSource));
        } finally {
            eVarL.b();
        }
    }

    private void F() {
        int i10 = a.f6795a[this.f6780w.ordinal()];
        if (i10 == 1) {
            this.f6779v = m(Stage.INITIALIZE);
            this.I = l();
            D();
        } else if (i10 == 2) {
            D();
        } else {
            if (i10 == 3) {
                k();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f6780w);
        }
    }

    private void G() {
        Throwable th;
        this.f6764e.c();
        if (!this.J) {
            this.J = true;
            return;
        }
        if (this.f6763c.isEmpty()) {
            th = null;
        } else {
            List list = this.f6763c;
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
        return E(obj, dataSource, this.f6762a.h(obj.getClass()));
    }

    private void k() {
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.f6781x, "data: " + this.F + ", cache key: " + this.D + ", fetcher: " + this.H);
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
            this.f6763c.add(e10);
        }
        if (cVarI != null) {
            u(cVarI, this.G, this.L);
        } else {
            D();
        }
    }

    private com.bumptech.glide.load.engine.e l() {
        int i10 = a.f6796b[this.f6779v.ordinal()];
        if (i10 == 1) {
            return new q(this.f6762a, this);
        }
        if (i10 == 2) {
            return new com.bumptech.glide.load.engine.b(this.f6762a, this);
        }
        if (i10 == 3) {
            return new t(this.f6762a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f6779v);
    }

    private Stage m(Stage stage) {
        int i10 = a.f6796b[stage.ordinal()];
        if (i10 == 1) {
            return this.f6775r.a() ? Stage.DATA_CACHE : m(Stage.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f6782y ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return Stage.FINISHED;
        }
        if (i10 == 5) {
            return this.f6775r.b() ? Stage.RESOURCE_CACHE : m(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    private u2.d n(DataSource dataSource) {
        u2.d dVar = this.f6776s;
        boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f6762a.x();
        u2.c cVar = com.bumptech.glide.load.resource.bitmap.k.f7040j;
        Boolean bool = (Boolean) dVar.c(cVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return dVar;
        }
        u2.d dVar2 = new u2.d();
        dVar2.d(this.f6776s);
        dVar2.e(cVar, Boolean.valueOf(z10));
        return dVar2;
    }

    private int o() {
        return this.f6771n.ordinal();
    }

    private void r(String str, long j10) {
        s(str, j10, null);
    }

    private void s(String str, long j10, String str2) {
        p3.g.a(j10);
        Objects.toString(this.f6772o);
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
        this.f6777t.c(cVar, dataSource, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(w2.c cVar, DataSource dataSource, boolean z10) {
        p pVar;
        q3.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (cVar instanceof w2.b) {
                ((w2.b) cVar).b();
            }
            if (this.f6767j.c()) {
                cVar = p.f(cVar);
                pVar = cVar;
            } else {
                pVar = 0;
            }
            t(cVar, dataSource, z10);
            this.f6779v = Stage.ENCODE;
            try {
                if (this.f6767j.c()) {
                    this.f6767j.b(this.f6765h, this.f6776s);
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
        this.f6777t.a(new GlideException("Failed to load resource", new ArrayList(this.f6763c)));
        x();
    }

    private void w() {
        if (this.f6768k.b()) {
            A();
        }
    }

    private void x() {
        if (this.f6768k.c()) {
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
        this.f6763c.add(glideException);
        if (Thread.currentThread() != this.C) {
            B(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            D();
        }
    }

    @Override // q3.a.f
    public q3.c b() {
        return this.f6764e;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c(u2.b bVar, Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, u2.b bVar2) {
        this.D = bVar;
        this.F = obj;
        this.H = dVar;
        this.G = dataSource;
        this.E = bVar2;
        this.L = bVar != this.f6762a.c().get(0);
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
        return iO == 0 ? this.f6778u - decodeJob.f6778u : iO;
    }

    DecodeJob q(com.bumptech.glide.d dVar, Object obj, k kVar, u2.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, w2.a aVar, Map map, boolean z10, boolean z11, boolean z12, u2.d dVar2, b bVar2, int i12) {
        this.f6762a.v(dVar, obj, bVar, i10, i11, aVar, cls, cls2, priority, dVar2, map, z10, z11, this.f6765h);
        this.f6769l = dVar;
        this.f6770m = bVar;
        this.f6771n = priority;
        this.f6772o = kVar;
        this.f6773p = i10;
        this.f6774q = i11;
        this.f6775r = aVar;
        this.f6782y = z12;
        this.f6776s = dVar2;
        this.f6777t = bVar2;
        this.f6778u = i12;
        this.f6780w = RunReason.INITIALIZE;
        this.f6783z = obj;
        this.A = dVar.f();
        this.B = (Supplier) dVar2.c(M);
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        q3.b.c("DecodeJob#run(reason=%s, model=%s)", this.f6780w, this.f6783z);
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
                        Objects.toString(this.f6779v);
                    }
                    if (this.f6779v != Stage.ENCODE) {
                        this.f6763c.add(th);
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
            u2.g gVarS = this.f6762a.s(cls);
            gVar = gVarS;
            cVarB = gVarS.b(this.f6769l, cVar, this.f6773p, this.f6774q);
        } else {
            cVarB = cVar;
            gVar = null;
        }
        if (!cVar.equals(cVarB)) {
            cVar.a();
        }
        if (this.f6762a.w(cVarB)) {
            fVarN = this.f6762a.n(cVarB);
            encodeStrategyB = fVarN.b(this.f6776s);
        } else {
            encodeStrategyB = EncodeStrategy.NONE;
        }
        u2.f fVar = fVarN;
        if (!this.f6775r.d(!this.f6762a.y(this.D), dataSource, encodeStrategyB)) {
            return cVarB;
        }
        if (fVar == null) {
            throw new Registry.NoResultEncoderAvailableException(cVarB.get().getClass());
        }
        int i10 = a.f6797c[encodeStrategyB.ordinal()];
        if (i10 == 1) {
            cVar2 = new com.bumptech.glide.load.engine.c(this.D, this.f6770m);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
            }
            cVar2 = new r(this.f6762a.b(), this.D, this.f6770m, this.f6773p, this.f6774q, gVar, cls, this.f6776s);
        }
        p pVarF = p.f(cVarB);
        this.f6767j.d(cVar2, fVar, pVarF);
        return pVarF;
    }

    void z(boolean z10) {
        if (this.f6768k.d(z10)) {
            A();
        }
    }
}
