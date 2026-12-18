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
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f15963h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f15964i = new e(new c(l9.d.M(l9.d.f15547i + " TaskRunner", true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f15965j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f15966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f15971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f15972g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(e eVar);

        void b(e eVar, long j10);

        void execute(Runnable runnable);

        long nanoTime();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        public final Logger a() {
            return e.f15965j;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f15973a;

        public c(ThreadFactory threadFactory) {
            j.f(threadFactory, "threadFactory");
            this.f15973a = new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // o9.e.a
        public void a(e taskRunner) {
            j.f(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // o9.e.a
        public void b(e taskRunner, long j10) throws InterruptedException {
            j.f(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // o9.e.a
        public void execute(Runnable runnable) {
            j.f(runnable, "runnable");
            this.f15973a.execute(runnable);
        }

        @Override // o9.e.a
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                j.c(dVarD);
                e eVar2 = e.this;
                boolean zIsLoggable = e.f15963h.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = dVarD.h().g().nanoTime();
                    o9.b.c(aVarD, dVarD, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    eVar2.j(aVarD);
                    try {
                        m mVar = m.f18844a;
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
        j.e(logger, "getLogger(TaskRunner::class.java.name)");
        f15965j = logger;
    }

    public e(a backend) {
        j.f(backend, "backend");
        this.f15966a = backend;
        this.f15967b = 10000;
        this.f15970e = new ArrayList();
        this.f15971f = new ArrayList();
        this.f15972g = new d();
    }

    private final void c(o9.a aVar, long j10) {
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        o9.d dVarD = aVar.d();
        j.c(dVarD);
        if (dVarD.c() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.f15970e.remove(dVarD);
        if (j10 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j10, true);
        }
        if (dVarD.e().isEmpty()) {
            return;
        }
        this.f15971f.add(dVarD);
    }

    private final void e(o9.a aVar) {
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        aVar.g(-1L);
        o9.d dVarD = aVar.d();
        j.c(dVarD);
        dVarD.e().remove(aVar);
        this.f15971f.remove(dVarD);
        dVarD.l(aVar);
        this.f15970e.add(dVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(o9.a aVar) {
        if (l9.d.f15546h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                m mVar = m.f18844a;
            }
        } finally {
            synchronized (this) {
                c(aVar, -1L);
                m mVar2 = m.f18844a;
                threadCurrentThread.setName(name);
            }
        }
    }

    public final o9.a d() {
        boolean z10;
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f15971f.isEmpty()) {
            long jNanoTime = this.f15966a.nanoTime();
            Iterator it = this.f15971f.iterator();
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
                if (z10 || (!this.f15968c && !this.f15971f.isEmpty())) {
                    this.f15966a.execute(this.f15972g);
                }
                return aVar;
            }
            if (this.f15968c) {
                if (jMin < this.f15969d - jNanoTime) {
                    this.f15966a.a(this);
                }
                return null;
            }
            this.f15968c = true;
            this.f15969d = jNanoTime + jMin;
            try {
                try {
                    this.f15966a.b(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
                this.f15968c = false;
            } catch (Throwable th) {
                this.f15968c = false;
                throw th;
            }
        }
        return null;
    }

    public final void f() {
        int size = this.f15970e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((o9.d) this.f15970e.get(size)).b();
            }
        }
        for (int size2 = this.f15971f.size() - 1; -1 < size2; size2--) {
            o9.d dVar = (o9.d) this.f15971f.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f15971f.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f15966a;
    }

    public final void h(o9.d taskQueue) {
        j.f(taskQueue, "taskQueue");
        if (l9.d.f15546h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.c() == null) {
            if (taskQueue.e().isEmpty()) {
                this.f15971f.remove(taskQueue);
            } else {
                l9.d.c(this.f15971f, taskQueue);
            }
        }
        if (this.f15968c) {
            this.f15966a.a(this);
        } else {
            this.f15966a.execute(this.f15972g);
        }
    }

    public final o9.d i() {
        int i10;
        synchronized (this) {
            i10 = this.f15967b;
            this.f15967b = i10 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i10);
        return new o9.d(this, sb.toString());
    }
}
