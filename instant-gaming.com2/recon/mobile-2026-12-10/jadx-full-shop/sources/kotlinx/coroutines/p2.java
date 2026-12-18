package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p2 f15292a = new p2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15293b = x8.k0.a(new x8.a0("ThreadLocalEventLoop"));

    private p2() {
    }

    public final e1 a() {
        return (e1) f15293b.get();
    }

    public final e1 b() {
        ThreadLocal threadLocal = f15293b;
        e1 e1Var = (e1) threadLocal.get();
        if (e1Var != null) {
            return e1Var;
        }
        e1 e1VarA = h1.a();
        threadLocal.set(e1VarA);
        return e1VarA;
    }

    public final void c() {
        f15293b.set(null);
    }

    public final void d(e1 e1Var) {
        f15293b.set(e1Var);
    }
}
