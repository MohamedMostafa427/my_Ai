package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x8.a0 f15391a = new x8.a0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x8.a0 f15392b = new x8.a0("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x8.a0 f15393c = new x8.a0("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x8.a0 f15394d = new x8.a0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x8.a0 f15395e = new x8.a0("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d1 f15396f = new d1(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d1 f15397g = new d1(true);

    public static final Object g(Object obj) {
        return obj instanceof q1 ? new r1((q1) obj) : obj;
    }

    public static final Object h(Object obj) {
        q1 q1Var;
        r1 r1Var = obj instanceof r1 ? (r1) obj : null;
        return (r1Var == null || (q1Var = r1Var.f15299a) == null) ? obj : q1Var;
    }
}
