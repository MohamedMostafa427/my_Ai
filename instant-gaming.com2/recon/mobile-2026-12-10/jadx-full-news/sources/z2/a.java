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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f18742c = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile int f18743e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f18744a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f18745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f18748d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f18749e = e.f18763d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f18750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f18751g;

        b(boolean z10) {
            this.f18745a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f18750f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f18750f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f18746b, this.f18747c, this.f18751g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f18748d, this.f18750f, this.f18749e, this.f18745a));
            if (this.f18751g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f18750f = str;
            return this;
        }

        public b c(int i10) {
            this.f18746b = i10;
            this.f18747c = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: z2.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0276a extends Thread {
            C0276a(Runnable runnable) {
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
            return new C0276a(runnable);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f18753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f18755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f18756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f18757e = new AtomicInteger();

        /* JADX INFO: renamed from: z2.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class RunnableC0277a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f18758a;

            RunnableC0277a(Runnable runnable) {
                this.f18758a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f18756d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f18758a.run();
                } catch (Throwable th) {
                    d.this.f18755c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f18753a = threadFactory;
            this.f18754b = str;
            this.f18755c = eVar;
            this.f18756d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f18753a.newThread(new RunnableC0277a(runnable));
            threadNewThread.setName("glide-" + this.f18754b + "-thread-" + this.f18757e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f18744a = executorService;
    }

    static int a() {
        return b() >= 4 ? 2 : 1;
    }

    public static int b() {
        if (f18743e == 0) {
            f18743e = Math.min(4, z2.b.a());
        }
        return f18743e;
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
        return new a(new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, f18742c, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f18763d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f18744a.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        p1.e.a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18744a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f18744a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f18744a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f18744a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f18744a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f18744a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f18744a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f18744a.submit(runnable);
    }

    public String toString() {
        return this.f18744a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f18744a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f18744a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f18744a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f18744a.submit(callable);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f18760a = new C0278a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f18761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f18762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f18763d;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            f18761b = bVar;
            f18762c = new c();
            f18763d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: z2.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0278a implements e {
            C0278a() {
            }

            @Override // z2.a.e
            public void a(Throwable th) {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class b implements e {
            b() {
            }

            @Override // z2.a.e
            public void a(Throwable th) {
            }
        }
    }
}
