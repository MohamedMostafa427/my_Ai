package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.u1;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AutoCloser {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f4731l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a2.d f4733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l0 f4734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m8.a f4735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f4736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f4738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicLong f4739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a2.c f4740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u1 f4742k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        long a();
    }

    public AutoCloser(long j10, TimeUnit timeUnit, b watch) {
        kotlin.jvm.internal.j.f(timeUnit, "timeUnit");
        kotlin.jvm.internal.j.f(watch, "watch");
        this.f4732a = watch;
        this.f4736e = new Object();
        this.f4737f = timeUnit.toMillis(j10);
        this.f4738g = new AtomicInteger(0);
        this.f4739h = new AtomicLong(watch.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        synchronized (this.f4736e) {
            try {
                if (this.f4732a.a() - this.f4739h.get() < this.f4737f) {
                    return;
                }
                if (this.f4738g.get() != 0) {
                    return;
                }
                m8.a aVar = this.f4735d;
                if (aVar == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                aVar.invoke();
                a2.c cVar = this.f4740i;
                if (cVar != null && cVar.isOpen()) {
                    cVar.close();
                }
                this.f4740i = null;
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f4736e) {
            try {
                this.f4741j = true;
                u1 u1Var = this.f4742k;
                if (u1Var != null) {
                    u1.a.a(u1Var, null, 1, null);
                }
                this.f4742k = null;
                a2.c cVar = this.f4740i;
                if (cVar != null) {
                    cVar.close();
                }
                this.f4740i = null;
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        l0 l0Var;
        int iDecrementAndGet = this.f4738g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.f4739h.set(this.f4732a.a());
        if (iDecrementAndGet == 0) {
            l0 l0Var2 = this.f4734c;
            if (l0Var2 == null) {
                kotlin.jvm.internal.j.u("coroutineScope");
                l0Var = null;
            } else {
                l0Var = l0Var2;
            }
            this.f4742k = kotlinx.coroutines.i.d(l0Var, null, null, new AutoCloser$decrementCountAndScheduleClose$2(this, null), 3, null);
        }
    }

    public final Object h(l block) {
        kotlin.jvm.internal.j.f(block, "block");
        try {
            return block.invoke(j());
        } finally {
            g();
        }
    }

    public final a2.c i() {
        return this.f4740i;
    }

    public final a2.c j() {
        u1 u1Var = this.f4742k;
        a2.d dVar = null;
        if (u1Var != null) {
            u1.a.a(u1Var, null, 1, null);
        }
        this.f4742k = null;
        this.f4738g.incrementAndGet();
        if (this.f4741j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.f4736e) {
            a2.c cVar = this.f4740i;
            if (cVar != null && cVar.isOpen()) {
                return cVar;
            }
            a2.d dVar2 = this.f4733b;
            if (dVar2 == null) {
                kotlin.jvm.internal.j.u("delegateOpenHelper");
            } else {
                dVar = dVar2;
            }
            a2.c cVarT = dVar.T();
            this.f4740i = cVarT;
            return cVarT;
        }
    }

    public final void k(l0 coroutineScope) {
        kotlin.jvm.internal.j.f(coroutineScope, "coroutineScope");
        this.f4734c = coroutineScope;
    }

    public final void l(a2.d delegateOpenHelper) {
        kotlin.jvm.internal.j.f(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof AutoClosingRoomOpenHelper) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f4733b = delegateOpenHelper;
    }

    public final void m(m8.a onAutoClose) {
        kotlin.jvm.internal.j.f(onAutoClose, "onAutoClose");
        this.f4735d = onAutoClose;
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
