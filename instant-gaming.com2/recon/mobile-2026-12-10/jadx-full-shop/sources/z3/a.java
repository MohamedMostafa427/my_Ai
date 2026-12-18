package z3;

import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.HashSet;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18781b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18780a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet f18782c = new HashSet();

    private a() {
    }

    public static final void a() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            if (f18781b) {
                return;
            }
            f18780a.b();
            f18781b = !f18782c.isEmpty();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    private final void b() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV == null) {
                return;
            }
            f18782c = c(sVarV.b());
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final HashSet c(JSONArray jSONArray) {
        try {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                HashSet hashSetM = y0.m(jSONArray);
                return hashSetM == null ? new HashSet() : hashSetM;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final void d(Bundle bundle) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            if (f18781b && bundle != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : f18782c) {
                    if (bundle.containsKey(str)) {
                        bundle.remove(str);
                        jSONArray.put(str);
                    }
                }
                if (jSONArray.length() > 0) {
                    bundle.putString("_bannedParams", jSONArray.toString());
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
