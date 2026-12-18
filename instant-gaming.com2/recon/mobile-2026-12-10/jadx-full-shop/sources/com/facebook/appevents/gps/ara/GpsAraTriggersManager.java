package com.facebook.appevents.gps.ara;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import androidx.privacysandbox.ads.adservices.measurement.d;
import androidx.privacysandbox.ads.adservices.measurement.e;
import com.facebook.appevents.AppEvent;
import com.facebook.z;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.jvm.internal.j;
import kotlin.text.f;
import m8.l;
import org.json.JSONObject;
import t8.g;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class GpsAraTriggersManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final GpsAraTriggersManager f7600a = new GpsAraTriggersManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f7602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static w3.a f7603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f7604e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements OutcomeReceiver {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            j.f(error, "error");
            GpsAraTriggersManager.c();
            w3.a aVarB = GpsAraTriggersManager.b();
            if (aVarB != null) {
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", error.toString());
                m mVar = m.f18844a;
                aVarB.b("gps_ara_failed", bundle);
            }
        }

        public void onResult(Object result) {
            j.f(result, "result");
            GpsAraTriggersManager.c();
            w3.a aVarB = GpsAraTriggersManager.b();
            if (aVarB != null) {
                aVarB.b("gps_ara_succeed", null);
            }
        }
    }

    static {
        String string = GpsAraTriggersManager.class.toString();
        j.e(string, "GpsAraTriggersManager::class.java.toString()");
        f7601b = string;
    }

    private GpsAraTriggersManager() {
    }

    public static final /* synthetic */ w3.a b() {
        if (m4.a.c(GpsAraTriggersManager.class)) {
            return null;
        }
        try {
            return f7603d;
        } catch (Throwable th) {
            m4.a.b(th, GpsAraTriggersManager.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (m4.a.c(GpsAraTriggersManager.class)) {
            return null;
        }
        try {
            return f7601b;
        } catch (Throwable th) {
            m4.a.b(th, GpsAraTriggersManager.class);
            return null;
        }
    }

    private final boolean d() {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            if (!f7602c || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            try {
                try {
                    Class.forName("android.adservices.measurement.MeasurementManager");
                    Class.forName("android.os.OutcomeReceiver");
                    return true;
                } catch (Exception e10) {
                    w3.a aVar = f7603d;
                    if (aVar != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gps_ara_failed_reason", e10.toString());
                        m mVar = m.f18844a;
                        aVar.b("gps_ara_failed", bundle);
                    }
                    return false;
                }
            } catch (Error e11) {
                w3.a aVar2 = f7603d;
                if (aVar2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("gps_ara_failed_reason", e11.toString());
                    m mVar2 = m.f18844a;
                    aVar2.b("gps_ara_failed", bundle2);
                }
                return false;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final void e() {
        if (m4.a.c(GpsAraTriggersManager.class)) {
            return;
        }
        try {
            w3.a aVar = new w3.a(z.m());
            String str = "https://www." + z.x() + "/privacy_sandbox/mobile/register/trigger";
            f7603d = aVar;
            f7604e = str;
            f7602c = true;
        } catch (Throwable th) {
            m4.a.b(th, GpsAraTriggersManager.class);
        }
    }

    private final String f(AppEvent appEvent) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            final JSONObject jSONObjectC = appEvent.c();
            if (jSONObjectC.length() == 0) {
                return "";
            }
            Iterator<String> itKeys = jSONObjectC.keys();
            j.e(itKeys, "params.keys()");
            return g.n(g.p(g.b(itKeys), new l() { // from class: com.facebook.appevents.gps.ara.GpsAraTriggersManager$getEventParameters$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // m8.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(String str) {
                    Object objOpt = jSONObjectC.opt(str);
                    if (objOpt == null) {
                        return null;
                    }
                    try {
                        return URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(objOpt.toString(), "UTF-8");
                    } catch (Exception unused) {
                        return null;
                    }
                }
            }), "&", null, null, 0, null, null, 62, null);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final MeasurementManager g(Context context) {
        MeasurementManager measurementManagerA = e.a(context.getSystemService(d.a()));
        return measurementManagerA == null ? MeasurementManager.get(context.getApplicationContext()) : measurementManagerA;
    }

    private final boolean h(AppEvent appEvent) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            String eventName = appEvent.c().getString("_eventName");
            if (!j.a(eventName, "_removed_")) {
                j.e(eventName, "eventName");
                if (!f.R(eventName, "gps", false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String applicationId, AppEvent event) {
        if (m4.a.c(GpsAraTriggersManager.class)) {
            return;
        }
        try {
            j.f(applicationId, "$applicationId");
            j.f(event, "$event");
            f7600a.i(applicationId, event);
        } catch (Throwable th) {
            m4.a.b(th, GpsAraTriggersManager.class);
        }
    }

    public final void i(String applicationId, AppEvent event) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(applicationId, "applicationId");
            j.f(event, "event");
            if (h(event) && d()) {
                try {
                    try {
                        MeasurementManager measurementManagerG = g(z.m());
                        if (measurementManagerG == null) {
                            w3.a aVar = f7603d;
                            if (aVar != null) {
                                Bundle bundle = new Bundle();
                                bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                                m mVar = m.f18844a;
                                aVar.b("gps_ara_failed", bundle);
                                return;
                            }
                            return;
                        }
                        Uri uri = Uri.parse(f7604e + "?app_id=" + applicationId + '&' + f(event));
                        j.e(uri, "parse(\"$serverUri?$appId…=$applicationId&$params\")");
                        measurementManagerG.registerTrigger(uri, z.w(), l0.l.a(new a()));
                    } catch (Exception e10) {
                        w3.a aVar2 = f7603d;
                        if (aVar2 != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("gps_ara_failed_reason", e10.toString());
                            m mVar2 = m.f18844a;
                            aVar2.b("gps_ara_failed", bundle2);
                        }
                    }
                } catch (Error e11) {
                    w3.a aVar3 = f7603d;
                    if (aVar3 != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("gps_ara_failed_reason", e11.toString());
                        m mVar3 = m.f18844a;
                        aVar3.b("gps_ara_failed", bundle3);
                    }
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void j(final String applicationId, final AppEvent event) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(applicationId, "applicationId");
            j.f(event, "event");
            z.w().execute(new Runnable() { // from class: com.facebook.appevents.gps.ara.a
                @Override // java.lang.Runnable
                public final void run() {
                    GpsAraTriggersManager.k(applicationId, event);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
