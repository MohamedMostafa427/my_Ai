package com.facebook.appevents.codeless;

import a4.i;
import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import org.json.JSONArray;
import org.json.JSONObject;
import t3.h;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SensorManager f7512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static h f7513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f7514e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f7517h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7510a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f7511b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f7515f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f7516g = new AtomicBoolean(false);

    private a() {
    }

    private final void c(final String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f7517h) {
                return;
            }
            f7517h = true;
            z.w().execute(new Runnable() { // from class: t3.c
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.codeless.a.d(str);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            com.facebook.internal.b bVarF = com.facebook.internal.b.f8063h.f(z.m());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((bVarF != null ? bVarF.m() : null) != null) {
                jSONArray.put(bVarF.m());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(i.e() ? "1" : "0");
            Locale localeB = y0.B();
            jSONArray.put(localeB.getLanguage() + '_' + localeB.getCountry());
            String string = jSONArray.toString();
            j.e(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", g());
            bundle.putString("extinfo", string);
            GraphRequest.c cVar = GraphRequest.f7260n;
            n nVar = n.f15029a;
            boolean z10 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            j.e(str3, "format(locale, format, *args)");
            JSONObject jSONObjectC = cVar.B(null, str3, bundle, null).k().c();
            AtomicBoolean atomicBoolean = f7516g;
            if (jSONObjectC == null || !jSONObjectC.optBoolean("is_app_indexing_enabled", false)) {
                z10 = false;
            }
            atomicBoolean.set(z10);
            if (atomicBoolean.get()) {
                h hVar = f7513d;
                if (hVar != null) {
                    hVar.h();
                }
            } else {
                f7514e = null;
            }
            f7517h = false;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void e() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f7515f.set(false);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void f() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f7515f.set(true);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final String g() {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            if (f7514e == null) {
                f7514e = UUID.randomUUID().toString();
            }
            String str = f7514e;
            j.d(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public static final boolean h() {
        if (m4.a.c(a.class)) {
            return false;
        }
        try {
            return f7516g.get();
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return false;
        }
    }

    private final boolean i() {
        m4.a.c(this);
        return false;
    }

    public static final void j(Activity activity) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(activity, "activity");
            b.f7518f.a().f(activity);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void k(Activity activity) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(activity, "activity");
            if (f7515f.get()) {
                b.f7518f.a().h(activity);
                h hVar = f7513d;
                if (hVar != null) {
                    hVar.l();
                }
                SensorManager sensorManager = f7512c;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(f7511b);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void l(Activity activity) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(activity, "activity");
            if (f7515f.get()) {
                b.f7518f.a().e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strN = z.n();
                final s sVarF = FetchedAppSettingsManager.f(strN);
                if ((sVarF != null && sVarF.d()) || f7510a.i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    f7512c = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    h hVar = new h(activity);
                    f7513d = hVar;
                    d dVar = f7511b;
                    dVar.a(new d.b() { // from class: t3.b
                        @Override // com.facebook.appevents.codeless.d.b
                        public final void a() {
                            com.facebook.appevents.codeless.a.m(sVarF, strN);
                        }
                    });
                    sensorManager.registerListener(dVar, defaultSensor, 2);
                    if (sVarF != null && sVarF.d()) {
                        hVar.h();
                    }
                }
                a aVar = f7510a;
                if (!aVar.i() || f7516g.get()) {
                    return;
                }
                aVar.c(strN);
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(s sVar, String appId) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            j.f(appId, "$appId");
            boolean z10 = sVar != null && sVar.d();
            boolean zV = z.v();
            if (z10 && zV) {
                f7510a.c(appId);
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void n(boolean z10) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f7516g.set(z10);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
