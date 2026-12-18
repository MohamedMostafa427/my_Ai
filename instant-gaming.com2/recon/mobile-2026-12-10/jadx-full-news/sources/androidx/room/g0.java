package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4709a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f4710c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f4711e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f4712h;

    public g0(Executor executor) {
        kotlin.jvm.internal.k.f(executor, "executor");
        this.f4709a = executor;
        this.f4710c = new ArrayDeque();
        this.f4712h = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable runnable, g0 g0Var) {
        try {
            runnable.run();
        } finally {
            g0Var.c();
        }
    }

    public final void c() {
        synchronized (this.f4712h) {
            try {
                Object objPoll = this.f4710c.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f4711e = runnable;
                if (objPoll != null) {
                    this.f4709a.execute(runnable);
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        kotlin.jvm.internal.k.f(command, "command");
        synchronized (this.f4712h) {
            try {
                this.f4710c.offer(new Runnable() { // from class: androidx.room.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.b(command, this);
                    }
                });
                if (this.f4711e == null) {
                    c();
                }
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
