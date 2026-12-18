package s3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17282d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f17283e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f17286c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final void a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
                if (jSONObjectOptJSONObject != null) {
                    String k10 = jSONObjectOptJSONObject.optString("k");
                    String v10 = jSONObjectOptJSONObject.optString("v");
                    k.e(k10, "k");
                    if (k10.length() != 0) {
                        Set setA = d.a();
                        k.e(key, "key");
                        List listB0 = kotlin.text.f.B0(k10, new String[]{","}, false, 0, 6, null);
                        k.e(v10, "v");
                        setA.add(new d(key, listB0, v10, null));
                    }
                }
            }
        }

        public final Set b() {
            HashSet hashSet = new HashSet();
            Iterator it = d.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((d) it.next()).c());
            }
            return hashSet;
        }

        public final Set c() {
            return new HashSet(d.a());
        }

        public final void d(String rulesFromServer) {
            k.f(rulesFromServer, "rulesFromServer");
            try {
                d.a().clear();
                a(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        private a() {
        }
    }

    public /* synthetic */ d(String str, List list, String str2, kotlin.jvm.internal.f fVar) {
        this(str, list, str2);
    }

    public static final /* synthetic */ Set a() {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            return f17283e;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public final List b() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return new ArrayList(this.f17286c);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String c() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f17284a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String d() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f17285b;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private d(String str, List list, String str2) {
        this.f17284a = str;
        this.f17285b = str2;
        this.f17286c = list;
    }
}
