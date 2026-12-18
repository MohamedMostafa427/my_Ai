package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class y implements x {
    y() {
    }

    private static int i(int i10, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        w wVar = (w) obj2;
        int iA = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iA += wVar.a(i10, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static MapFieldLite j(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteO = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteO.l()) {
                mapFieldLiteO = mapFieldLiteO.o();
            }
            mapFieldLiteO.n(mapFieldLite);
        }
        return mapFieldLiteO;
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public Object b(Object obj) {
        ((MapFieldLite) obj).m();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public w.a c(Object obj) {
        return ((w) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public Map d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public Object e(Object obj) {
        return MapFieldLite.h().o();
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public int f(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public boolean g(Object obj) {
        return !((MapFieldLite) obj).l();
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public Map h(Object obj) {
        return (MapFieldLite) obj;
    }
}
