package androidx.room.util;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.c0;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4796a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return d8.a.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    public static final int a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.k.e(upperCase, "toUpperCase(...)");
        if (kotlin.text.f.R(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (kotlin.text.f.R(upperCase, "CHAR", false, 2, null) || kotlin.text.f.R(upperCase, "CLOB", false, 2, null) || kotlin.text.f.R(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (kotlin.text.f.R(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (kotlin.text.f.R(upperCase, "REAL", false, 2, null) || kotlin.text.f.R(upperCase, "FLOA", false, 2, null) || kotlin.text.f.R(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    private static final Map b(z1.b bVar, String str) throws Exception {
        z1.d dVarE0 = bVar.E0("PRAGMA table_info(`" + str + "`)");
        try {
            if (!dVarE0.A0()) {
                Map mapH = w.h();
                k8.a.a(dVarE0, null);
                return mapH;
            }
            int iA = j.a(dVarE0, AppMeasurementSdk.ConditionalUserProperty.NAME);
            int iA2 = j.a(dVarE0, "type");
            int iA3 = j.a(dVarE0, "notnull");
            int iA4 = j.a(dVarE0, "pk");
            int iA5 = j.a(dVarE0, "dflt_value");
            Map mapC = w.c();
            do {
                String strB0 = dVarE0.b0(iA);
                mapC.put(strB0, new o.a(strB0, dVarE0.b0(iA2), dVarE0.getLong(iA3) != 0, (int) dVarE0.getLong(iA4), dVarE0.isNull(iA5) ? null : dVarE0.b0(iA5), 2));
            } while (dVarE0.A0());
            Map mapB = w.b(mapC);
            k8.a.a(dVarE0, null);
            return mapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private static final List c(z1.d dVar) {
        int iA = j.a(dVar, "id");
        int iA2 = j.a(dVar, "seq");
        int iA3 = j.a(dVar, Constants.MessagePayloadKeys.FROM);
        int iA4 = j.a(dVar, "to");
        List listC = kotlin.collections.k.c();
        while (dVar.A0()) {
            listC.add(new d((int) dVar.getLong(iA), (int) dVar.getLong(iA2), dVar.b0(iA3), dVar.b0(iA4)));
        }
        return kotlin.collections.k.f0(kotlin.collections.k.a(listC));
    }

    private static final Set d(z1.b bVar, String str) throws Exception {
        z1.d dVarE0 = bVar.E0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iA = j.a(dVarE0, "id");
            int iA2 = j.a(dVarE0, "seq");
            int iA3 = j.a(dVarE0, "table");
            int iA4 = j.a(dVarE0, "on_delete");
            int iA5 = j.a(dVarE0, "on_update");
            List listC = c(dVarE0);
            dVarE0.reset();
            Set setB = c0.b();
            while (dVarE0.A0()) {
                if (dVarE0.getLong(iA2) == 0) {
                    int i10 = (int) dVarE0.getLong(iA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listC) {
                        if (((d) obj).c() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList3.get(i11);
                        i11++;
                        d dVar = (d) obj2;
                        arrayList.add(dVar.b());
                        arrayList2.add(dVar.d());
                    }
                    setB.add(new o.c(dVarE0.b0(iA3), dVarE0.b0(iA4), dVarE0.b0(iA5), arrayList, arrayList2));
                }
            }
            Set setA = c0.a(setB);
            k8.a.a(dVarE0, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private static final o.d e(z1.b bVar, String str, boolean z10) throws Exception {
        z1.d dVarE0 = bVar.E0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = j.a(dVarE0, "seqno");
            int iA2 = j.a(dVarE0, "cid");
            int iA3 = j.a(dVarE0, AppMeasurementSdk.ConditionalUserProperty.NAME);
            int iA4 = j.a(dVarE0, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (dVarE0.A0()) {
                    if (((int) dVarE0.getLong(iA2)) >= 0) {
                        int i10 = (int) dVarE0.getLong(iA);
                        String strB0 = dVarE0.b0(iA3);
                        String str2 = dVarE0.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), strB0);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List listG0 = kotlin.collections.k.g0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listG0, 10));
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listK0 = kotlin.collections.k.k0(arrayList);
                List listG1 = kotlin.collections.k.g0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(listG1, 10));
                Iterator it2 = listG1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                o.d dVar = new o.d(str, z10, listK0, kotlin.collections.k.k0(arrayList2));
                k8.a.a(dVarE0, null);
                return dVar;
            }
            k8.a.a(dVarE0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private static final Set f(z1.b bVar, String str) throws Exception {
        z1.d dVarE0 = bVar.E0("PRAGMA index_list(`" + str + "`)");
        try {
            int iA = j.a(dVarE0, AppMeasurementSdk.ConditionalUserProperty.NAME);
            int iA2 = j.a(dVarE0, "origin");
            int iA3 = j.a(dVarE0, "unique");
            if (iA != -1 && iA2 != -1 && iA3 != -1) {
                Set setB = c0.b();
                while (dVarE0.A0()) {
                    if (kotlin.jvm.internal.k.a("c", dVarE0.b0(iA2))) {
                        o.d dVarE = e(bVar, dVarE0.b0(iA), dVarE0.getLong(iA3) == 1);
                        if (dVarE == null) {
                            k8.a.a(dVarE0, null);
                            return null;
                        }
                        setB.add(dVarE);
                    }
                }
                Set setA = c0.a(setB);
                k8.a.a(dVarE0, null);
                return setA;
            }
            k8.a.a(dVarE0, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    public static final o g(z1.b connection, String tableName) {
        kotlin.jvm.internal.k.f(connection, "connection");
        kotlin.jvm.internal.k.f(tableName, "tableName");
        return new o(tableName, b(connection, tableName), d(connection, tableName), f(connection, tableName));
    }
}
