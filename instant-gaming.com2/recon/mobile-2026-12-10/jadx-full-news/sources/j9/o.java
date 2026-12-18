package j9;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.JsonException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k.a f14204a = new k.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k.a f14205b = new k.a();

    private static final Map b(f9.d dVar, i9.a aVar) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(aVar, dVar);
        j(dVar, aVar);
        int iF = dVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            List listH = dVar.h(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                if (obj instanceof i9.e) {
                    arrayList.add(obj);
                }
            }
            i9.e eVar = (i9.e) kotlin.collections.k.d0(arrayList);
            if (eVar != null && (strArrNames = eVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.k.e(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, dVar, lowerCase2, i10);
                }
            }
            if (zD) {
                lowerCase = dVar.g(i10).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.k.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, dVar, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? kotlin.collections.w.h() : linkedHashMap;
    }

    private static final void c(Map map, f9.d dVar, String str, int i10) {
        String str2 = kotlin.jvm.internal.k.a(dVar.e(), f9.f.b.f13407a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + dVar.g(i10) + " is already one of the names for " + str2 + ' ' + dVar.g(((Number) kotlin.collections.w.i(map, str)).intValue()) + " in " + dVar);
    }

    private static final boolean d(i9.a aVar, f9.d dVar) {
        return aVar.c().h() && kotlin.jvm.internal.k.a(dVar.e(), f9.f.b.f13407a);
    }

    public static final Map e(final i9.a aVar, final f9.d descriptor) {
        kotlin.jvm.internal.k.f(aVar, "<this>");
        kotlin.jvm.internal.k.f(descriptor, "descriptor");
        return (Map) i9.g.a(aVar).b(descriptor, f14204a, new m8.a() { // from class: j9.n
            @Override // m8.a
            public final Object invoke() {
                return o.f(descriptor, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(f9.d dVar, i9.a aVar) {
        return b(dVar, aVar);
    }

    public static final String g(f9.d dVar, i9.a json, int i10) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(json, "json");
        j(dVar, json);
        return dVar.g(i10);
    }

    public static final int h(f9.d dVar, i9.a json, String name) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(json, "json");
        kotlin.jvm.internal.k.f(name, "name");
        if (d(json, dVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.k.e(lowerCase, "toLowerCase(...)");
            return i(dVar, json, lowerCase);
        }
        j(dVar, json);
        int iD = dVar.d(name);
        return (iD == -3 && json.c().o()) ? i(dVar, json, name) : iD;
    }

    private static final int i(f9.d dVar, i9.a aVar, String str) {
        Integer num = (Integer) e(aVar, dVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final i9.f j(f9.d dVar, i9.a json) {
        kotlin.jvm.internal.k.f(dVar, "<this>");
        kotlin.jvm.internal.k.f(json, "json");
        if (kotlin.jvm.internal.k.a(dVar.e(), f9.g.a.f13408a)) {
            json.c().l();
        }
        return null;
    }
}
