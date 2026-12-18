package t4;

import com.facebook.share.model.CameraEffectArguments;
import java.util.HashMap;
import kotlin.collections.w;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17478a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f17479b = w.j(z7.g.a(String.class, new C0248a()), z7.g.a(String[].class, new b()), z7.g.a(JSONArray.class, new c()));

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0248a implements d {
        C0248a() {
        }

        @Override // t4.a.d
        public void a(JSONObject json, String key, Object obj) throws JSONException {
            k.f(json, "json");
            k.f(key, "key");
            json.put(key, obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements d {
        b() {
        }

        @Override // t4.a.d
        public void a(JSONObject json, String key, Object obj) throws JSONException {
            k.f(json, "json");
            k.f(key, "key");
            JSONArray jSONArray = new JSONArray();
            k.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
            for (String str : (String[]) obj) {
                jSONArray.put(str);
            }
            json.put(key, jSONArray);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements d {
        c() {
        }

        @Override // t4.a.d
        public void a(JSONObject json, String key, Object obj) {
            k.f(json, "json");
            k.f(key, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface d {
        void a(JSONObject jSONObject, String str, Object obj);
    }

    private a() {
    }

    public static final JSONObject a(CameraEffectArguments cameraEffectArguments) {
        if (cameraEffectArguments == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : cameraEffectArguments.c()) {
            Object objB = cameraEffectArguments.b(str);
            if (objB != null) {
                d dVar = (d) f17479b.get(objB.getClass());
                if (dVar == null) {
                    throw new IllegalArgumentException("Unsupported type: " + objB.getClass());
                }
                dVar.a(jSONObject, str, objB);
            }
        }
        return jSONObject;
    }
}
