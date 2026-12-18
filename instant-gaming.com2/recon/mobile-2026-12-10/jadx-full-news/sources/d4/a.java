package d4;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f13017b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13016a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13018c = a.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f13019d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f13020e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0158a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f13022b;

        public C0158a(String eventName, Map restrictiveParams) {
            k.f(eventName, "eventName");
            k.f(restrictiveParams, "restrictiveParams");
            this.f13021a = eventName;
            this.f13022b = restrictiveParams;
        }

        public final String a() {
            return this.f13021a;
        }

        public final Map b() {
            return this.f13022b;
        }

        public final void c(Map map) {
            k.f(map, "<set-?>");
            this.f13022b = map;
        }
    }

    private a() {
    }

    public static final void a() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f13017b = true;
            f13016a.c();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final String b(String str, String str2) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(f13019d);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                C0158a c0158a = (C0158a) obj;
                if (c0158a != null && k.a(str, c0158a.a())) {
                    for (String str3 : c0158a.b().keySet()) {
                        if (k.a(str2, str3)) {
                            return (String) c0158a.b().get(str3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
        return null;
    }

    private final void c() {
        String strS;
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null || (strS = sVarV.s()) == null || strS.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strS);
            f13019d.clear();
            f13020e.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    k.e(key, "key");
                    C0158a c0158a = new C0158a(key, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        c0158a.c(w0.p(jSONObjectOptJSONObject));
                        f13019d.add(c0158a);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        f13020e.add(c0158a.a());
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final boolean d(String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return f13020e.contains(str);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final String e(String eventName) {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            k.f(eventName, "eventName");
            return (f13017b && f13016a.d(eventName)) ? "_removed_" : eventName;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public static final void f(Map parameters, String eventName) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(parameters, "parameters");
            k.f(eventName, "eventName");
            if (f13017b) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList(parameters.keySet());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    String str = (String) obj;
                    String strB = f13016a.b(eventName, str);
                    if (strB != null) {
                        map.put(str, strB);
                        parameters.remove(str);
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    parameters.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
