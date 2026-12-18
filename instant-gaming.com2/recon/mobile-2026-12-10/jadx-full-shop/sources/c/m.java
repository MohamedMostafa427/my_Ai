package c;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f6277a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Gson f6278b = new Gson();

    private m() {
    }

    private final int a(List list, List list2) {
        int iMax = Math.max(list.size(), list2.size());
        int i10 = 0;
        while (i10 < iMax) {
            int iIntValue = ((Number) ((i10 < 0 || i10 >= list.size()) ? 0 : list.get(i10))).intValue();
            int iIntValue2 = ((Number) ((i10 < 0 || i10 >= list2.size()) ? 0 : list2.get(i10))).intValue();
            if (iIntValue != iIntValue2) {
                return kotlin.jvm.internal.j.g(iIntValue, iIntValue2);
            }
            i10++;
        }
        return 0;
    }

    private final List b(String str) {
        String string;
        List listA0;
        if (str != null && (string = kotlin.text.f.M0(str).toString()) != null && (listA0 = kotlin.text.f.A0(string, new char[]{'.'}, false, 0, 6, null)) != null && !listA0.isEmpty()) {
            if (!listA0.isEmpty()) {
                Iterator it = listA0.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() == 0) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listA0, 10));
            Iterator it2 = listA0.iterator();
            while (it2.hasNext()) {
                Integer numQ = kotlin.text.f.q((String) it2.next());
                if (numQ == null) {
                    return null;
                }
                arrayList.add(numQ);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    private final Pair c(Map map, String str, String str2) {
        Object next;
        Pair pairA;
        String strL0;
        String strL1;
        if (map == null || map.isEmpty()) {
            return z7.g.a(null, null);
        }
        List<String> listO = kotlin.collections.k.o(str2, str, "en");
        ArrayList arrayList = new ArrayList();
        for (String str3 : listO) {
            if (str3 != null) {
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.j.e(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || (strL1 = kotlin.text.f.L0(lowerCase, '-', null, 2, null)) == null) {
                    strL0 = null;
                } else {
                    strL0 = kotlin.text.f.L0(strL1, '_', null, 2, null);
                }
            } else {
                strL0 = null;
            }
            if (strL0 != null) {
                arrayList.add(strL0);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str4 = (String) obj;
            i iVar = (i) map.get(str4);
            if (iVar != null) {
                return z7.g.a(iVar, str4);
            }
        }
        Iterator it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() == null);
        Map.Entry entry = (Map.Entry) next;
        return (entry == null || (pairA = z7.g.a(entry.getValue(), entry.getKey())) == null) ? z7.g.a(null, null) : pairA;
    }

    public static final l d(String str, String currentVersion, String str2) {
        h hVarA;
        k kVarA;
        m mVar;
        List listB;
        List listB2;
        String strA;
        String strB;
        kotlin.jvm.internal.j.f(currentVersion, "currentVersion");
        if (str == null || kotlin.text.f.d0(str)) {
            return null;
        }
        try {
            n nVar = (n) f6278b.fromJson(str, n.class);
            hVarA = nVar != null ? nVar.a() : null;
        } catch (Exception unused) {
        }
        if (hVarA == null) {
            return null;
        }
        Boolean boolC = hVarA.c();
        Boolean bool = Boolean.TRUE;
        if (!kotlin.jvm.internal.j.a(boolC, bool) || (kVarA = hVarA.a()) == null || (listB = (mVar = f6277a).b(currentVersion)) == null || (listB2 = mVar.b(kVarA.a())) == null) {
            return null;
        }
        List listB3 = mVar.b(kVarA.b());
        j jVarD = hVarA.d();
        boolean z10 = false;
        boolean z11 = (jVarD != null ? kotlin.jvm.internal.j.a(jVarD.b(), bool) : false) && listB3 != null && mVar.a(listB, listB3) < 0;
        if (!z11) {
            j jVarE = hVarA.e();
            if ((jVarE != null ? kotlin.jvm.internal.j.a(jVarE.b(), bool) : false) && mVar.a(listB, listB2) < 0) {
                z10 = true;
            }
        }
        if (!z11 && !z10) {
            return null;
        }
        j jVarD2 = z11 ? hVarA.d() : hVarA.e();
        if (jVarD2 == null) {
            return null;
        }
        Pair pairC = mVar.c(jVarD2.c(), hVarA.b(), str2);
        i iVar = (i) pairC.a();
        String str3 = (String) pairC.b();
        String strC = kVarA.c();
        return new l((iVar == null || (strB = iVar.b()) == null || kotlin.text.f.d0(strB)) ? null : strB, (iVar == null || (strA = iVar.a()) == null || kotlin.text.f.d0(strA)) ? null : strA, (strC == null || !kotlin.text.f.J(strC, "https://", true)) ? null : strC, jVarD2.a(), str3, z11);
    }
}
