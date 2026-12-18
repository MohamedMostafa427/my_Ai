package d8;

import java.util.Comparator;
import kotlin.jvm.internal.k;
import m8.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static int a(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int b(Object obj, Object obj2, l... selectors) {
        k.f(selectors, "selectors");
        if (selectors.length > 0) {
            return c(obj, obj2, selectors);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final int c(Object obj, Object obj2, l[] lVarArr) {
        for (l lVar : lVarArr) {
            int iA = a((Comparable) lVar.invoke(obj), (Comparable) lVar.invoke(obj2));
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }

    public static Comparator d() {
        e eVar = e.f13050a;
        k.d(eVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return eVar;
    }
}
