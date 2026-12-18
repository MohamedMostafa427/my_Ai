package com.google.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class g0 implements f0 {
    g0() {
    }

    private static int i(int i10, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        e0 e0Var = (e0) obj2;
        int iA = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iA += e0Var.a(i10, entry.getKey(), entry.getValue());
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

    @Override // com.google.protobuf.f0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.f0
    public Object b(Object obj) {
        ((MapFieldLite) obj).m();
        return obj;
    }

    @Override // com.google.protobuf.f0
    public e0.a c(Object obj) {
        return ((e0) obj).c();
    }

    @Override // com.google.protobuf.f0
    public Map d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.protobuf.f0
    public Object e(Object obj) {
        return MapFieldLite.h().o();
    }

    @Override // com.google.protobuf.f0
    public int f(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // com.google.protobuf.f0
    public boolean g(Object obj) {
        return !((MapFieldLite) obj).l();
    }

    @Override // com.google.protobuf.f0
    public Map h(Object obj) {
        return (MapFieldLite) obj;
    }
}
