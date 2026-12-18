package k1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f14260d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14262b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    static {
        kotlin.jvm.internal.f fVar = null;
        f14259c = new a(fVar);
        float f10 = 0.0f;
        f14260d = new c(f10, f10, 3, fVar);
    }

    public c(float f10, float f11) {
        this.f14261a = f10;
        this.f14262b = f11;
    }

    public final float a() {
        return this.f14261a;
    }

    public final float b() {
        return this.f14262b;
    }

    public /* synthetic */ c(float f10, float f11, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }
}
