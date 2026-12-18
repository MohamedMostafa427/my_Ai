package u;

import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f17596a;

    public c(int i10, float f10) {
        this.f17596a = new LinkedHashMap(i10, f10, true);
    }

    public final Object a(Object key) {
        j.f(key, "key");
        return this.f17596a.get(key);
    }

    public final Set b() {
        Set setEntrySet = this.f17596a.entrySet();
        j.e(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f17596a.isEmpty();
    }

    public final Object d(Object key, Object value) {
        j.f(key, "key");
        j.f(value, "value");
        return this.f17596a.put(key, value);
    }

    public final Object e(Object key) {
        j.f(key, "key");
        return this.f17596a.remove(key);
    }
}
