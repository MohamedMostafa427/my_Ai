package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5590b = new LinkedHashMap();

    @Override // androidx.work.impl.z
    public y b(n2.z id) {
        kotlin.jvm.internal.k.f(id, "id");
        Map map = this.f5590b;
        Object yVar = map.get(id);
        if (yVar == null) {
            yVar = new y(id);
            map.put(id, yVar);
        }
        return (y) yVar;
    }

    @Override // androidx.work.impl.z
    public y c(n2.z id) {
        kotlin.jvm.internal.k.f(id, "id");
        return (y) this.f5590b.remove(id);
    }

    @Override // androidx.work.impl.z
    public boolean e(n2.z id) {
        kotlin.jvm.internal.k.f(id, "id");
        return this.f5590b.containsKey(id);
    }

    @Override // androidx.work.impl.z
    public List remove(String workSpecId) {
        kotlin.jvm.internal.k.f(workSpecId, "workSpecId");
        Map map = this.f5590b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (kotlin.jvm.internal.k.a(((n2.z) entry.getKey()).b(), workSpecId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f5590b.remove((n2.z) it.next());
        }
        return kotlin.collections.k.k0(linkedHashMap.values());
    }
}
