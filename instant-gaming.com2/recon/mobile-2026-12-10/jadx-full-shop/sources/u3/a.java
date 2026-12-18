package u3;

import com.facebook.appevents.codeless.internal.PathComponent;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0252a f17613e = new C0252a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f17616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17617d;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0252a {
        public /* synthetic */ C0252a(f fVar) {
            this();
        }

        private C0252a() {
        }
    }

    public a(JSONObject component) throws JSONException {
        j.f(component, "component");
        String string = component.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        j.e(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f17614a = string;
        String strOptString = component.optString("value");
        j.e(strOptString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f17615b = strOptString;
        String strOptString2 = component.optString("path_type", "absolute");
        j.e(strOptString2, "component.optString(Cons…tants.PATH_TYPE_ABSOLUTE)");
        this.f17617d = strOptString2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = component.optJSONArray("path");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i10);
                j.e(jSONObject, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new PathComponent(jSONObject));
            }
        }
        this.f17616c = arrayList;
    }

    public final String a() {
        return this.f17614a;
    }

    public final List b() {
        return this.f17616c;
    }

    public final String c() {
        return this.f17617d;
    }

    public final String d() {
        return this.f17615b;
    }
}
