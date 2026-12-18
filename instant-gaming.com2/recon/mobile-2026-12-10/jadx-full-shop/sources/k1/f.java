package k1;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14265c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f14266d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.o f14267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.o f14268b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        f14266d = new f(pairA, z7.g.a(fValueOf2, fValueOf2));
    }

    public f(Pair... mappings) {
        kotlin.jvm.internal.j.f(mappings, "mappings");
        this.f14267a = new androidx.collection.o(mappings.length);
        this.f14268b = new androidx.collection.o(mappings.length);
        int length = mappings.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f14267a.h(((Number) mappings[i10].c()).floatValue());
            this.f14268b.h(((Number) mappings[i10].d()).floatValue());
        }
        j.c(this.f14267a);
        j.c(this.f14268b);
    }

    public final float a(float f10) {
        return j.a(this.f14267a, this.f14268b, f10);
    }

    public final float b(float f10) {
        return j.a(this.f14268b, this.f14267a, f10);
    }
}
