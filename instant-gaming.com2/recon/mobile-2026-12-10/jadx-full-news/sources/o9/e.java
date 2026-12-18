package o9;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f15947h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f15948i = new e(new c(l9.d.M(l9.d.f15531i + " TaskRunner", true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f15949j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f15950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f15955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f15956g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(e eVar);

        void b(e eVar, long j10);

        void execute(Runnable runnable);

        long nanoTime();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        public final Logger a() {
            return e.f15949j;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f15957a;

        public c(ThreadFactory threadFactory) {
            k.f(threadFactory, "threadFactory");
            this.f15957a = new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // o9.e.a
        public void a(e taskRunner) {
            k.f(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // o9.e.a
        public void b(e taskRunner, long j10) throws InterruptedException {
            k.f(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // o9.e.a
        public void execute(Runnable runnable) {
            k.f(runnable, "runnable");
            this.f15957a.execute(runnable);
        }

        @Override // o9.e.a
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o9.a aVarD;
            long jNanoTime;
            while (true) {
                e eVar = e.this;
                synchronized (eVar) {
                    aVarD = eVar.d();
                }
                if (aVarD == null) {
                    return;
                }
                o9.d dVarD = aVarD.d();
                k.c(dVarD);
                e eVar2 = e.this;
                boolean zIsLoggable = e.f15947h.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = dVarD.h().g().nanoTime();
                    o9.b.c(aVarD, dVarD, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    eVar2.j(aVarD);
                    try {
                        m mVar = m.f18828a;
                        if (zIsLoggable) {
                            o9.b.c(aVarD, dVarD, "finished run in " + o9.b.b(dVarD.h().g().nanoTime() - jNanoTime));
                        }
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            o9.b.c(aVarD, dVarD, "failed a run in " + o9.b.b(dVarD.h().g().nanoTime() - jNanoTime));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    eVar2.g().execute(this);
                    throw th2;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        k.e(logger, "getLogger(TaskRunner::class.java.name)");
        f15949j = logger;
    }

    public e(a backend) {
        k.f(backend, "backend");
        this.f15950a = backend;
        this.f15951b = 10000;
        this.f15954e = new ArrayList();
        this.f15955f = new ArrayList();
        this.f15956g = new d();
    }

    private final void c(o9.a aVar, long j10) {
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        o9.d dVarD = aVar.d();
        k.c(dVarD);
        if (dVarD.c() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.f15954e.remove(dVarD);
        if (j10 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j10, true);
        }
        if (dVarD.e().isEmpty()) {
            return;
        }
        this.f15955f.add(dVarD);
    }

    private final void e(o9.a aVar) {
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        aVar.g(-1L);
        o9.d dVarD = aVar.d();
        k.c(dVarD);
        dVarD.e().remove(aVar);
        this.f15955f.remove(dVarD);
        dVarD.l(aVar);
        this.f15954e.add(dVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(o9.a aVar) {
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                m mVar = m.f18828a;
            }
        } finally {
            synchronized (this) {
                c(aVar, -1L);
                m mVar2 = m.f18828a;
                threadCurrentThread.setName(name);
            }
        }
    }

    public final o9.a d() {
        boolean z10;
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f15955f.isEmpty()) {
            long jNanoTime = this.f15950a.nanoTime();
            Iterator it = this.f15955f.iterator();
            long jMin = Long.MAX_VALUE;
            o9.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                o9.a aVar2 = (o9.a) ((o9.d) it.next()).e().get(0);
                long jMax = Math.max(0L, aVar2.c() - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z10 || (!this.f15952c && !this.f15955f.isEmpty())) {
                    this.f15950a.execute(this.f15956g);
                }
                return aVar;
            }
            if (this.f15952c) {
                if (jMin < this.f15953d - jNanoTime) {
                    this.f15950a.a(this);
                }
                return null;
            }
            this.f15952c = true;
            this.f15953d = jNanoTime + jMin;
            try {
                try {
                    this.f15950a.b(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
                this.f15952c = false;
            } catch (Throwable th) {
                this.f15952c = false;
                throw th;
            }
        }
        return null;
    }

    public final void f() {
        int size = this.f15954e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((o9.d) this.f15954e.get(size)).b();
            }
        }
        for (int size2 = this.f15955f.size() - 1; -1 < size2; size2--) {
            o9.d dVar = (o9.d) this.f15955f.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f15955f.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f15950a;
    }

    public final void h(o9.d taskQueue) {
        k.f(taskQueue, "taskQueue");
        if (l9.d.f15530h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.c() == null) {
            if (taskQueue.e().isEmpty()) {
                this.f15955f.remove(taskQueue);
            } else {
                l9.d.c(this.f15955f, taskQueue);
            }
        }
        if (this.f15952c) {
            this.f15950a.a(this);
        } else {
            this.f15950a.execute(this.f15956g);
        }
    }

    public final o9.d i() {
        int i10;
        synchronized (this) {
            i10 = this.f15951b;
            this.f15951b = i10 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i10);
        return new o9.d(this, sb.toString());
    }
}
