package kotlin.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 extends d0 {
    public static Set e() {
        return EmptySet.f14933a;
    }

    public static HashSet f(Object... elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        return (HashSet) i.Q(elements, new HashSet(y.e(elements.length)));
    }

    public static Set g(Object... elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        return (Set) i.Q(elements, new LinkedHashSet(y.e(elements.length)));
    }

    public static final Set h(Set set) {
        kotlin.jvm.internal.k.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : d0.d(set.iterator().next());
        }
        return e();
    }

    public static Set i(Object... elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        return i.U(elements);
    }
}
