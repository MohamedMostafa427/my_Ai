package com.facebook.internal;

import com.facebook.FacebookException;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8128g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f8130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReentrantLock f8131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f8132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f8133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8134f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(boolean z10) {
            if (!z10) {
                throw new FacebookException("Validation failed");
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a();

        boolean cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f8135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f8136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f8137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f1 f8139e;

        public c(f1 f1Var, Runnable callback) {
            kotlin.jvm.internal.j.f(callback, "callback");
            this.f8139e = f1Var;
            this.f8135a = callback;
        }

        @Override // com.facebook.internal.f1.b
        public void a() {
            ReentrantLock reentrantLock = this.f8139e.f8131c;
            f1 f1Var = this.f8139e;
            reentrantLock.lock();
            try {
                if (!d()) {
                    f1Var.f8132d = e(f1Var.f8132d);
                    f1Var.f8132d = b(f1Var.f8132d, true);
                }
                z7.m mVar = z7.m.f18844a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final c b(c cVar, boolean z10) {
            a aVar = f1.f8128g;
            aVar.b(this.f8136b == null);
            aVar.b(this.f8137c == null);
            if (cVar == null) {
                this.f8137c = this;
                this.f8136b = this;
                cVar = this;
            } else {
                this.f8136b = cVar;
                c cVar2 = cVar.f8137c;
                this.f8137c = cVar2;
                if (cVar2 != null) {
                    cVar2.f8136b = this;
                }
                c cVar3 = this.f8136b;
                if (cVar3 != null) {
                    cVar3.f8137c = cVar2 != null ? cVar2.f8136b : null;
                }
            }
            return z10 ? this : cVar;
        }

        public final Runnable c() {
            return this.f8135a;
        }

        @Override // com.facebook.internal.f1.b
        public boolean cancel() {
            ReentrantLock reentrantLock = this.f8139e.f8131c;
            f1 f1Var = this.f8139e;
            reentrantLock.lock();
            try {
                if (d()) {
                    z7.m mVar = z7.m.f18844a;
                    return false;
                }
                f1Var.f8132d = e(f1Var.f8132d);
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public boolean d() {
            return this.f8138d;
        }

        public final c e(c cVar) {
            a aVar = f1.f8128g;
            aVar.b(this.f8136b != null);
            aVar.b(this.f8137c != null);
            if (cVar == this && (cVar = this.f8136b) == this) {
                cVar = null;
            }
            c cVar2 = this.f8136b;
            if (cVar2 != null) {
                cVar2.f8137c = this.f8137c;
            }
            c cVar3 = this.f8137c;
            if (cVar3 != null) {
                cVar3.f8136b = cVar2;
            }
            this.f8137c = null;
            this.f8136b = null;
            return cVar;
        }

        public void f(boolean z10) {
            this.f8138d = z10;
        }
    }

    public f1(int i10, Executor executor) {
        kotlin.jvm.internal.j.f(executor, "executor");
        this.f8129a = i10;
        this.f8130b = executor;
        this.f8131c = new ReentrantLock();
    }

    public static /* synthetic */ b f(f1 f1Var, Runnable runnable, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return f1Var.e(runnable, z10);
    }

    private final void g(final c cVar) {
        this.f8130b.execute(new Runnable() { // from class: com.facebook.internal.e1
            @Override // java.lang.Runnable
            public final void run() {
                f1.h(cVar, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(c node, f1 this$0) {
        kotlin.jvm.internal.j.f(node, "$node");
        kotlin.jvm.internal.j.f(this$0, "this$0");
        try {
            node.c().run();
        } finally {
            this$0.i(node);
        }
    }

    private final void i(c cVar) {
        c cVar2;
        this.f8131c.lock();
        if (cVar != null) {
            this.f8133e = cVar.e(this.f8133e);
            this.f8134f--;
        }
        if (this.f8134f < this.f8129a) {
            cVar2 = this.f8132d;
            if (cVar2 != null) {
                this.f8132d = cVar2.e(cVar2);
                this.f8133e = cVar2.b(this.f8133e, false);
                this.f8134f++;
                cVar2.f(true);
            }
        } else {
            cVar2 = null;
        }
        this.f8131c.unlock();
        if (cVar2 != null) {
            g(cVar2);
        }
    }

    private final void j() {
        i(null);
    }

    public final b e(Runnable callback, boolean z10) {
        kotlin.jvm.internal.j.f(callback, "callback");
        c cVar = new c(this, callback);
        ReentrantLock reentrantLock = this.f8131c;
        reentrantLock.lock();
        try {
            this.f8132d = cVar.b(this.f8132d, z10);
            z7.m mVar = z7.m.f18844a;
            reentrantLock.unlock();
            j();
            return cVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public /* synthetic */ f1(int i10, Executor executor, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 8 : i10, (i11 & 2) != 0 ? com.facebook.z.w() : executor);
    }
}
