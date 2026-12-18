package com.bumptech.glide.load.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f6797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f6798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f6799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m.a f6800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6801f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class ThreadFactoryC0104a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class RunnableC0105a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f6802a;

            RunnableC0105a(Runnable runnable) {
                this.f6802a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f6802a.run();
            }
        }

        ThreadFactoryC0104a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0105a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u2.b f6805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f6806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w2.c f6807c;

        c(u2.b bVar, m mVar, ReferenceQueue referenceQueue, boolean z10) {
            super(mVar, referenceQueue);
            this.f6805a = (u2.b) p3.k.e(bVar);
            this.f6807c = (mVar.f() && z10) ? (w2.c) p3.k.e(mVar.e()) : null;
            this.f6806b = mVar.f();
        }

        void a() {
            this.f6807c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0104a()));
    }

    synchronized void a(u2.b bVar, m mVar) {
        c cVar = (c) this.f6798c.put(bVar, new c(bVar, mVar, this.f6799d, this.f6796a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f6801f) {
            try {
                c((c) this.f6799d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        w2.c cVar2;
        synchronized (this) {
            this.f6798c.remove(cVar.f6805a);
            if (cVar.f6806b && (cVar2 = cVar.f6807c) != null) {
                this.f6800e.a(cVar.f6805a, new m(cVar2, true, false, cVar.f6805a, this.f6800e));
            }
        }
    }

    synchronized void d(u2.b bVar) {
        c cVar = (c) this.f6798c.remove(bVar);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized m e(u2.b bVar) {
        c cVar = (c) this.f6798c.get(bVar);
        if (cVar == null) {
            return null;
        }
        m mVar = (m) cVar.get();
        if (mVar == null) {
            c(cVar);
        }
        return mVar;
    }

    void f(m.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f6800e = aVar;
            }
        }
    }

    a(boolean z10, Executor executor) {
        this.f6798c = new HashMap();
        this.f6799d = new ReferenceQueue();
        this.f6796a = z10;
        this.f6797b = executor;
        executor.execute(new b());
    }
}
