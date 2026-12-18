package h9;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f9.d[] f13602a = new f9.d[0];

    public static final Set a(f9.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        if (dVar instanceof c) {
            return ((c) dVar).b();
        }
        HashSet hashSet = new HashSet(dVar.f());
        int iF = dVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            hashSet.add(dVar.g(i10));
        }
        return hashSet;
    }

    public static final f9.d[] b(List list) {
        f9.d[] dVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (dVarArr = (f9.d[]) list.toArray(new f9.d[0])) == null) ? f13602a : dVarArr;
    }
}
