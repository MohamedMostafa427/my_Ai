package k1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f14265d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f14266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f14267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14268c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a(u p10, u p11) {
            Pair pairA;
            Pair pairA2;
            kotlin.jvm.internal.k.f(p10, "p1");
            kotlin.jvm.internal.k.f(p11, "p2");
            k.a aVar = k.f14256i;
            k kVarA = aVar.a(new b(p10.e(), p10.f()), p10);
            k kVarA2 = aVar.a(new b(p11.e(), p11.f()), p11);
            f fVarC = h.c(kVarA.m(), kVarA2.m());
            float fA = fVarC.a(0.0f);
            String unused = n.f14269a;
            k kVarJ = kVarA2.j(fA);
            ArrayList arrayList = new ArrayList();
            k.b bVar = (k.b) kotlin.collections.k.P(kVarA, 0);
            k.b bVar2 = (k.b) kotlin.collections.k.P(kVarJ, 0);
            int i10 = 1;
            int i11 = 1;
            while (bVar != null && bVar2 != null) {
                float fC = i10 == kVarA.size() ? 1.0f : bVar.c();
                float fB = i11 == kVarJ.size() ? 1.0f : fVarC.b(y.j(bVar2.c() + fA, 1.0f));
                float fMin = Math.min(fC, fB);
                String unused2 = n.f14269a;
                float f10 = 1.0E-6f + fMin;
                if (fC > f10) {
                    String unused3 = n.f14269a;
                    pairA = bVar.a(fMin);
                } else {
                    pairA = z7.g.a(bVar, kotlin.collections.k.P(kVarA, i10));
                    i10++;
                }
                k.b bVar3 = (k.b) pairA.a();
                bVar = (k.b) pairA.b();
                if (fB > f10) {
                    String unused4 = n.f14269a;
                    pairA2 = bVar2.a(y.j(fVarC.a(fMin) - fA, 1.0f));
                } else {
                    pairA2 = z7.g.a(bVar2, kotlin.collections.k.P(kVarJ, i11));
                    i11++;
                }
                k.b bVar4 = (k.b) pairA2.a();
                bVar2 = (k.b) pairA2.b();
                String unused5 = n.f14269a;
                arrayList.add(z7.g.a(bVar3.b(), bVar4.b()));
            }
            if (bVar == null && bVar2 == null) {
                return arrayList;
            }
            throw new IllegalArgumentException("Expected both Polygon's Cubic to be fully matched");
        }

        private a() {
        }
    }

    public m(u start, u end) {
        kotlin.jvm.internal.k.f(start, "start");
        kotlin.jvm.internal.k.f(end, "end");
        this.f14266a = start;
        this.f14267b = end;
        this.f14268c = f14265d.a(start, end);
    }

    public final List a(float f10) {
        List listC = kotlin.collections.k.c();
        int size = this.f14268c.size();
        d dVar = null;
        d dVar2 = null;
        int i10 = 0;
        while (i10 < size) {
            float[] fArr = new float[8];
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = y.i(((d) ((Pair) this.f14268c.get(i10)).c()).j()[i11], ((d) ((Pair) this.f14268c.get(i10)).d()).j()[i11], f10);
            }
            d dVar3 = new d(fArr);
            if (dVar2 == null) {
                dVar2 = dVar3;
            }
            if (dVar != null) {
                listC.add(dVar);
            }
            i10++;
            dVar = dVar3;
        }
        if (dVar != null && dVar2 != null) {
            listC.add(e.a(dVar.b(), dVar.c(), dVar.f(), dVar.g(), dVar.h(), dVar.i(), dVar2.b(), dVar2.c()));
        }
        return kotlin.collections.k.a(listC);
    }
}
