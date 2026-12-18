package v3;

import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17696b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17695a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f17697c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f17698d = new HashSet();

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0255a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f17700b;

        public C0255a(String eventName, List deprecateParams) {
            k.f(eventName, "eventName");
            k.f(deprecateParams, "deprecateParams");
            this.f17699a = eventName;
            this.f17700b = deprecateParams;
        }

        public final List a() {
            return this.f17700b;
        }

        public final String b() {
            return this.f17699a;
        }

        public final void c(List list) {
            k.f(list, "<set-?>");
            this.f17700b = list;
        }
    }

    private a() {
    }

    public static final void a() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f17696b = true;
            f17695a.b();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final synchronized void b() {
        try {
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
                    f17697c.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                        if (jSONObject2 != null) {
                            if (jSONObject2.optBoolean("is_deprecated_event")) {
                                Set set = f17698d;
                                k.e(key, "key");
                                set.add(key);
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                                k.e(key, "key");
                                C0255a c0255a = new C0255a(key, new ArrayList());
                                if (jSONArrayOptJSONArray != null) {
                                    c0255a.c(w0.n(jSONArrayOptJSONArray));
                                }
                                f17697c.add(c0255a);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final void c(Map parameters, String eventName) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(parameters, "parameters");
            k.f(eventName, "eventName");
            if (f17696b) {
                ArrayList arrayList = new ArrayList(parameters.keySet());
                ArrayList arrayList2 = new ArrayList(f17697c);
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    C0255a c0255a = (C0255a) obj;
                    if (k.a(c0255a.b(), eventName)) {
                        int size2 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList.get(i11);
                            i11++;
                            String str = (String) obj2;
                            if (c0255a.a().contains(str)) {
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
            k.f(events, "events");
            if (f17696b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f17698d.contains(((AppEvent) it.next()).f())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
