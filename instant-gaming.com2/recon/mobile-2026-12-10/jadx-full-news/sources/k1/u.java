package k1;

import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f14285e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f14288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f14289d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u(List features, float f10, float f11) {
        List listR;
        List listR2;
        d dVar;
        List listA;
        kotlin.jvm.internal.k.f(features, "features");
        this.f14286a = features;
        this.f14287b = f10;
        this.f14288c = f11;
        List listC = kotlin.collections.k.c();
        int i10 = 0;
        d dVar2 = null;
        if (features.size() <= 0 || ((g) features.get(0)).a().size() != 3) {
            listR = null;
            listR2 = null;
        } else {
            Pair pairM = ((d) ((g) features.get(0)).a().get(1)).m(0.5f);
            d dVar3 = (d) pairM.a();
            d dVar4 = (d) pairM.b();
            listR2 = kotlin.collections.k.r(((g) features.get(0)).a().get(0), dVar3);
            listR = kotlin.collections.k.r(dVar4, ((g) features.get(0)).a().get(2));
        }
        int size = features.size();
        if (size >= 0) {
            int i11 = 0;
            d dVar5 = null;
            while (true) {
                if (i11 == 0 && listR != null) {
                    listA = listR;
                } else if (i11 != this.f14286a.size()) {
                    listA = ((g) this.f14286a.get(i11)).a();
                } else if (listR2 == null) {
                    break;
                } else {
                    listA = listR2;
                }
                int size2 = listA.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    d dVar6 = (d) listA.get(i12);
                    if (!dVar6.p()) {
                        if (dVar5 != null) {
                            listC.add(dVar5);
                        }
                        if (dVar2 == null) {
                            dVar2 = dVar6;
                            dVar5 = dVar2;
                        } else {
                            dVar5 = dVar6;
                        }
                    } else if (dVar5 != null) {
                        dVar5.j()[6] = dVar6.d();
                        dVar5.j()[7] = dVar6.e();
                    }
                }
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
            dVar = dVar2;
            dVar2 = dVar5;
        } else {
            dVar = null;
        }
        if (dVar2 != null && dVar != null) {
            listC.add(e.a(dVar2.b(), dVar2.c(), dVar2.f(), dVar2.g(), dVar2.h(), dVar2.i(), dVar.b(), dVar.c()));
        }
        List listA2 = kotlin.collections.k.a(listC);
        this.f14289d = listA2;
        Object obj = listA2.get(listA2.size() - 1);
        int size3 = listA2.size();
        while (i10 < size3) {
            d dVar7 = (d) this.f14289d.get(i10);
            d dVar8 = (d) obj;
            if (Math.abs(dVar7.b() - dVar8.d()) > 1.0E-4f || Math.abs(dVar7.c() - dVar8.e()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i10++;
            obj = dVar7;
        }
    }

    public static /* synthetic */ float[] c(u uVar, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return uVar.b(fArr, z10);
    }

    public final float[] a(float[] bounds) {
        kotlin.jvm.internal.k.f(bounds, "bounds");
        return c(this, bounds, false, 2, null);
    }

    public final float[] b(float[] bounds, boolean z10) {
        kotlin.jvm.internal.k.f(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.f14289d.size();
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            ((d) this.f14289d.get(i10)).a(bounds, z10);
            fMin = Math.min(fMin, bounds[0]);
            fMin2 = Math.min(fMin2, bounds[1]);
            fMax = Math.max(fMax, bounds[2]);
            fMax2 = Math.max(fMax2, bounds[3]);
        }
        bounds[0] = fMin;
        bounds[1] = fMin2;
        bounds[2] = fMax;
        bounds[3] = fMax2;
        return bounds;
    }

    public final float[] d(float[] bounds) {
        kotlin.jvm.internal.k.f(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.f14289d.size();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) this.f14289d.get(i10);
            float fE = y.e(dVar.b() - this.f14287b, dVar.c() - this.f14288c);
            long jK = dVar.k(0.5f);
            fMax = Math.max(fMax, Math.max(fE, y.e(p.g(jK) - this.f14287b, p.h(jK) - this.f14288c)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        float f10 = this.f14287b;
        bounds[0] = f10 - fSqrt;
        float f11 = this.f14288c;
        bounds[1] = f11 - fSqrt;
        bounds[2] = f10 + fSqrt;
        bounds[3] = f11 + fSqrt;
        return bounds;
    }

    public final float e() {
        return this.f14287b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return kotlin.jvm.internal.k.a(this.f14286a, ((u) obj).f14286a);
        }
        return false;
    }

    public final float f() {
        return this.f14288c;
    }

    public final List g() {
        return this.f14286a;
    }

    public final u h(q f10) {
        kotlin.jvm.internal.k.f(f10, "f");
        long jM = p.m(androidx.collection.g.b(this.f14287b, this.f14288c), f10);
        List listC = kotlin.collections.k.c();
        int size = this.f14286a.size();
        for (int i10 = 0; i10 < size; i10++) {
            listC.add(((g) this.f14286a.get(i10)).b(f10));
        }
        return new u(kotlin.collections.k.a(listC), p.g(jM), p.h(jM));
    }

    public int hashCode() {
        return this.f14286a.hashCode();
    }

    public String toString() {
        return "[RoundedPolygon. Cubics = " + kotlin.collections.k.U(this.f14289d, null, null, null, 0, null, null, 63, null) + " || Features = " + kotlin.collections.k.U(this.f14286a, null, null, null, 0, null, null, 63, null) + " || Center = (" + this.f14287b + ", " + this.f14288c + ")]";
    }
}
