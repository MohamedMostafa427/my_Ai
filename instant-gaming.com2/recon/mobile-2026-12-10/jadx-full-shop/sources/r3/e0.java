package r3;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.FeatureManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17112f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17113g = e0.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f17114h = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.facebook.internal.b f17115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f17117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17119e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public e0(com.facebook.internal.b attributionIdentifiers, String anonymousAppDeviceGUID) {
        kotlin.jvm.internal.j.f(attributionIdentifiers, "attributionIdentifiers");
        kotlin.jvm.internal.j.f(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.f17115a = attributionIdentifiers;
        this.f17116b = anonymousAppDeviceGUID;
        this.f17117c = new ArrayList();
        this.f17118d = new ArrayList();
    }

    private final com.facebook.internal.b c(Context context) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            com.facebook.internal.b bVarF = com.facebook.internal.b.f8063h.f(context);
            if (bVarF == null) {
                return this.f17115a;
            }
            return (bVarF.p() || !this.f17115a.p()) ? bVarF : this.f17115a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void g(GraphRequest graphRequest, Context context, int i10, JSONArray jSONArray, JSONArray jSONArray2, boolean z10) {
        JSONObject jSONObject;
        if (m4.a.c(this)) {
            return;
        }
        try {
            try {
                jSONObject = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, FeatureManager.g(FeatureManager.Feature.AndroidAdvertisingIDReliability) ? c(context) : this.f17115a, this.f17116b, z10, context);
                if (this.f17119e > 0) {
                    jSONObject.put("num_skipped_events", i10);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            graphRequest.E(jSONObject);
            Bundle bundleU = graphRequest.u();
            String string = jSONArray.toString();
            kotlin.jvm.internal.j.e(string, "events.toString()");
            bundleU.putString("custom_events", string);
            if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib5To7) || FeatureManager.g(FeatureManager.Feature.IapLoggingLib8Plus)) {
                bundleU.putString("operational_parameters", jSONArray2.toString());
            }
            graphRequest.H(string);
            graphRequest.G(bundleU);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final synchronized void a(AppEvent event) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(event, "event");
            if (this.f17117c.size() + this.f17118d.size() >= f17114h) {
                this.f17119e++;
            } else {
                this.f17117c.add(event);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final synchronized void b(boolean z10) {
        if (m4.a.c(this)) {
            return;
        }
        if (z10) {
            try {
                this.f17117c.addAll(this.f17118d);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        }
        this.f17118d.clear();
        this.f17119e = 0;
    }

    public final synchronized int d() {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            return this.f17117c.size();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    public final synchronized List e() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            List list = this.f17117c;
            this.f17117c = new ArrayList();
            return list;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final int f(GraphRequest request, Context applicationContext, boolean z10, boolean z11) {
        Throwable th;
        Throwable th2;
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            kotlin.jvm.internal.j.f(request, "request");
            kotlin.jvm.internal.j.f(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i10 = this.f17119e;
                        v3.a.d(this.f17117c);
                        this.f17118d.addAll(this.f17117c);
                        this.f17117c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (AppEvent appEvent : this.f17118d) {
                            try {
                                if (z10 || !appEvent.h()) {
                                    jSONArray.put(appEvent.e());
                                    jSONArray2.put(appEvent.g());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            z7.m mVar = z7.m.f18844a;
                            g(request, applicationContext, i10, jSONArray, jSONArray2, z11);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th4) {
                            th = th4;
                            m4.a.b(th, this);
                            return 0;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                m4.a.b(th, this);
                return 0;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
