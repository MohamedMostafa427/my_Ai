package k1;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14248c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f14249d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.o f14250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.o f14251b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pairA = z7.g.a(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        f14249d = new f(pairA, z7.g.a(fValueOf2, fValueOf2));
    }

    public f(Pair... mappings) {
        kotlin.jvm.internal.k.f(mappings, "mappings");
        this.f14250a = new androidx.collection.o(mappings.length);
        this.f14251b = new androidx.collection.o(mappings.length);
        int length = mappings.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f14250a.h(((Number) mappings[i10].c()).floatValue());
            this.f14251b.h(((Number) mappings[i10].d()).floatValue());
        }
        j.c(this.f14250a);
        j.c(this.f14251b);
    }

    public final float a(float f10) {
        return j.a(this.f14250a, this.f14251b, f10);
    }

    public final float b(float f10) {
        return j.a(this.f14251b, this.f14250a, f10);
    }
}
