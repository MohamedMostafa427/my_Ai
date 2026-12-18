package z2;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import com.google.android.gms.common.api.Api;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f18758c = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile int f18759e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f18760a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f18761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f18764d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f18765e = e.f18779d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f18766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f18767g;

        b(boolean z10) {
            this.f18761a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f18766f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f18766f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f18762b, this.f18763c, this.f18767g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f18764d, this.f18766f, this.f18765e, this.f18761a));
            if (this.f18767g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f18766f = str;
            return this;
        }

        public b c(int i10) {
            this.f18762b = i10;
            this.f18763c = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: z2.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class C0277a extends Thread {
            C0277a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0277a(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f18769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f18771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f18772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f18773e = new AtomicInteger();

        /* JADX INFO: renamed from: z2.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class RunnableC0278a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f18774a;

            RunnableC0278a(Runnable runnable) {
                this.f18774a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f18772d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f18774a.run();
                } catch (Throwable th) {
                    d.this.f18771c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f18769a = threadFactory;
            this.f18770b = str;
            this.f18771c = eVar;
            this.f18772d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f18769a.newThread(new RunnableC0278a(runnable));
            threadNewThread.setName("glide-" + this.f18770b + "-thread-" + this.f18773e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f18760a = executorService;
    }

    static int a() {
        return b() >= 4 ? 2 : 1;
    }

    public static int b() {
        if (f18759e == 0) {
            f18759e = Math.min(4, z2.b.a());
        }
        return f18759e;
    }

    public static b d() {
        return new b(true).c(a()).b("animation");
    }

    public static a e() {
        return d().a();
    }

    public static b f() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a n() {
        return f().a();
    }

    public static b o() {
        return new b(false).c(b()).b("source");
    }

    public static a p() {
        return o().a();
    }

    public static a x() {
        return new a(new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, f18758c, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f18779d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f18760a.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        p1.e.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18760a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f18760a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f18760a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f18760a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f18760a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f18760a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f18760a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f18760a.submit(runnable);
    }

    public String toString() {
        return this.f18760a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f18760a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f18760a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f18760a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f18760a.submit(callable);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f18776a = new C0279a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f18777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f18778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f18779d;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class c implements e {
            c() {
            }

            @Override // z2.a.e
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f18777b = bVar;
            f18778c = new c();
            f18779d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: z2.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class C0279a implements e {
            C0279a() {
            }

            @Override // z2.a.e
            public void a(Throwable th) {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class b implements e {
            b() {
            }

            @Override // z2.a.e
            public void a(Throwable th) {
            }
        }
    }
}
