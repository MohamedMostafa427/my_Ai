package o;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f15886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f15887d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f15888e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f15889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f15890b;

    private c() {
        d dVar = new d();
        this.f15890b = dVar;
        this.f15889a = dVar;
    }

    public static Executor f() {
        return f15888e;
    }

    public static c g() {
        if (f15886c != null) {
            return f15886c;
        }
        synchronized (c.class) {
            try {
                if (f15886c == null) {
                    f15886c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f15886c;
    }

    @Override // o.e
    public void a(Runnable runnable) {
        this.f15889a.a(runnable);
    }

    @Override // o.e
    public boolean b() {
        return this.f15889a.b();
    }

    @Override // o.e
    public void c(Runnable runnable) {
        this.f15889a.c(runnable);
    }
}
