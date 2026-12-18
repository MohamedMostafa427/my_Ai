package k1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14252a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f14254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f14255d;

        public /* synthetic */ a(List list, long j10, long j11, boolean z10, kotlin.jvm.internal.f fVar) {
            this(list, j10, j11, z10);
        }

        @Override // k1.g
        public g b(q f10) {
            kotlin.jvm.internal.k.f(f10, "f");
            List listC = kotlin.collections.k.c();
            int size = a().size();
            for (int i10 = 0; i10 < size; i10++) {
                listC.add(((d) a().get(i10)).n(f10));
            }
            return new a(kotlin.collections.k.a(listC), p.m(this.f14253b, f10), p.m(this.f14254c, f10), this.f14255d, null);
        }

        public final boolean c() {
            return this.f14255d;
        }

        public String toString() {
            return "Corner: vertex=" + ((Object) androidx.collection.g.f(this.f14253b)) + ", center=" + ((Object) androidx.collection.g.f(this.f14254c)) + ", convex=" + this.f14255d;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(List cubics, long j10, long j11, boolean z10) {
            super(cubics);
            kotlin.jvm.internal.k.f(cubics, "cubics");
            this.f14253b = j10;
            this.f14254c = j11;
            this.f14255d = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List cubics) {
            super(cubics);
            kotlin.jvm.internal.k.f(cubics, "cubics");
        }

        @Override // k1.g
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(q f10) {
            kotlin.jvm.internal.k.f(f10, "f");
            List listC = kotlin.collections.k.c();
            int size = a().size();
            for (int i10 = 0; i10 < size; i10++) {
                listC.add(((d) a().get(i10)).n(f10));
            }
            return new b(kotlin.collections.k.a(listC));
        }

        public String toString() {
            return "Edge";
        }
    }

    public g(List cubics) {
        kotlin.jvm.internal.k.f(cubics, "cubics");
        this.f14252a = cubics;
    }

    public final List a() {
        return this.f14252a;
    }

    public abstract g b(q qVar);
}
