package androidx.work.impl.utils;

import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import n2.z1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {
    private static final void a(StringBuilder sb, int i10) {
        if (i10 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add("?");
        }
        sb.append(kotlin.collections.k.U(arrayList, ",", null, null, 0, null, null, 62, null));
    }

    public static final a2.f b(androidx.work.i0 i0Var) {
        kotlin.jvm.internal.k.f(i0Var, "<this>");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        String str = " AND";
        String str2 = " WHERE";
        if (!i0Var.b().isEmpty()) {
            List listB = i0Var.b();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(z1.k((WorkInfo.State) it.next())));
            }
            sb.append(" WHERE state IN (");
            a(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str2 = " AND";
        }
        if (!i0Var.a().isEmpty()) {
            List listA = i0Var.a();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.k.w(listA, 10));
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((UUID) it2.next()).toString());
            }
            sb.append(str2 + " id IN (");
            a(sb, i0Var.a().size());
            sb.append(")");
            arrayList.addAll(arrayList3);
            str2 = " AND";
        }
        if (i0Var.c().isEmpty()) {
            str = str2;
        } else {
            sb.append(str2 + " id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            a(sb, i0Var.c().size());
            sb.append("))");
            arrayList.addAll(i0Var.c());
        }
        if (!i0Var.d().isEmpty()) {
            sb.append(str + " id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            a(sb, i0Var.d().size());
            sb.append("))");
            arrayList.addAll(i0Var.d());
        }
        sb.append(";");
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "toString(...)");
        return new a2.a(string, arrayList.toArray(new Object[0]));
    }
}
