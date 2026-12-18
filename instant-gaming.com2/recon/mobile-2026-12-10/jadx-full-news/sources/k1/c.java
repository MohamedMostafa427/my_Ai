package k1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f14243d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14245b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    static {
        kotlin.jvm.internal.f fVar = null;
        f14242c = new a(fVar);
        float f10 = 0.0f;
        f14243d = new c(f10, f10, 3, fVar);
    }

    public c(float f10, float f11) {
        this.f14244a = f10;
        this.f14245b = f11;
    }

    public final float a() {
        return this.f14244a;
    }

    public final float b() {
        return this.f14245b;
    }

    public /* synthetic */ c(float f10, float f11, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }
}
