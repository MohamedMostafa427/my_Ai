package z3;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18781b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f18780a = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet f18782c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f18783d = new HashMap();

    private f() {
    }

    public static final void a() {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            f18780a.b();
            if (f18782c.isEmpty() && f18783d.isEmpty()) {
                f18781b = false;
            } else {
                f18781b = true;
            }
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void b() {
        HashSet hashSetM;
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            try {
                f18782c = new HashSet();
                f18783d = new HashMap();
                JSONArray jSONArrayV = sVarV.v();
                if (jSONArrayV == null || jSONArrayV.length() == 0) {
                    return;
                }
                int length = jSONArrayV.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayV.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String sensitiveParamsScope = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (jSONArray != null && (hashSetM = w0.m(jSONArray)) != null) {
                            if (sensitiveParamsScope.equals("_MTSDK_Default_")) {
                                f18782c = hashSetM;
                            } else {
                                Map map = f18783d;
                                k.e(sensitiveParamsScope, "sensitiveParamsScope");
                                map.put(sensitiveParamsScope, hashSetM);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void c(Bundle bundle, String eventName) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            k.f(eventName, "eventName");
            if (f18781b && bundle != null) {
                if (!f18782c.isEmpty() || f18783d.containsKey(eventName)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        HashSet hashSet = (HashSet) f18783d.get(eventName);
                        ArrayList arrayList = new ArrayList(bundle.keySet());
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            String key = (String) obj;
                            f fVar = f18780a;
                            k.e(key, "key");
                            if (fVar.d(key, hashSet)) {
                                bundle.remove(key);
                                jSONArray.put(key);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (jSONArray.length() > 0) {
                        bundle.putString("_filteredKey", jSONArray.toString());
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final boolean d(String str, HashSet hashSet) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            if (f18782c.contains(str)) {
                return true;
            }
            return (hashSet == null || hashSet.isEmpty() || !hashSet.contains(str)) ? false : true;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
