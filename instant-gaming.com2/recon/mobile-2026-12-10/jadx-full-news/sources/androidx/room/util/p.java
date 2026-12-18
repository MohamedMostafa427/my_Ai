package androidx.room.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a(((o.a) obj).f4804a, ((o.a) obj2).f4804a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a(((o.d) obj).f4817a, ((o.d) obj2).f4817a);
        }
    }

    private static final boolean a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            int i13 = i12 + 1;
            if (i12 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i11++;
            } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                return false;
            }
            i10++;
            i12 = i13;
        }
        return i11 == 0;
    }

    public static final boolean b(String current, String str) {
        kotlin.jvm.internal.k.f(current, "current");
        if (kotlin.jvm.internal.k.a(current, str)) {
            return true;
        }
        if (!a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        kotlin.jvm.internal.k.e(strSubstring, "substring(...)");
        return kotlin.jvm.internal.k.a(kotlin.text.f.M0(strSubstring).toString(), str);
    }

    public static final boolean c(o.a aVar, Object obj) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof o.a)) {
            return false;
        }
        o.a aVar2 = (o.a) obj;
        if (aVar.a() != aVar2.a() || !kotlin.jvm.internal.k.a(aVar.f4804a, aVar2.f4804a) || aVar.f4806c != aVar2.f4806c) {
            return false;
        }
        String str = aVar.f4808e;
        String str2 = aVar2.f4808e;
        if (aVar.f4809f == 1 && aVar2.f4809f == 2 && str != null && !b(str, str2)) {
            return false;
        }
        if (aVar.f4809f == 2 && aVar2.f4809f == 1 && str2 != null && !b(str2, str)) {
            return false;
        }
        int i10 = aVar.f4809f;
        return (i10 == 0 || i10 != aVar2.f4809f || (str == null ? str2 == null : b(str, str2))) && aVar.f4810g == aVar2.f4810g;
    }

    public static final boolean d(o.c cVar, Object obj) {
        kotlin.jvm.internal.k.f(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof o.c)) {
            return false;
        }
        o.c cVar2 = (o.c) obj;
        if (kotlin.jvm.internal.k.a(cVar.f4811a, cVar2.f4811a) && kotlin.jvm.internal.k.a(cVar.f4812b, cVar2.f4812b) && kotlin.jvm.internal.k.a(cVar.f4813c, cVar2.f4813c) && kotlin.jvm.internal.k.a(cVar.f4814d, cVar2.f4814d)) {
            return kotlin.jvm.internal.k.a(cVar.f4815e, cVar2.f4815e);
        }
        return false;
    }

    public static final boolean e(o.d dVar, Object obj) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof o.d)) {
            return false;
        }
        o.d dVar2 = (o.d) obj;
        if (dVar.f4818b == dVar2.f4818b && kotlin.jvm.internal.k.a(dVar.f4819c, dVar2.f4819c) && kotlin.jvm.internal.k.a(dVar.f4820d, dVar2.f4820d)) {
            return kotlin.text.f.L(dVar.f4817a, "index_", false, 2, null) ? kotlin.text.f.L(dVar2.f4817a, "index_", false, 2, null) : kotlin.jvm.internal.k.a(dVar.f4817a, dVar2.f4817a);
        }
        return false;
    }

    public static final boolean f(o oVar, Object obj) {
        Set set;
        kotlin.jvm.internal.k.f(oVar, "<this>");
        if (oVar == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar2 = (o) obj;
        if (!kotlin.jvm.internal.k.a(oVar.f4799a, oVar2.f4799a) || !kotlin.jvm.internal.k.a(oVar.f4800b, oVar2.f4800b) || !kotlin.jvm.internal.k.a(oVar.f4801c, oVar2.f4801c)) {
            return false;
        }
        Set set2 = oVar.f4802d;
        if (set2 == null || (set = oVar2.f4802d) == null) {
            return true;
        }
        return kotlin.jvm.internal.k.a(set2, set);
    }

    public static final String g(Collection collection) {
        kotlin.jvm.internal.k.f(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return kotlin.text.f.j(kotlin.collections.k.U(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    public static final int h(o.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        return (((((aVar.f4804a.hashCode() * 31) + aVar.f4810g) * 31) + (aVar.f4806c ? 1231 : 1237)) * 31) + aVar.f4807d;
    }

    public static final int i(o.c cVar) {
        kotlin.jvm.internal.k.f(cVar, "<this>");
        return (((((((cVar.f4811a.hashCode() * 31) + cVar.f4812b.hashCode()) * 31) + cVar.f4813c.hashCode()) * 31) + cVar.f4814d.hashCode()) * 31) + cVar.f4815e.hashCode();
    }

    public static final int j(o.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        return ((((((kotlin.text.f.L(dVar.f4817a, "index_", false, 2, null) ? -1184239155 : dVar.f4817a.hashCode()) * 31) + (dVar.f4818b ? 1 : 0)) * 31) + dVar.f4819c.hashCode()) * 31) + dVar.f4820d.hashCode();
    }

    public static final int k(o oVar) {
        kotlin.jvm.internal.k.f(oVar, "<this>");
        return (((oVar.f4799a.hashCode() * 31) + oVar.f4800b.hashCode()) * 31) + oVar.f4801c.hashCode();
    }

    private static final void l(Collection collection) {
        kotlin.text.f.j(kotlin.collections.k.U(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        kotlin.text.f.j(" }", null, 1, null);
    }

    private static final void m(Collection collection) {
        kotlin.text.f.j(kotlin.collections.k.U(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        kotlin.text.f.j("},", null, 1, null);
    }

    public static final String n(o.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Column {\n            |   name = '");
        sb.append(aVar.f4804a);
        sb.append("',\n            |   type = '");
        sb.append(aVar.f4805b);
        sb.append("',\n            |   affinity = '");
        sb.append(aVar.f4810g);
        sb.append("',\n            |   notNull = '");
        sb.append(aVar.f4806c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(aVar.f4807d);
        sb.append("',\n            |   defaultValue = '");
        String str = aVar.f4808e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String o(o.c cVar) {
        kotlin.jvm.internal.k.f(cVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(cVar.f4811a);
        sb.append("',\n            |   onDelete = '");
        sb.append(cVar.f4812b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(cVar.f4813c);
        sb.append("',\n            |   columnNames = {");
        m(kotlin.collections.k.f0(cVar.f4814d));
        z7.m mVar = z7.m.f18828a;
        sb.append(mVar);
        sb.append("\n            |   referenceColumnNames = {");
        l(kotlin.collections.k.f0(cVar.f4815e));
        sb.append(mVar);
        sb.append("\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String p(o.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Index {\n            |   name = '");
        sb.append(dVar.f4817a);
        sb.append("',\n            |   unique = '");
        sb.append(dVar.f4818b);
        sb.append("',\n            |   columns = {");
        m(dVar.f4819c);
        z7.m mVar = z7.m.f18828a;
        sb.append(mVar);
        sb.append("\n            |   orders = {");
        l(dVar.f4820d);
        sb.append(mVar);
        sb.append("\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String q(o oVar) {
        List listL;
        kotlin.jvm.internal.k.f(oVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |TableInfo {\n            |    name = '");
        sb.append(oVar.f4799a);
        sb.append("',\n            |    columns = {");
        sb.append(g(kotlin.collections.k.g0(oVar.f4800b.values(), new a())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g(oVar.f4801c));
        sb.append("\n            |    indices = {");
        Set set = oVar.f4802d;
        if (set == null || (listL = kotlin.collections.k.g0(set, new b())) == null) {
            listL = kotlin.collections.k.l();
        }
        sb.append(g(listL));
        sb.append("\n            |}\n        ");
        return kotlin.text.f.p(sb.toString(), null, 1, null);
    }
}
