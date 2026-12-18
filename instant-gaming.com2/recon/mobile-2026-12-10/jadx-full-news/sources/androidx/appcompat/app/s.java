package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class s {
    private static l0.i a(l0.i iVar, l0.i iVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < iVar.f() + iVar2.f()) {
            Locale localeC = i10 < iVar.f() ? iVar.c(i10) : iVar2.c(i10 - iVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i10++;
        }
        return l0.i.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static l0.i b(l0.i iVar, l0.i iVar2) {
        return (iVar == null || iVar.e()) ? l0.i.d() : a(iVar, iVar2);
    }
}
