package e4;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f13104c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13102a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f13103b = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f13105d = new AtomicBoolean(false);

    private b() {
    }

    public static final void a(String pathID, String predictedEvent) {
        if (m4.a.c(b.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(pathID, "pathID");
            kotlin.jvm.internal.j.f(predictedEvent, "predictedEvent");
            if (!f13105d.get()) {
                f13102a.c();
            }
            Map map = f13103b;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = f13104c;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.j.u("shardPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", y0.n0(w.r(map))).apply();
        } catch (Throwable th) {
            m4.a.b(th, b.class);
        }
    }

    public static final String b(View view, String text) {
        if (m4.a.c(b.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(text, "text");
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
            return y0.I0(jSONObject.toString());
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
            AtomicBoolean atomicBoolean = f13105d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            kotlin.jvm.internal.j.e(sharedPreferences, "getApplicationContext()\n…RE, Context.MODE_PRIVATE)");
            f13104c = sharedPreferences;
            Map map = f13103b;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.j.u("shardPreferences");
                sharedPreferences = null;
            }
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(y0.j0(str));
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
            kotlin.jvm.internal.j.f(pathID, "pathID");
            Map map = f13103b;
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
