package m0;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f15549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f15550b;

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class RunnableC0196a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f15551a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Typeface f15552c;

        RunnableC0196a(g.c cVar, Typeface typeface) {
            this.f15551a = cVar;
            this.f15552c = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15551a.b(this.f15552c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f15554a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15555c;

        b(g.c cVar, int i10) {
            this.f15554a = cVar;
            this.f15555c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15554a.a(this.f15555c);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f15549a = cVar;
        this.f15550b = executor;
    }

    private void a(int i10) {
        this.f15550b.execute(new b(this.f15549a, i10));
    }

    private void c(Typeface typeface) {
        this.f15550b.execute(new RunnableC0196a(this.f15549a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f15583a);
        } else {
            a(eVar.f15584b);
        }
    }
}
