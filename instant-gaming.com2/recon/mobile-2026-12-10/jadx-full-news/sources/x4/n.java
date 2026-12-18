package x4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f18248a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f18249a;

        a(Runnable runnable) {
            this.f18249a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18249a.run();
            } catch (Exception e10) {
                b5.a.c("Executor", "Background execution failure.", e10);
            }
        }
    }

    n(Executor executor) {
        this.f18248a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18248a.execute(new a(runnable));
    }
}
