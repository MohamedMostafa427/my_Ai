package u3;

import com.facebook.appevents.codeless.internal.PathComponent;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0251a f17598e = new C0251a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f17601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17602d;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0251a {
        public /* synthetic */ C0251a(f fVar) {
            this();
        }

        private C0251a() {
        }
    }

    public a(JSONObject component) throws JSONException {
        k.f(component, "component");
        String string = component.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        k.e(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f17599a = string;
        String strOptString = component.optString("value");
        k.e(strOptString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f17600b = strOptString;
        String strOptString2 = component.optString("path_type", "absolute");
        k.e(strOptString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.f17602d = strOptString2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = component.optJSONArray("path");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                k.e(jSONObject, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new PathComponent(jSONObject));
            }
        }
        this.f17601c = arrayList;
    }

    public final String a() {
        return this.f17599a;
    }

    public final List b() {
        return this.f17601c;
    }

    public final String c() {
        return this.f17602d;
    }

    public final String d() {
        return this.f17600b;
    }
}
