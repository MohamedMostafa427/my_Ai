package z3;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18778b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f18777a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f18779c = new HashMap();

    private e() {
    }

    public static final void a() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            f18777a.c();
            if (f18779c.isEmpty()) {
                return;
            }
            f18778b = true;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    private final String b(String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            for (String str2 : f18779c.keySet()) {
                HashSet hashSet = (HashSet) f18779c.get(str2);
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
                f18779c = new HashMap();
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
                        String string = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (string != null && (hashSetM = w0.m(jSONArray)) != null) {
                            f18779c.put(string, hashSetM);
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
            k.f(eventName, "eventName");
            return (!f18778b || (strB = f18777a.b(eventName)) == null) ? eventName : strB;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }
}
