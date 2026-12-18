package e4;

import android.app.Activity;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.z;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f13108a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f13109b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f13110c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f13111d = new LinkedHashSet();

    private e() {
    }

    public static final synchronized void b() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            z.w().execute(new Runnable() { // from class: e4.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.c();
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f13109b;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            f13108a.d();
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    private final void d() {
        String strY;
        if (m4.a.c(this)) {
            return;
        }
        try {
            s sVarV = FetchedAppSettingsManager.v(z.n(), false);
            if (sVarV != null && (strY = sVarV.y()) != null) {
                g(strY);
                if (f13110c.isEmpty() && f13111d.isEmpty()) {
                    return;
                }
                File fileL = ModelManager.l(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                if (fileL == null) {
                    return;
                }
                a.d(fileL);
                Activity activityO = a4.h.o();
                if (activityO != null) {
                    h(activityO);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public static final boolean e(String event) {
        if (m4.a.c(e.class)) {
            return false;
        }
        try {
            kotlin.jvm.internal.j.f(event, "event");
            return f13111d.contains(event);
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return false;
        }
    }

    public static final boolean f(String event) {
        if (m4.a.c(e.class)) {
            return false;
        }
        try {
            kotlin.jvm.internal.j.f(event, "event");
            return f13110c.contains(event);
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return false;
        }
    }

    public static final void h(Activity activity) {
        if (m4.a.c(e.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(activity, "activity");
            try {
                if (!f13109b.get() || !a.f() || (f13110c.isEmpty() && f13111d.isEmpty())) {
                    g.f13113h.b(activity);
                    return;
                }
                g.f13113h.a(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, e.class);
        }
    }

    public final void g(String rawSuggestedEventSetting) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(rawSuggestedEventSetting, "rawSuggestedEventSetting");
            try {
                JSONObject jSONObject = new JSONObject(rawSuggestedEventSetting);
                if (jSONObject.has("production_events")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        Set set = f13110c;
                        String string = jSONArray.getString(i10);
                        kotlin.jvm.internal.j.e(string, "jsonArray.getString(i)");
                        set.add(string);
                    }
                }
                if (jSONObject.has("eligible_for_prediction_events")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                    int length2 = jSONArray2.length();
                    for (int i11 = 0; i11 < length2; i11++) {
                        Set set2 = f13111d;
                        String string2 = jSONArray2.getString(i11);
                        kotlin.jvm.internal.j.e(string2, "jsonArray.getString(i)");
                        set2.add(string2);
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
