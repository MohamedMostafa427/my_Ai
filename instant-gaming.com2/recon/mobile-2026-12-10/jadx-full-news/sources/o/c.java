package o;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f15870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f15871d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f15872e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f15873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f15874b;

    private c() {
        d dVar = new d();
        this.f15874b = dVar;
        this.f15873a = dVar;
    }

    public static Executor f() {
        return f15872e;
    }

    public static c g() {
        if (f15870c != null) {
            return f15870c;
        }
        synchronized (c.class) {
            try {
                if (f15870c == null) {
                    f15870c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f15870c;
    }

    @Override // o.e
    public void a(Runnable runnable) {
        this.f15873a.a(runnable);
    }

    @Override // o.e
    public boolean b() {
        return this.f15873a.b();
    }

    @Override // o.e
    public void c(Runnable runnable) {
        this.f15873a.c(runnable);
    }
}
