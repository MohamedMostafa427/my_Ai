package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class ModernAsyncTask {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Handler f4006i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Status f4008c = Status.PENDING;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f4009e = new AtomicBoolean();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicBoolean f4010h = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FutureTask f4007a = new b(new a());

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            ModernAsyncTask.this.f4010h.set(true);
            Object objB = null;
            try {
                Process.setThreadPriority(10);
                objB = ModernAsyncTask.this.b();
                Binder.flushPendingCommands();
                ModernAsyncTask.this.i(objB);
                return objB;
            } catch (Throwable th) {
                try {
                    ModernAsyncTask.this.f4009e.set(true);
                    throw th;
                } catch (Throwable th2) {
                    ModernAsyncTask.this.i(objB);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends FutureTask {
        b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.j(get());
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                ModernAsyncTask.this.j(null);
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f4017a;

        c(Object obj) {
            this.f4017a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            ModernAsyncTask.this.d(this.f4017a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4019a;

        static {
            int[] iArr = new int[Status.values().length];
            f4019a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4019a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    ModernAsyncTask() {
    }

    private static Handler e() {
        Handler handler;
        synchronized (ModernAsyncTask.class) {
            try {
                if (f4006i == null) {
                    f4006i = new Handler(Looper.getMainLooper());
                }
                handler = f4006i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z10) {
        this.f4009e.set(true);
        return this.f4007a.cancel(z10);
    }

    protected abstract Object b();

    public final void c(Executor executor) {
        if (this.f4008c == Status.PENDING) {
            this.f4008c = Status.RUNNING;
            executor.execute(this.f4007a);
            return;
        }
        int i10 = d.f4019a[this.f4008c.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    void d(Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f4008c = Status.FINISHED;
    }

    public final boolean f() {
        return this.f4009e.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    void i(Object obj) {
        e().post(new c(obj));
    }

    void j(Object obj) {
        if (this.f4010h.get()) {
            return;
        }
        i(obj);
    }
}
