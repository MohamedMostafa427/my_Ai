package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5585b = new LinkedHashMap();

    @Override // androidx.work.impl.z
    public y b(n2.z id) {
        kotlin.jvm.internal.j.f(id, "id");
        Map map = this.f5585b;
        Object yVar = map.get(id);
        if (yVar == null) {
            yVar = new y(id);
            map.put(id, yVar);
        }
        return (y) yVar;
    }

    @Override // androidx.work.impl.z
    public y c(n2.z id) {
        kotlin.jvm.internal.j.f(id, "id");
        return (y) this.f5585b.remove(id);
    }

    @Override // androidx.work.impl.z
    public boolean e(n2.z id) {
        kotlin.jvm.internal.j.f(id, "id");
        return this.f5585b.containsKey(id);
    }

    @Override // androidx.work.impl.z
    public List remove(String workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        Map map = this.f5585b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (kotlin.jvm.internal.j.a(((n2.z) entry.getKey()).b(), workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f5585b.remove((n2.z) it.next());
        }
        return kotlin.collections.k.k0(linkedHashMap.values());
    }
}
