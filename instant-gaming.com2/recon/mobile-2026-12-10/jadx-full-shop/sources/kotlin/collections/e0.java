package kotlin.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 extends d0 {
    public static Set e() {
        return EmptySet.f14950a;
    }

    public static HashSet f(Object... elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        return (HashSet) i.Q(elements, new HashSet(y.e(elements.length)));
    }

    public static Set g(Object... elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        return (Set) i.Q(elements, new LinkedHashSet(y.e(elements.length)));
    }

    public static final Set h(Set set) {
        kotlin.jvm.internal.j.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : d0.d(set.iterator().next());
        }
        return e();
    }

    public static Set i(Object... elements) {
        kotlin.jvm.internal.j.f(elements, "elements");
        return i.U(elements);
    }
}
