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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f17096f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17097g = e0.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f17098h = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.facebook.internal.b f17099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f17101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f17102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17103e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public e0(com.facebook.internal.b attributionIdentifiers, String anonymousAppDeviceGUID) {
        kotlin.jvm.internal.k.f(attributionIdentifiers, "attributionIdentifiers");
        kotlin.jvm.internal.k.f(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.f17099a = attributionIdentifiers;
        this.f17100b = anonymousAppDeviceGUID;
        this.f17101c = new ArrayList();
        this.f17102d = new ArrayList();
    }

    private final com.facebook.internal.b c(Context context) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            com.facebook.internal.b bVarF = com.facebook.internal.b.f8051h.f(context);
            if (bVarF == null) {
                return this.f17099a;
            }
            return (bVarF.p() || !this.f17099a.p()) ? bVarF : this.f17099a;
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
                jSONObject = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, FeatureManager.g(FeatureManager.Feature.AndroidAdvertisingIDReliability) ? c(context) : this.f17099a, this.f17100b, z10, context);
                if (this.f17103e > 0) {
                    jSONObject.put("num_skipped_events", i10);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            graphRequest.E(jSONObject);
            Bundle bundleU = graphRequest.u();
            String string = jSONArray.toString();
            kotlin.jvm.internal.k.e(string, "events.toString()");
            bundleU.putString("custom_events", string);
            if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib5To7)) {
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
            kotlin.jvm.internal.k.f(event, "event");
            if (this.f17101c.size() + this.f17102d.size() >= f17098h) {
                this.f17103e++;
            } else {
                this.f17101c.add(event);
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
                this.f17101c.addAll(this.f17102d);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        }
        this.f17102d.clear();
        this.f17103e = 0;
    }

    public final synchronized int d() {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            return this.f17101c.size();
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
            List list = this.f17101c;
            this.f17101c = new ArrayList();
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
            kotlin.jvm.internal.k.f(request, "request");
            kotlin.jvm.internal.k.f(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i10 = this.f17103e;
                        v3.a.d(this.f17101c);
                        this.f17102d.addAll(this.f17101c);
                        this.f17101c.clear();
                        JSONArray jSONArray = new JSONArray();
                        JSONArray jSONArray2 = new JSONArray();
                        for (AppEvent appEvent : this.f17102d) {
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
                            z7.m mVar = z7.m.f18828a;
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
