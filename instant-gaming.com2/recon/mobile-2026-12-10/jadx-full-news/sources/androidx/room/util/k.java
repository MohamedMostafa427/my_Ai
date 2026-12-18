package androidx.room.util;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class k {
    public static final int a(z1.d dVar, String name) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(name, "name");
        int columnCount = dVar.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (kotlin.jvm.internal.k.a(name, dVar.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    public static final int b(z1.d stmt, String name) {
        kotlin.jvm.internal.k.f(stmt, "stmt");
        kotlin.jvm.internal.k.f(name, "name");
        return j.a(stmt, name);
    }

    public static final int c(z1.d stmt, String name) {
        kotlin.jvm.internal.k.f(stmt, "stmt");
        kotlin.jvm.internal.k.f(name, "name");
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
