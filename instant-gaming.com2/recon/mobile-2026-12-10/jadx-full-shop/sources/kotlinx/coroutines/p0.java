package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f15289a = x8.b0.f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s0 f15290b = b();

    public static final s0 a() {
        return f15290b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final s0 b() {
        if (!f15289a) {
            return o0.f15286m;
        }
        c2 c2VarC = y0.c();
        return (x8.r.c(c2VarC) || !(c2VarC instanceof s0)) ? o0.f15286m : (s0) c2VarC;
    }
}
