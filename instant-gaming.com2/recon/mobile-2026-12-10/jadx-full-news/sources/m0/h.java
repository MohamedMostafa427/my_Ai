package m0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15577b;

        /* JADX INFO: renamed from: m0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class C0196a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f15578a;

            C0196a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f15578a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f15578a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f15576a = str;
            this.f15577b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0196a(runnable, this.f15576a, this.f15577b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f15579a;

        b(Handler handler) {
            this.f15579a = (Handler) p0.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f15579a.post((Runnable) p0.g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f15579a + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable f15580a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p0.a f15581c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f15582e;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p0.a f15583a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f15584c;

            a(p0.a aVar, Object obj) {
                this.f15583a = aVar;
                this.f15584c = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f15583a.accept(this.f15584c);
            }
        }

        c(Handler handler, Callable callable, p0.a aVar) {
            this.f15580a = callable;
            this.f15581c = aVar;
            this.f15582e = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f15580a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f15582e.post(new a(this.f15581c, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, p0.a aVar) {
        executor.execute(new c(m0.b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
