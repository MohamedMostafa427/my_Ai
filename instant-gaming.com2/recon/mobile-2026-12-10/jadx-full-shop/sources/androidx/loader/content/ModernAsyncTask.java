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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class ModernAsyncTask {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Handler f4001i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Status f4003c = Status.PENDING;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f4004e = new AtomicBoolean();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicBoolean f4005h = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FutureTask f4002a = new b(new a());

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            ModernAsyncTask.this.f4005h.set(true);
            Object objB = null;
            try {
                Process.setThreadPriority(10);
                objB = ModernAsyncTask.this.b();
                Binder.flushPendingCommands();
                ModernAsyncTask.this.i(objB);
                return objB;
            } catch (Throwable th) {
                try {
                    ModernAsyncTask.this.f4004e.set(true);
                    throw th;
                } catch (Throwable th2) {
                    ModernAsyncTask.this.i(objB);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f4012a;

        c(Object obj) {
            this.f4012a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            ModernAsyncTask.this.d(this.f4012a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4014a;

        static {
            int[] iArr = new int[Status.values().length];
            f4014a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4014a[Status.FINISHED.ordinal()] = 2;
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
                if (f4001i == null) {
                    f4001i = new Handler(Looper.getMainLooper());
                }
                handler = f4001i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z10) {
        this.f4004e.set(true);
        return this.f4002a.cancel(z10);
    }

    protected abstract Object b();

    public final void c(Executor executor) {
        if (this.f4003c == Status.PENDING) {
            this.f4003c = Status.RUNNING;
            executor.execute(this.f4002a);
            return;
        }
        int i10 = d.f4014a[this.f4003c.ordinal()];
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
        this.f4003c = Status.FINISHED;
    }

    public final boolean f() {
        return this.f4004e.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    void i(Object obj) {
        e().post(new c(obj));
    }

    void j(Object obj) {
        if (this.f4005h.get()) {
            return;
        }
        i(obj);
    }
}
