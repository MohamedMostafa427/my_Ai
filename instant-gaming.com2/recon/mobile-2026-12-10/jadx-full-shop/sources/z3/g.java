package z3;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18801b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f18800a = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f18802c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f18803d = new HashMap();

    private g() {
    }

    private final void a(JSONArray jSONArray) {
        if (m4.a.c(this) || jSONArray == null) {
            return;
        }
        try {
            if (f18801b) {
                return;
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String key = jSONObject.getString("key");
                if (key != null && key.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            boolean z10 = jSONArray2.getJSONObject(i11).getBoolean("require_exact_match");
                            HashSet hashSetF = f(jSONArray2.getJSONObject(i11).getJSONArray("potential_matches"));
                            if (z10) {
                                Map map = f18803d;
                                j.e(key, "key");
                                HashSet hashSet = (HashSet) f18803d.get(key);
                                if (hashSet != null) {
                                    hashSet.addAll(hashSetF);
                                    hashSetF = hashSet;
                                }
                                map.put(key, hashSetF);
                            } else {
                                Map map2 = f18802c;
                                j.e(key, "key");
                                HashSet hashSet2 = (HashSet) f18802c.get(key);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(hashSetF);
                                    hashSetF = hashSet2;
                                }
                                map2.put(key, hashSetF);
                            }
                        }
                    } catch (Exception unused) {
                        f18803d.remove(key);
                        f18802c.remove(key);
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void b() {
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            if (f18801b) {
                return;
            }
            f18800a.e();
            f18801b = (f18802c.isEmpty() && f18803d.isEmpty()) ? false : true;
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }

    private final boolean c(String str, Set set) {
        if (!m4.a.c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str2.toLowerCase(locale);
                    j.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase2 = str.toLowerCase(locale);
                    j.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (j.a(lowerCase, lowerCase2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
        return false;
    }

    private final boolean d(String str, Set set) {
        if (!m4.a.c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (new Regex((String) it.next()).c(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
        return false;
    }

    private final void e() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            a(sVarV.t());
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final HashSet f(JSONArray jSONArray) {
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                HashSet hashSetM = y0.m(jSONArray);
                return hashSetM == null ? new HashSet() : hashSetM;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final void g(Bundle bundle) {
        int i10;
        if (m4.a.c(g.class)) {
            return;
        }
        try {
            if (f18801b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    i10 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String key = it.next();
                    String strValueOf = String.valueOf(bundle.get(key));
                    boolean z10 = f18802c.get(key) != null;
                    i10 = f18803d.get(key) != null ? 1 : 0;
                    if (z10 || i10 != 0) {
                        g gVar = f18800a;
                        boolean zD = gVar.d(strValueOf, (Set) f18802c.get(key));
                        boolean zC = gVar.c(strValueOf, (Set) f18803d.get(key));
                        if (!zD && !zC) {
                            j.e(key, "key");
                            arrayList.add(key);
                        }
                    }
                }
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    bundle.remove((String) obj);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, g.class);
        }
    }
}
