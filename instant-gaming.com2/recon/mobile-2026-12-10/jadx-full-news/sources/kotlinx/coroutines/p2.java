package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p2 f15276a = new p2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15277b = x8.k0.a(new x8.a0("ThreadLocalEventLoop"));

    private p2() {
    }

    public final e1 a() {
        return (e1) f15277b.get();
    }

    public final e1 b() {
        ThreadLocal threadLocal = f15277b;
        e1 e1Var = (e1) threadLocal.get();
        if (e1Var != null) {
            return e1Var;
        }
        e1 e1VarA = h1.a();
        threadLocal.set(e1VarA);
        return e1VarA;
    }

    public final void c() {
        f15277b.set(null);
    }

    public final void d(e1 e1Var) {
        f15277b.set(e1Var);
    }
}
