package o9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.k;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f15944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f15945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15946f;

    public d(e taskRunner, String name) {
        k.f(taskRunner, "taskRunner");
        k.f(name, "name");
        this.f15941a = taskRunner;
        this.f15942b = name;
        this.f15945e = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        dVar.i(aVar, j10);
    }

    public final void a() {
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f15941a) {
            try {
                if (b()) {
                    this.f15941a.h(this);
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f15944d;
        if (aVar != null) {
            k.c(aVar);
            if (aVar.a()) {
                this.f15946f = true;
            }
        }
        boolean z10 = false;
        for (int size = this.f15945e.size() - 1; -1 < size; size--) {
            if (((a) this.f15945e.get(size)).a()) {
                a aVar2 = (a) this.f15945e.get(size);
                if (e.f15947h.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.f15945e.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final a c() {
        return this.f15944d;
    }

    public final boolean d() {
        return this.f15946f;
    }

    public final List e() {
        return this.f15945e;
    }

    public final String f() {
        return this.f15942b;
    }

    public final boolean g() {
        return this.f15943c;
    }

    public final e h() {
        return this.f15941a;
    }

    public final void i(a task, long j10) {
        k.f(task, "task");
        synchronized (this.f15941a) {
            if (!this.f15943c) {
                if (k(task, j10, false)) {
                    this.f15941a.h(this);
                }
                m mVar = m.f18828a;
            } else if (task.a()) {
                if (e.f15947h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f15947h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a task, long j10, boolean z10) {
        String str;
        k.f(task, "task");
        task.e(this);
        long jNanoTime = this.f15941a.g().nanoTime();
        long j11 = jNanoTime + j10;
        int iIndexOf = this.f15945e.indexOf(task);
        if (iIndexOf != -1) {
            if (task.c() <= j11) {
                if (e.f15947h.a().isLoggable(Level.FINE)) {
                    b.c(task, this, "already scheduled");
                }
                return false;
            }
            this.f15945e.remove(iIndexOf);
        }
        task.g(j11);
        if (e.f15947h.a().isLoggable(Level.FINE)) {
            if (z10) {
                str = "run again after " + b.b(j11 - jNanoTime);
            } else {
                str = "scheduled after " + b.b(j11 - jNanoTime);
            }
            b.c(task, this, str);
        }
        Iterator it = this.f15945e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).c() - jNanoTime > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f15945e.size();
        }
        this.f15945e.add(size, task);
        return size == 0;
    }

    public final void l(a aVar) {
        this.f15944d = aVar;
    }

    public final void m(boolean z10) {
        this.f15946f = z10;
    }

    public final void n() {
        if (l9.d.f15530h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f15941a) {
            try {
                this.f15943c = true;
                if (b()) {
                    this.f15941a.h(this);
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f15942b;
    }
}
