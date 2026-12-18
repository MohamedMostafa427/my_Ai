package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4704a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f4705c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f4706e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f4707h;

    public g0(Executor executor) {
        kotlin.jvm.internal.j.f(executor, "executor");
        this.f4704a = executor;
        this.f4705c = new ArrayDeque();
        this.f4707h = new Object();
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
        synchronized (this.f4707h) {
            try {
                Object objPoll = this.f4705c.poll();
                Runnable runnable = (Runnable) objPoll;
                this.f4706e = runnable;
                if (objPoll != null) {
                    this.f4704a.execute(runnable);
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        kotlin.jvm.internal.j.f(command, "command");
        synchronized (this.f4707h) {
            try {
                this.f4705c.offer(new Runnable() { // from class: androidx.room.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0.b(command, this);
                    }
                });
                if (this.f4706e == null) {
                    c();
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
