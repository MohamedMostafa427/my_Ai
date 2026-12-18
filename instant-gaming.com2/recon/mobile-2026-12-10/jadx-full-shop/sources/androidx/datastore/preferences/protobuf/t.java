package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class t implements s {
    t() {
    }

    static q.b d(Object obj, long j10) {
        return (q.b) y0.z(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.s
    public void a(Object obj, Object obj2, long j10) {
        q.b bVarD = d(obj, j10);
        q.b bVarD2 = d(obj2, j10);
        int size = bVarD.size();
        int size2 = bVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!bVarD.d()) {
                bVarD = bVarD.a(size2 + size);
            }
            bVarD.addAll(bVarD2);
        }
        if (size > 0) {
            bVarD2 = bVarD;
        }
        y0.O(obj, j10, bVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.s
    public void b(Object obj, long j10) {
        d(obj, j10).b();
    }

    @Override // androidx.datastore.preferences.protobuf.s
    public List c(Object obj, long j10) {
        q.b bVarD = d(obj, j10);
        if (bVarD.d()) {
            return bVarD;
        }
        int size = bVarD.size();
        q.b bVarA = bVarD.a(size == 0 ? 10 : size * 2);
        y0.O(obj, j10, bVarA);
        return bVarA;
    }
}
