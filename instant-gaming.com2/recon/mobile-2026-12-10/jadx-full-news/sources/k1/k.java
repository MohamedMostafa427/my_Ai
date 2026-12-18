package k1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.collections.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f14256i = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f14257c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14258e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f14259h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final k a(l measurer, u polygon) {
            List listE;
            kotlin.jvm.internal.k.f(measurer, "measurer");
            kotlin.jvm.internal.k.f(polygon, "polygon");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = polygon.g().size();
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = (g) polygon.g().get(i10);
                int size2 = gVar.a().size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if ((gVar instanceof g.a) && i11 == gVar.a().size() / 2) {
                        arrayList2.add(z7.g.a(gVar, Integer.valueOf(arrayList.size())));
                    }
                    arrayList.add(gVar.a().get(i11));
                }
            }
            Float fValueOf = Float.valueOf(0.0f);
            int iW = kotlin.collections.k.w(arrayList, 9);
            if (iW == 0) {
                listE = kotlin.collections.k.e(fValueOf);
            } else {
                ArrayList arrayList3 = new ArrayList(iW + 1);
                arrayList3.add(fValueOf);
                int size3 = arrayList.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    float fFloatValue = fValueOf.floatValue();
                    float fA = measurer.a((d) obj);
                    if (fA < 0.0f) {
                        throw new IllegalArgumentException("Measured cubic is expected to be greater or equal to zero");
                    }
                    z7.m mVar = z7.m.f18828a;
                    fValueOf = Float.valueOf(fFloatValue + fA);
                    arrayList3.add(fValueOf);
                }
                listE = arrayList3;
            }
            float fFloatValue2 = ((Number) kotlin.collections.k.W(listE)).floatValue();
            androidx.collection.o oVar = new androidx.collection.o(listE.size());
            int size4 = listE.size();
            for (int i13 = 0; i13 < size4; i13++) {
                oVar.h(((Number) listE.get(i13)).floatValue() / fFloatValue2);
            }
            String unused = r.f14270a;
            List listC = kotlin.collections.k.c();
            int size5 = arrayList2.size();
            for (int i14 = 0; i14 < size5; i14++) {
                int iIntValue = ((Number) ((Pair) arrayList2.get(i14)).d()).intValue();
                listC.add(new s((oVar.b(iIntValue) + oVar.b(iIntValue + 1)) / 2, (g) ((Pair) arrayList2.get(i14)).c()));
            }
            return new k(measurer, kotlin.collections.k.a(listC), arrayList, oVar, null);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f14260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f14261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f14262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f14263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f14264e;

        public b(k kVar, d cubic, float f10, float f11) {
            kotlin.jvm.internal.k.f(cubic, "cubic");
            this.f14264e = kVar;
            this.f14260a = cubic;
            if (f11 < f10) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.f14261b = kVar.f14257c.a(cubic);
            this.f14262c = f10;
            this.f14263d = f11;
        }

        public static /* synthetic */ void f(b bVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = bVar.f14262c;
            }
            if ((i10 & 2) != 0) {
                f11 = bVar.f14263d;
            }
            bVar.e(f10, f11);
        }

        public final Pair a(float f10) {
            float f11 = r8.g.f(f10, this.f14262c, this.f14263d);
            float f12 = this.f14263d;
            float f13 = this.f14262c;
            float fB = this.f14264e.f14257c.b(this.f14260a, ((f11 - f13) / (f12 - f13)) * this.f14261b);
            if (0.0f > fB || fB > 1.0f) {
                throw new IllegalArgumentException("Cubic cut point is expected to be between 0 and 1");
            }
            String unused = r.f14270a;
            Pair pairM = this.f14260a.m(fB);
            return z7.g.a(new b(this.f14264e, (d) pairM.a(), this.f14262c, f11), new b(this.f14264e, (d) pairM.b(), f11, this.f14263d));
        }

        public final d b() {
            return this.f14260a;
        }

        public final float c() {
            return this.f14263d;
        }

        public final float d() {
            return this.f14262c;
        }

        public final void e(float f10, float f11) {
            if (f11 < f10) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.f14262c = f10;
            this.f14263d = f11;
        }

        public String toString() {
            return "MeasuredCubic(outlineProgress=[" + this.f14262c + " .. " + this.f14263d + "], size=" + this.f14261b + ", cubic=" + this.f14260a + ')';
        }
    }

    public /* synthetic */ k(l lVar, List list, List list2, androidx.collection.h hVar, kotlin.jvm.internal.f fVar) {
        this(lVar, list, list2, hVar);
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof b) {
            return i((b) obj);
        }
        return false;
    }

    @Override // kotlin.collections.a
    public int f() {
        return this.f14258e.size();
    }

    public /* bridge */ boolean i(b bVar) {
        return super.contains(bVar);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof b) {
            return p((b) obj);
        }
        return -1;
    }

    public final k j(float f10) {
        float fJ;
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException("Cutting point is expected to be between 0 and 1");
        }
        if (f10 < 1.0E-4f) {
            return this;
        }
        Iterator it = this.f14258e.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            b bVar = (b) it.next();
            float fD = bVar.d();
            if (f10 <= bVar.c() && fD <= f10) {
                break;
            }
            i10++;
        }
        Pair pairA = ((b) this.f14258e.get(i10)).a(f10);
        b bVar2 = (b) pairA.a();
        b bVar3 = (b) pairA.b();
        String unused = r.f14270a;
        List listR = kotlin.collections.k.r(bVar3.b());
        int size = this.f14258e.size();
        for (int i11 = 1; i11 < size; i11++) {
            List list = this.f14258e;
            listR.add(((b) list.get((i11 + i10) % list.size())).b());
        }
        listR.add(bVar2.b());
        androidx.collection.o oVar = new androidx.collection.o(this.f14258e.size() + 2);
        int size2 = this.f14258e.size() + 2;
        for (int i12 = 0; i12 < size2; i12++) {
            if (i12 == 0) {
                fJ = 0.0f;
            } else if (i12 == this.f14258e.size() + 1) {
                fJ = 1.0f;
            } else {
                fJ = y.j(((b) this.f14258e.get(((i10 + i12) - 1) % this.f14258e.size())).c() - f10, 1.0f);
            }
            oVar.h(fJ);
        }
        List listC = kotlin.collections.k.c();
        int size3 = this.f14259h.size();
        for (int i13 = 0; i13 < size3; i13++) {
            listC.add(new s(y.j(((s) this.f14259h.get(i13)).b() - f10, 1.0f), ((s) this.f14259h.get(i13)).a()));
        }
        return new k(this.f14257c, kotlin.collections.k.a(listC), listR, oVar);
    }

    @Override // kotlin.collections.b, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b get(int i10) {
        return (b) this.f14258e.get(i10);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof b) {
            return q((b) obj);
        }
        return -1;
    }

    public final List m() {
        return this.f14259h;
    }

    public /* bridge */ int p(b bVar) {
        return super.indexOf(bVar);
    }

    public /* bridge */ int q(b bVar) {
        return super.lastIndexOf(bVar);
    }

    private k(l lVar, List list, List list2, androidx.collection.h hVar) {
        if (hVar.c() != list2.size() + 1) {
            throw new IllegalArgumentException("Outline progress size is expected to be the cubics size + 1");
        }
        if (hVar.a() != 0.0f) {
            throw new IllegalArgumentException("First outline progress value is expected to be zero");
        }
        if (hVar.g() != 1.0f) {
            throw new IllegalArgumentException("Last outline progress value is expected to be one");
        }
        this.f14257c = lVar;
        this.f14259h = list;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i10 = 0;
        float fB = 0.0f;
        while (i10 < size) {
            int i11 = i10 + 1;
            if (hVar.b(i11) - hVar.b(i10) > 1.0E-4f) {
                arrayList.add(new b(this, (d) list2.get(i10), fB, hVar.b(i11)));
                fB = hVar.b(i11);
            }
            i10 = i11;
        }
        b.f((b) arrayList.get(kotlin.collections.k.n(arrayList)), 0.0f, 1.0f, 1, null);
        this.f14258e = arrayList;
    }
}
