package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends y {
    public static Map h() {
        EmptyMap emptyMap = EmptyMap.f14949a;
        kotlin.jvm.internal.j.d(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static Object i(Map map, Object obj) {
        kotlin.jvm.internal.j.f(map, "<this>");
        return x.a(map, obj);
    }

    public static HashMap j(Pair... pairs) {
        kotlin.jvm.internal.j.f(pairs, "pairs");
        HashMap map = new HashMap(y.e(pairs.length));
        o(map, pairs);
        return map;
    }

    public static Map k(Pair... pairs) {
        kotlin.jvm.internal.j.f(pairs, "pairs");
        return pairs.length > 0 ? s(pairs, new LinkedHashMap(y.e(pairs.length))) : h();
    }

    public static final Map l(Map map) {
        kotlin.jvm.internal.j.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : y.g(map);
        }
        return h();
    }

    public static Map m(Map map, Pair pair) {
        kotlin.jvm.internal.j.f(map, "<this>");
        kotlin.jvm.internal.j.f(pair, "pair");
        if (map.isEmpty()) {
            return y.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.c(), pair.d());
        return linkedHashMap;
    }

    public static final void n(Map map, Iterable pairs) {
        kotlin.jvm.internal.j.f(map, "<this>");
        kotlin.jvm.internal.j.f(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.a(), pair.b());
        }
    }

    public static final void o(Map map, Pair[] pairs) {
        kotlin.jvm.internal.j.f(map, "<this>");
        kotlin.jvm.internal.j.f(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.a(), pair.b());
        }
    }

    public static Map p(Iterable iterable) {
        kotlin.jvm.internal.j.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return l(q(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return q(iterable, new LinkedHashMap(y.e(collection.size())));
        }
        return y.f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map q(Iterable iterable, Map destination) {
        kotlin.jvm.internal.j.f(iterable, "<this>");
        kotlin.jvm.internal.j.f(destination, "destination");
        n(destination, iterable);
        return destination;
    }

    public static Map r(Map map) {
        kotlin.jvm.internal.j.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? t(map) : y.g(map);
        }
        return h();
    }

    public static final Map s(Pair[] pairArr, Map destination) {
        kotlin.jvm.internal.j.f(pairArr, "<this>");
        kotlin.jvm.internal.j.f(destination, "destination");
        o(destination, pairArr);
        return destination;
    }

    public static Map t(Map map) {
        kotlin.jvm.internal.j.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
