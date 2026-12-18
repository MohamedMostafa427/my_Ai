package h9;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    public static final int a(f9.d dVar, f9.d[] typeParams) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(typeParams, "typeParams");
        int iHashCode = (dVar.a().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableA = f9.e.a(dVar);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strA = ((f9.d) it.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i12 = iHashCode2 * 31;
            f9.f fVarE = ((f9.d) it2.next()).e();
            iHashCode2 = i12 + (fVarE != null ? fVarE.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }
}
