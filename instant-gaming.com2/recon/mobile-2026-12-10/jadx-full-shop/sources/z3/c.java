package z3;

import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.r;
import com.facebook.z;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.List;
import java.util.Map;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f18786a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f18788c;

    private c() {
    }

    public static final void a() {
        if (m4.a.c(c.class)) {
            return;
        }
        try {
            f18787b = true;
            f18788c = r.d("FBSDKFeatureIntegritySample", z.n(), false);
        } catch (Throwable th) {
            m4.a.b(th, c.class);
        }
    }

    private final String b(String str) {
        String str2;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            String[] strArrQ = ModelManager.q(ModelManager.Task.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            return (strArrQ == null || (str2 = strArrQ[0]) == null) ? DevicePublicKeyStringDef.NONE : str2;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final void c(Map parameters) {
        if (m4.a.c(c.class)) {
            return;
        }
        try {
            j.f(parameters, "parameters");
            if (!f18787b || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> listK0 = k.k0(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : listK0) {
                    Object obj = parameters.get(str);
                    if (obj == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str2 = (String) obj;
                    c cVar = f18786a;
                    if (cVar.d(str) || cVar.d(str2)) {
                        parameters.remove(str);
                        if (!f18788c) {
                            str2 = "";
                        }
                        jSONObject.put(str, str2);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    j.e(string, "restrictiveParamJson.toString()");
                    parameters.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, c.class);
        }
    }

    private final boolean d(String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return !j.a(DevicePublicKeyStringDef.NONE, b(str));
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
