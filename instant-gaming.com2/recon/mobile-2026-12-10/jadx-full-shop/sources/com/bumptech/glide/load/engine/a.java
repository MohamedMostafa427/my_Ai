package com.bumptech.glide.load.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f6810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f6811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f6812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m.a f6813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f6814f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class ThreadFactoryC0104a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class RunnableC0105a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f6815a;

            RunnableC0105a(Runnable runnable) {
                this.f6815a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f6815a.run();
            }
        }

        ThreadFactoryC0104a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0105a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final u2.b f6818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f6819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w2.c f6820c;

        c(u2.b bVar, m mVar, ReferenceQueue referenceQueue, boolean z10) {
            super(mVar, referenceQueue);
            this.f6818a = (u2.b) p3.k.e(bVar);
            this.f6820c = (mVar.f() && z10) ? (w2.c) p3.k.e(mVar.e()) : null;
            this.f6819b = mVar.f();
        }

        void a() {
            this.f6820c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0104a()));
    }

    synchronized void a(u2.b bVar, m mVar) {
        c cVar = (c) this.f6811c.put(bVar, new c(bVar, mVar, this.f6812d, this.f6809a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f6814f) {
            try {
                c((c) this.f6812d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        w2.c cVar2;
        synchronized (this) {
            this.f6811c.remove(cVar.f6818a);
            if (cVar.f6819b && (cVar2 = cVar.f6820c) != null) {
                this.f6813e.a(cVar.f6818a, new m(cVar2, true, false, cVar.f6818a, this.f6813e));
            }
        }
    }

    synchronized void d(u2.b bVar) {
        c cVar = (c) this.f6811c.remove(bVar);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized m e(u2.b bVar) {
        c cVar = (c) this.f6811c.get(bVar);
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
                this.f6813e = aVar;
            }
        }
    }

    a(boolean z10, Executor executor) {
        this.f6811c = new HashMap();
        this.f6812d = new ReferenceQueue();
        this.f6809a = z10;
        this.f6810b = executor;
        executor.execute(new b());
    }
}
