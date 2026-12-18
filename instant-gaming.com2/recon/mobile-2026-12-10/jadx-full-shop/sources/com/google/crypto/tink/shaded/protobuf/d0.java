package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class d0 implements c0 {
    d0() {
    }

    private static int i(int i10, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        android.support.v4.media.a.a(obj2);
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        Iterator it = mapFieldLite.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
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

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public Object b(Object obj) {
        ((MapFieldLite) obj).m();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public b0.a c(Object obj) {
        android.support.v4.media.a.a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public Map d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public Object e(Object obj) {
        return MapFieldLite.h().o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public int f(int i10, Object obj, Object obj2) {
        return i(i10, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public boolean g(Object obj) {
        return !((MapFieldLite) obj).l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c0
    public Map h(Object obj) {
        return (MapFieldLite) obj;
    }
}
