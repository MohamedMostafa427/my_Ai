package x4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f18264a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f18265a;

        a(Runnable runnable) {
            this.f18265a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18265a.run();
            } catch (Exception e10) {
                b5.a.c("Executor", "Background execution failure.", e10);
            }
        }
    }

    n(Executor executor) {
        this.f18264a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18264a.execute(new a(runnable));
    }
}
