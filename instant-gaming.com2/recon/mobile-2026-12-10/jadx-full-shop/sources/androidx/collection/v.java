package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1400a = new Object();

    public static final Object c(u uVar, int i10) {
        Object obj;
        kotlin.jvm.internal.j.f(uVar, "<this>");
        int iA = u.a.a(uVar.f1397c, uVar.f1399h, i10);
        if (iA < 0 || (obj = uVar.f1398e[iA]) == f1400a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(u uVar) {
        int i10 = uVar.f1399h;
        int[] iArr = uVar.f1397c;
        Object[] objArr = uVar.f1398e;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f1400a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        uVar.f1396a = false;
        uVar.f1399h = i11;
    }
}
