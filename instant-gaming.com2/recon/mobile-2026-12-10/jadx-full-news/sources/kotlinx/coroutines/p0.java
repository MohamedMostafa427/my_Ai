package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f15273a = x8.b0.f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s0 f15274b = b();

    public static final s0 a() {
        return f15274b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final s0 b() {
        if (!f15273a) {
            return o0.f15270m;
        }
        c2 c2VarC = y0.c();
        return (x8.r.c(c2VarC) || !(c2VarC instanceof s0)) ? o0.f15270m : (s0) c2VarC;
    }
}
