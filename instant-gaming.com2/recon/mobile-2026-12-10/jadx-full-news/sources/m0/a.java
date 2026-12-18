package m0;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f15533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f15534b;

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class RunnableC0195a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f15535a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Typeface f15536c;

        RunnableC0195a(g.c cVar, Typeface typeface) {
            this.f15535a = cVar;
            this.f15536c = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15535a.b(this.f15536c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f15538a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15539c;

        b(g.c cVar, int i10) {
            this.f15538a = cVar;
            this.f15539c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15538a.a(this.f15539c);
        }
    }

    a(g.c cVar, Executor executor) {
        this.f15533a = cVar;
        this.f15534b = executor;
    }

    private void a(int i10) {
        this.f15534b.execute(new b(this.f15533a, i10));
    }

    private void c(Typeface typeface) {
        this.f15534b.execute(new RunnableC0195a(this.f15533a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f15567a);
        } else {
            a(eVar.f15568b);
        }
    }
}
