package k1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14241b;

    public b(float f10, float f11) {
        this.f14240a = f10;
        this.f14241b = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(d c10, b this$0, float f10, float f11, float f12) {
        kotlin.jvm.internal.k.f(c10, "$c");
        kotlin.jvm.internal.k.f(this$0, "this$0");
        long jK = c10.k(f12);
        return Math.abs(y.j(y.a(p.g(jK) - this$0.f14240a, p.h(jK) - this$0.f14241b) - f10, y.h()) - f11);
    }

    @Override // k1.l
    public float a(d c10) {
        kotlin.jvm.internal.k.f(c10, "c");
        float fJ = y.j(y.a(c10.d() - this.f14240a, c10.e() - this.f14241b) - y.a(c10.b() - this.f14240a, c10.c() - this.f14241b), y.h());
        if (fJ > y.h() - 1.0E-4f) {
            return 0.0f;
        }
        return fJ;
    }

    @Override // k1.l
    public float b(final d c10, final float f10) {
        kotlin.jvm.internal.k.f(c10, "c");
        final float fA = y.a(c10.b() - this.f14240a, c10.c() - this.f14241b);
        return y.f(0.0f, 1.0f, 1.0E-5f, new i() { // from class: k1.a
            @Override // k1.i
            public final float a(float f11) {
                return b.d(c10, this, fA, f10, f11);
            }
        });
    }
}
