package u;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f17581a;

    public c(int i10, float f10) {
        this.f17581a = new LinkedHashMap(i10, f10, true);
    }

    public final Object a(Object key) {
        k.f(key, "key");
        return this.f17581a.get(key);
    }

    public final Set b() {
        Set setEntrySet = this.f17581a.entrySet();
        k.e(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f17581a.isEmpty();
    }

    public final Object d(Object key, Object value) {
        k.f(key, "key");
        k.f(value, "value");
        return this.f17581a.put(key, value);
    }

    public final Object e(Object key) {
        k.f(key, "key");
        return this.f17581a.remove(key);
    }
}
