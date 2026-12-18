package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x8.a0 f15375a = new x8.a0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x8.a0 f15376b = new x8.a0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x8.a0 f15377c = new x8.a0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x8.a0 f15378d = new x8.a0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x8.a0 f15379e = new x8.a0("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d1 f15380f = new d1(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d1 f15381g = new d1(true);

    public static final Object g(Object obj) {
        return obj instanceof q1 ? new r1((q1) obj) : obj;
    }

    public static final Object h(Object obj) {
        q1 q1Var;
        r1 r1Var = obj instanceof r1 ? (r1) obj : null;
        return (r1Var == null || (q1Var = r1Var.f15283a) == null) ? obj : q1Var;
    }
}
