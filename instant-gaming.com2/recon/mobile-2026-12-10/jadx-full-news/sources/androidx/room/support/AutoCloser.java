package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class AutoCloser {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f4736l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a2.d f4738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l0 f4739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m8.a f4740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f4741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f4743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicLong f4744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a2.c f4745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u1 f4747k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        long a();
    }

    public AutoCloser(long j10, TimeUnit timeUnit, b watch) {
        kotlin.jvm.internal.k.f(timeUnit, "timeUnit");
        kotlin.jvm.internal.k.f(watch, "watch");
        this.f4737a = watch;
        this.f4741e = new Object();
        this.f4742f = timeUnit.toMillis(j10);
        this.f4743g = new AtomicInteger(0);
        this.f4744h = new AtomicLong(watch.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        synchronized (this.f4741e) {
            try {
                if (this.f4737a.a() - this.f4744h.get() < this.f4742f) {
                    return;
                }
                if (this.f4743g.get() != 0) {
                    return;
                }
                m8.a aVar = this.f4740d;
                if (aVar == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                aVar.invoke();
                a2.c cVar = this.f4745i;
                if (cVar != null && cVar.isOpen()) {
                    cVar.close();
                }
                this.f4745i = null;
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f4741e) {
            try {
                this.f4746j = true;
                u1 u1Var = this.f4747k;
                if (u1Var != null) {
                    u1.a.a(u1Var, null, 1, null);
                }
                this.f4747k = null;
                a2.c cVar = this.f4745i;
                if (cVar != null) {
                    cVar.close();
                }
                this.f4745i = null;
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        l0 l0Var;
        int iDecrementAndGet = this.f4743g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.f4744h.set(this.f4737a.a());
        if (iDecrementAndGet == 0) {
            l0 l0Var2 = this.f4739c;
            if (l0Var2 == null) {
                kotlin.jvm.internal.k.u("coroutineScope");
                l0Var = null;
            } else {
                l0Var = l0Var2;
            }
            this.f4747k = kotlinx.coroutines.i.d(l0Var, null, null, new AutoCloser$decrementCountAndScheduleClose$2(this, null), 3, null);
        }
    }

    public final Object h(l block) {
        kotlin.jvm.internal.k.f(block, "block");
        try {
            return block.invoke(j());
        } finally {
            g();
        }
    }

    public final a2.c i() {
        return this.f4745i;
    }

    public final a2.c j() {
        u1 u1Var = this.f4747k;
        a2.d dVar = null;
        if (u1Var != null) {
            u1.a.a(u1Var, null, 1, null);
        }
        this.f4747k = null;
        this.f4743g.incrementAndGet();
        if (this.f4746j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.f4741e) {
            a2.c cVar = this.f4745i;
            if (cVar != null && cVar.isOpen()) {
                return cVar;
            }
            a2.d dVar2 = this.f4738b;
            if (dVar2 == null) {
                kotlin.jvm.internal.k.u("delegateOpenHelper");
            } else {
                dVar = dVar2;
            }
            a2.c cVarT = dVar.T();
            this.f4745i = cVarT;
            return cVarT;
        }
    }

    public final void k(l0 coroutineScope) {
        kotlin.jvm.internal.k.f(coroutineScope, "coroutineScope");
        this.f4739c = coroutineScope;
    }

    public final void l(a2.d delegateOpenHelper) {
        kotlin.jvm.internal.k.f(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof AutoClosingRoomOpenHelper) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f4738b = delegateOpenHelper;
    }

    public final void m(m8.a onAutoClose) {
        kotlin.jvm.internal.k.f(onAutoClose, "onAutoClose");
        this.f4740d = onAutoClose;
    }

    public /* synthetic */ AutoCloser(long j10, TimeUnit timeUnit, b bVar, int i10, kotlin.jvm.internal.f fVar) {
        this(j10, timeUnit, (i10 & 4) != 0 ? new b() { // from class: androidx.room.support.a
            @Override // androidx.room.support.AutoCloser.b
            public final long a() {
                return AutoCloser.b();
            }
        } : bVar);
    }
}
