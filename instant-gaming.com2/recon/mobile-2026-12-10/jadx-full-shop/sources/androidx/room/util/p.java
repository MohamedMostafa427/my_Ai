package androidx.room.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a(((o.a) obj).f4799a, ((o.a) obj2).f4799a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a(((o.d) obj).f4812a, ((o.d) obj2).f4812a);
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
        kotlin.jvm.internal.j.f(current, "current");
        if (kotlin.jvm.internal.j.a(current, str)) {
            return true;
        }
        if (!a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        kotlin.jvm.internal.j.e(strSubstring, "substring(...)");
        return kotlin.jvm.internal.j.a(kotlin.text.f.M0(strSubstring).toString(), str);
    }

    public static final boolean c(o.a aVar, Object obj) {
        kotlin.jvm.internal.j.f(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof o.a)) {
            return false;
        }
        o.a aVar2 = (o.a) obj;
        if (aVar.a() != aVar2.a() || !kotlin.jvm.internal.j.a(aVar.f4799a, aVar2.f4799a) || aVar.f4801c != aVar2.f4801c) {
            return false;
        }
        String str = aVar.f4803e;
        String str2 = aVar2.f4803e;
        if (aVar.f4804f == 1 && aVar2.f4804f == 2 && str != null && !b(str, str2)) {
            return false;
        }
        if (aVar.f4804f == 2 && aVar2.f4804f == 1 && str2 != null && !b(str2, str)) {
            return false;
        }
        int i10 = aVar.f4804f;
        return (i10 == 0 || i10 != aVar2.f4804f || (str == null ? str2 == null : b(str, str2))) && aVar.f4805g == aVar2.f4805g;
    }

    public static final boolean d(o.c cVar, Object obj) {
        kotlin.jvm.internal.j.f(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof o.c)) {
            return false;
        }
        o.c cVar2 = (o.c) obj;
        if (kotlin.jvm.internal.j.a(cVar.f4806a, cVar2.f4806a) && kotlin.jvm.internal.j.a(cVar.f4807b, cVar2.f4807b) && kotlin.jvm.internal.j.a(cVar.f4808c, cVar2.f4808c) && kotlin.jvm.internal.j.a(cVar.f4809d, cVar2.f4809d)) {
            return kotlin.jvm.internal.j.a(cVar.f4810e, cVar2.f4810e);
        }
        return false;
    }

    public static final boolean e(o.d dVar, Object obj) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof o.d)) {
            return false;
        }
        o.d dVar2 = (o.d) obj;
        if (dVar.f4813b == dVar2.f4813b && kotlin.jvm.internal.j.a(dVar.f4814c, dVar2.f4814c) && kotlin.jvm.internal.j.a(dVar.f4815d, dVar2.f4815d)) {
            return kotlin.text.f.L(dVar.f4812a, "index_", false, 2, null) ? kotlin.text.f.L(dVar2.f4812a, "index_", false, 2, null) : kotlin.jvm.internal.j.a(dVar.f4812a, dVar2.f4812a);
        }
        return false;
    }

    public static final boolean f(o oVar, Object obj) {
        Set set;
        kotlin.jvm.internal.j.f(oVar, "<this>");
        if (oVar == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar2 = (o) obj;
        if (!kotlin.jvm.internal.j.a(oVar.f4794a, oVar2.f4794a) || !kotlin.jvm.internal.j.a(oVar.f4795b, oVar2.f4795b) || !kotlin.jvm.internal.j.a(oVar.f4796c, oVar2.f4796c)) {
            return false;
        }
        Set set2 = oVar.f4797d;
        if (set2 == null || (set = oVar2.f4797d) == null) {
            return true;
        }
        return kotlin.jvm.internal.j.a(set2, set);
    }

    public static final String g(Collection collection) {
        kotlin.jvm.internal.j.f(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return kotlin.text.f.j(kotlin.collections.k.U(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    public static final int h(o.a aVar) {
        kotlin.jvm.internal.j.f(aVar, "<this>");
        return (((((aVar.f4799a.hashCode() * 31) + aVar.f4805g) * 31) + (aVar.f4801c ? 1231 : 1237)) * 31) + aVar.f4802d;
    }

    public static final int i(o.c cVar) {
        kotlin.jvm.internal.j.f(cVar, "<this>");
        return (((((((cVar.f4806a.hashCode() * 31) + cVar.f4807b.hashCode()) * 31) + cVar.f4808c.hashCode()) * 31) + cVar.f4809d.hashCode()) * 31) + cVar.f4810e.hashCode();
    }

    public static final int j(o.d dVar) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
        return ((((((kotlin.text.f.L(dVar.f4812a, "index_", false, 2, null) ? -1184239155 : dVar.f4812a.hashCode()) * 31) + (dVar.f4813b ? 1 : 0)) * 31) + dVar.f4814c.hashCode()) * 31) + dVar.f4815d.hashCode();
    }

    public static final int k(o oVar) {
        kotlin.jvm.internal.j.f(oVar, "<this>");
        return (((oVar.f4794a.hashCode() * 31) + oVar.f4795b.hashCode()) * 31) + oVar.f4796c.hashCode();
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
        kotlin.jvm.internal.j.f(aVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Column {\n            |   name = '");
        sb.append(aVar.f4799a);
        sb.append("',\n            |   type = '");
        sb.append(aVar.f4800b);
        sb.append("',\n            |   affinity = '");
        sb.append(aVar.f4805g);
        sb.append("',\n            |   notNull = '");
        sb.append(aVar.f4801c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(aVar.f4802d);
        sb.append("',\n            |   defaultValue = '");
        String str = aVar.f4803e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String o(o.c cVar) {
        kotlin.jvm.internal.j.f(cVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(cVar.f4806a);
        sb.append("',\n            |   onDelete = '");
        sb.append(cVar.f4807b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(cVar.f4808c);
        sb.append("',\n            |   columnNames = {");
        m(kotlin.collections.k.f0(cVar.f4809d));
        z7.m mVar = z7.m.f18844a;
        sb.append(mVar);
        sb.append("\n            |   referenceColumnNames = {");
        l(kotlin.collections.k.f0(cVar.f4810e));
        sb.append(mVar);
        sb.append("\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String p(o.d dVar) {
        kotlin.jvm.internal.j.f(dVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Index {\n            |   name = '");
        sb.append(dVar.f4812a);
        sb.append("',\n            |   unique = '");
        sb.append(dVar.f4813b);
        sb.append("',\n            |   columns = {");
        m(dVar.f4814c);
        z7.m mVar = z7.m.f18844a;
        sb.append(mVar);
        sb.append("\n            |   orders = {");
        l(dVar.f4815d);
        sb.append(mVar);
        sb.append("\n            |}\n        ");
        return kotlin.text.f.j(kotlin.text.f.p(sb.toString(), null, 1, null), null, 1, null);
    }

    public static final String q(o oVar) {
        List listL;
        kotlin.jvm.internal.j.f(oVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |TableInfo {\n            |    name = '");
        sb.append(oVar.f4794a);
        sb.append("',\n            |    columns = {");
        sb.append(g(kotlin.collections.k.g0(oVar.f4795b.values(), new a())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g(oVar.f4796c));
        sb.append("\n            |    indices = {");
        Set set = oVar.f4797d;
        if (set == null || (listL = kotlin.collections.k.g0(set, new b())) == null) {
            listL = kotlin.collections.k.l();
        }
        sb.append(g(listL));
        sb.append("\n            |}\n        ");
        return kotlin.text.f.p(sb.toString(), null, 1, null);
    }
}
