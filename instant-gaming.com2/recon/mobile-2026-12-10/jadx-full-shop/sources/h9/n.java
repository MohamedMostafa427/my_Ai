package h9;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f9.d[] f13619a = new f9.d[0];

    public static final Set a(f9.d dVar) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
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
        return (list == null || (dVarArr = (f9.d[]) list.toArray(new f9.d[0])) == null) ? f13619a : dVarArr;
    }
}
