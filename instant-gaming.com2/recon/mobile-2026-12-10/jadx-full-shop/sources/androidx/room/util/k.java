package androidx.room.util;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class k {
    public static final int a(z1.d dVar, String name) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
        kotlin.jvm.internal.j.f(name, "name");
        int columnCount = dVar.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (kotlin.jvm.internal.j.a(name, dVar.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    public static final int b(z1.d stmt, String name) {
        kotlin.jvm.internal.j.f(stmt, "stmt");
        kotlin.jvm.internal.j.f(name, "name");
        return j.a(stmt, name);
    }

    public static final int c(z1.d stmt, String name) {
        kotlin.jvm.internal.j.f(stmt, "stmt");
        kotlin.jvm.internal.j.f(name, "name");
        int iA = j.a(stmt, name);
        if (iA >= 0) {
            return iA;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(stmt.getColumnName(i10));
        }
        throw new IllegalArgumentException("Column '" + name + "' does not exist. Available columns: [" + kotlin.collections.k.U(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }
}
