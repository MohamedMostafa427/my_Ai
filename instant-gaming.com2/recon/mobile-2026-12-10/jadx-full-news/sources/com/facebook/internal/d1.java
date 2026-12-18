package com.facebook.internal;

import com.facebook.FacebookException;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8097g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f8099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReentrantLock f8100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f8101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f8102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8103f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a();

        boolean cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f8104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f8105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f8106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d1 f8108e;

        public c(d1 d1Var, Runnable callback) {
            kotlin.jvm.internal.k.f(callback, "callback");
            this.f8108e = d1Var;
            this.f8104a = callback;
        }

        @Override // com.facebook.internal.d1.b
        public void a() {
            ReentrantLock reentrantLock = this.f8108e.f8100c;
            d1 d1Var = this.f8108e;
            reentrantLock.lock();
            try {
                if (!d()) {
                    d1Var.f8101d = e(d1Var.f8101d);
                    d1Var.f8101d = b(d1Var.f8101d, true);
                }
                z7.m mVar = z7.m.f18828a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final c b(c cVar, boolean z10) {
            a aVar = d1.f8097g;
            aVar.b(this.f8105b == null);
            aVar.b(this.f8106c == null);
            if (cVar == null) {
                this.f8106c = this;
                this.f8105b = this;
                cVar = this;
            } else {
                this.f8105b = cVar;
                c cVar2 = cVar.f8106c;
                this.f8106c = cVar2;
                if (cVar2 != null) {
                    cVar2.f8105b = this;
                }
                c cVar3 = this.f8105b;
                if (cVar3 != null) {
                    cVar3.f8106c = cVar2 != null ? cVar2.f8105b : null;
                }
            }
            return z10 ? this : cVar;
        }

        public final Runnable c() {
            return this.f8104a;
        }

        @Override // com.facebook.internal.d1.b
        public boolean cancel() {
            ReentrantLock reentrantLock = this.f8108e.f8100c;
            d1 d1Var = this.f8108e;
            reentrantLock.lock();
            try {
                if (d()) {
                    z7.m mVar = z7.m.f18828a;
                    return false;
                }
                d1Var.f8101d = e(d1Var.f8101d);
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public boolean d() {
            return this.f8107d;
        }

        public final c e(c cVar) {
            a aVar = d1.f8097g;
            aVar.b(this.f8105b != null);
            aVar.b(this.f8106c != null);
            if (cVar == this && (cVar = this.f8105b) == this) {
                cVar = null;
            }
            c cVar2 = this.f8105b;
            if (cVar2 != null) {
                cVar2.f8106c = this.f8106c;
            }
            c cVar3 = this.f8106c;
            if (cVar3 != null) {
                cVar3.f8105b = cVar2;
            }
            this.f8106c = null;
            this.f8105b = null;
            return cVar;
        }

        public void f(boolean z10) {
            this.f8107d = z10;
        }
    }

    public d1(int i10, Executor executor) {
        kotlin.jvm.internal.k.f(executor, "executor");
        this.f8098a = i10;
        this.f8099b = executor;
        this.f8100c = new ReentrantLock();
    }

    public static /* synthetic */ b f(d1 d1Var, Runnable runnable, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return d1Var.e(runnable, z10);
    }

    private final void g(final c cVar) {
        this.f8099b.execute(new Runnable() { // from class: com.facebook.internal.c1
            @Override // java.lang.Runnable
            public final void run() {
                d1.h(cVar, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(c node, d1 this$0) {
        kotlin.jvm.internal.k.f(node, "$node");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        try {
            node.c().run();
        } finally {
            this$0.i(node);
        }
    }

    private final void i(c cVar) {
        c cVar2;
        this.f8100c.lock();
        if (cVar != null) {
            this.f8102e = cVar.e(this.f8102e);
            this.f8103f--;
        }
        if (this.f8103f < this.f8098a) {
            cVar2 = this.f8101d;
            if (cVar2 != null) {
                this.f8101d = cVar2.e(cVar2);
                this.f8102e = cVar2.b(this.f8102e, false);
                this.f8103f++;
                cVar2.f(true);
            }
        } else {
            cVar2 = null;
        }
        this.f8100c.unlock();
        if (cVar2 != null) {
            g(cVar2);
        }
    }

    private final void j() {
        i(null);
    }

    public final b e(Runnable callback, boolean z10) {
        kotlin.jvm.internal.k.f(callback, "callback");
        c cVar = new c(this, callback);
        ReentrantLock reentrantLock = this.f8100c;
        reentrantLock.lock();
        try {
            this.f8101d = cVar.b(this.f8101d, z10);
            z7.m mVar = z7.m.f18828a;
            reentrantLock.unlock();
            j();
            return cVar;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public /* synthetic */ d1(int i10, Executor executor, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? 8 : i10, (i11 & 2) != 0 ? com.facebook.z.w() : executor);
    }
}
