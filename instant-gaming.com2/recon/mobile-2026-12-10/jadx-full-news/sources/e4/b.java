package e4;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.w;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f13087c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13085a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f13086b = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f13088d = new AtomicBoolean(false);

    private b() {
    }

    public static final void a(String pathID, String predictedEvent) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            k.f(pathID, "pathID");
            k.f(predictedEvent, "predictedEvent");
            if (!f13088d.get()) {
                f13085a.c();
            }
            Map map = f13086b;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = f13087c;
            if (sharedPreferences == null) {
                k.u("shardPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", w0.n0(w.r(map))).apply();
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final String b(View view, String text) {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            k.f(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = u3.d.j(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            return w0.I0(jSONObject.toString());
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }

    private final void c() {
        String str = "";
        if (m4.a.c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f13088d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            k.e(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            f13087c = sharedPreferences;
            Map map = f13086b;
            if (sharedPreferences == null) {
                k.u("shardPreferences");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(w0.j0(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final String d(String pathID) {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            k.f(pathID, "pathID");
            Map map = f13086b;
            if (map.containsKey(pathID)) {
                return (String) map.get(pathID);
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, b.class);
            return null;
        }
    }
}
