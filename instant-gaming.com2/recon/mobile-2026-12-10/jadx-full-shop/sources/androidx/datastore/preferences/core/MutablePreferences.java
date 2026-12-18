package androidx.datastore.preferences.core;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.k;
import kotlin.collections.w;
import kotlin.jvm.internal.j;
import m8.l;
import r8.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class MutablePreferences extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3057b;

    public /* synthetic */ MutablePreferences(Map map, boolean z10, int i10, kotlin.jvm.internal.f fVar) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @Override // androidx.datastore.preferences.core.c
    public Map a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f3056a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.b(w.e(k.w(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                j.e(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.c(), pair.d());
        }
        return a.b(linkedHashMap);
    }

    @Override // androidx.datastore.preferences.core.c
    public boolean b(c.a key) {
        j.f(key, "key");
        return this.f3056a.containsKey(key);
    }

    @Override // androidx.datastore.preferences.core.c
    public Object c(c.a key) {
        j.f(key, "key");
        Object obj = this.f3056a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        j.e(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zA;
        if (!(obj instanceof MutablePreferences)) {
            return false;
        }
        MutablePreferences mutablePreferences = (MutablePreferences) obj;
        Map map = mutablePreferences.f3056a;
        if (map == this.f3056a) {
            return true;
        }
        if (map.size() != this.f3056a.size()) {
            return false;
        }
        Map map2 = mutablePreferences.f3056a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object obj2 = this.f3056a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zA = j.a(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zA = true;
                } else {
                    zA = false;
                }
            } else {
                zA = false;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        if (this.f3057b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void g() {
        this.f3057b.b(true);
    }

    public final void h(c.b... pairs) {
        j.f(pairs, "pairs");
        f();
        if (pairs.length <= 0) {
            return;
        }
        c.b bVar = pairs[0];
        throw null;
    }

    public int hashCode() {
        Iterator it = this.f3056a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final Object i(c.a key) {
        j.f(key, "key");
        f();
        return this.f3056a.remove(key);
    }

    public final void j(c.a key, Object obj) {
        j.f(key, "key");
        k(key, obj);
    }

    public final void k(c.a key, Object obj) {
        j.f(key, "key");
        f();
        if (obj == null) {
            i(key);
            return;
        }
        if (obj instanceof Set) {
            this.f3056a.put(key, a.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f3056a.put(key, obj);
            return;
        }
        Map map = this.f3056a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        j.e(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    public String toString() {
        return k.U(this.f3056a.entrySet(), ",\n", "{\n", "\n}", 0, null, new l() { // from class: androidx.datastore.preferences.core.MutablePreferences.toString.1
            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Map.Entry entry) {
                j.f(entry, "entry");
                Object value = entry.getValue();
                return "  " + ((c.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? kotlin.collections.e.M((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
            }
        }, 24, null);
    }

    public MutablePreferences(Map preferencesMap, boolean z10) {
        j.f(preferencesMap, "preferencesMap");
        this.f3056a = preferencesMap;
        this.f3057b = new b(z10);
    }
}
