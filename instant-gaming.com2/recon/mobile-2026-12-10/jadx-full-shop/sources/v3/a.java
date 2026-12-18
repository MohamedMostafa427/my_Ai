package v3;

import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17711b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17710a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f17712c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f17713d = new HashSet();

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0256a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f17715b;

        public C0256a(String eventName, List deprecateParams) {
            j.f(eventName, "eventName");
            j.f(deprecateParams, "deprecateParams");
            this.f17714a = eventName;
            this.f17715b = deprecateParams;
        }

        public final List a() {
            return this.f17715b;
        }

        public final String b() {
            return this.f17714a;
        }

        public final void c(List list) {
            j.f(list, "<set-?>");
            this.f17715b = list;
        }
    }

    private a() {
    }

    public static final void a() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f17711b = true;
            f17710a.b();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final synchronized void b() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            String strS = sVarV.s();
            if (strS != null && strS.length() > 0) {
                JSONObject jSONObject = new JSONObject(strS);
                f17712c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2.optBoolean("is_deprecated_event")) {
                        Set set = f17713d;
                        j.e(key, "key");
                        set.add(key);
                    } else {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                        j.e(key, "key");
                        C0256a c0256a = new C0256a(key, new ArrayList());
                        if (jSONArrayOptJSONArray != null) {
                            c0256a.c(y0.n(jSONArrayOptJSONArray));
                        }
                        f17712c.add(c0256a);
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final void c(Map parameters, String eventName) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(parameters, "parameters");
            j.f(eventName, "eventName");
            if (f17711b) {
                ArrayList arrayList = new ArrayList(parameters.keySet());
                ArrayList arrayList2 = new ArrayList(f17712c);
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    C0256a c0256a = (C0256a) obj;
                    if (j.a(c0256a.b(), eventName)) {
                        int size2 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList.get(i11);
                            i11++;
                            String str = (String) obj2;
                            if (c0256a.a().contains(str)) {
                                parameters.remove(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void d(List events) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(events, "events");
            if (f17711b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f17713d.contains(((AppEvent) it.next()).f())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
