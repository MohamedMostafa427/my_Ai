package z3;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18794b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f18793a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f18795c = new HashMap();

    private e() {
    }

    public static final void a() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f18793a.c();
            if (f18795c.isEmpty()) {
                return;
            }
            f18794b = true;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    private final String b(String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            for (String str2 : f18795c.keySet()) {
                HashSet hashSet = (HashSet) f18795c.get(str2);
                if (hashSet != null && hashSet.contains(str)) {
                    return str2;
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void c() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            try {
                f18795c = new HashMap();
                JSONArray jSONArrayR = sVarV.r();
                if (jSONArrayR == null || jSONArrayR.length() == 0) {
                    return;
                }
                int length = jSONArrayR.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayR.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String redactedString = jSONObject.getString("key");
                        HashSet hashSetM = y0.m(jSONObject.getJSONArray("value"));
                        if (hashSetM != null) {
                            Map map = f18795c;
                            j.e(redactedString, "redactedString");
                            map.put(redactedString, hashSetM);
                        } else {
                            continue;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final String d(String eventName) {
        String strB;
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            j.f(eventName, "eventName");
            return (!f18794b || (strB = f18793a.b(eventName)) == null) ? eventName : strB;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }
}
