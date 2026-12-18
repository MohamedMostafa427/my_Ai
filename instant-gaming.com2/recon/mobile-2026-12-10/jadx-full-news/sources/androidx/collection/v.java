package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1405a = new Object();

    public static final Object c(u uVar, int i10) {
        Object obj;
        kotlin.jvm.internal.k.f(uVar, "<this>");
        int iA = u.a.a(uVar.f1402c, uVar.f1404h, i10);
        if (iA < 0 || (obj = uVar.f1403e[iA]) == f1405a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(u uVar) {
        int i10 = uVar.f1404h;
        int[] iArr = uVar.f1402c;
        Object[] objArr = uVar.f1403e;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f1405a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        uVar.f1401a = false;
        uVar.f1404h = i11;
    }
}
