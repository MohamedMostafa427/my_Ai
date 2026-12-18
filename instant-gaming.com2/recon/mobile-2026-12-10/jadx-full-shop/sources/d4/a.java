package d4;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f13034b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13033a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13035c = a.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f13036d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f13037e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0159a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f13039b;

        public C0159a(String eventName, Map restrictiveParams) {
            j.f(eventName, "eventName");
            j.f(restrictiveParams, "restrictiveParams");
            this.f13038a = eventName;
            this.f13039b = restrictiveParams;
        }

        public final String a() {
            return this.f13038a;
        }

        public final Map b() {
            return this.f13039b;
        }

        public final void c(Map map) {
            j.f(map, "<set-?>");
            this.f13039b = map;
        }
    }

    private a() {
    }

    public static final void a() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f13034b = true;
            f13033a.c();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final String b(String str, String str2) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(f13036d);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                C0159a c0159a = (C0159a) obj;
                if (j.a(str, c0159a.a())) {
                    for (String str3 : c0159a.b().keySet()) {
                        if (j.a(str2, str3)) {
                            return (String) c0159a.b().get(str3);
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
            f13036d.clear();
            f13037e.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                j.e(key, "key");
                C0159a c0159a = new C0159a(key, new HashMap());
                if (jSONObjectOptJSONObject != null) {
                    c0159a.c(y0.p(jSONObjectOptJSONObject));
                    f13036d.add(c0159a);
                }
                if (jSONObject2.has("process_event_name")) {
                    f13037e.add(c0159a.a());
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
            return f13037e.contains(str);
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
            j.f(eventName, "eventName");
            return (f13034b && f13033a.d(eventName)) ? "_removed_" : eventName;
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
            j.f(parameters, "parameters");
            j.f(eventName, "eventName");
            if (f13034b) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList(parameters.keySet());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    String str = (String) obj;
                    String strB = f13033a.b(eventName, str);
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
