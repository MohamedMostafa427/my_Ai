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
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import t3.h;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SensorManager f7499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static h f7500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f7501e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f7504h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7497a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f7498b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f7502f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f7503g = new AtomicBoolean(false);

    private a() {
    }

    private final void c(final String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f7504h) {
                return;
            }
            f7504h = true;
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
            com.facebook.internal.b bVarF = com.facebook.internal.b.f8051h.f(z.m());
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
            Locale localeB = w0.B();
            jSONArray.put(localeB.getLanguage() + '_' + localeB.getCountry());
            String string = jSONArray.toString();
            k.e(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", g());
            bundle.putString("extinfo", string);
            GraphRequest.c cVar = GraphRequest.f7247n;
            o oVar = o.f15013a;
            boolean z10 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            k.e(str3, "format(locale, format, *args)");
            JSONObject jSONObjectC = cVar.B(null, str3, bundle, null).k().c();
            AtomicBoolean atomicBoolean = f7503g;
            if (jSONObjectC == null || !jSONObjectC.optBoolean("is_app_indexing_enabled", false)) {
                z10 = false;
            }
            atomicBoolean.set(z10);
            if (atomicBoolean.get()) {
                h hVar = f7500d;
                if (hVar != null) {
                    hVar.h();
                }
            } else {
                f7501e = null;
            }
            f7504h = false;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void e() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f7502f.set(false);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void f() {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f7502f.set(true);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final String g() {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            if (f7501e == null) {
                f7501e = UUID.randomUUID().toString();
            }
            String str = f7501e;
            k.d(str, "null cannot be cast to non-null type kotlin.String");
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
            return f7503g.get();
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
            k.f(activity, "activity");
            b.f7505f.a().f(activity);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void k(Activity activity) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(activity, "activity");
            if (f7502f.get()) {
                b.f7505f.a().h(activity);
                h hVar = f7500d;
                if (hVar != null) {
                    hVar.l();
                }
                SensorManager sensorManager = f7499c;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(f7498b);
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
            k.f(activity, "activity");
            if (f7502f.get()) {
                b.f7505f.a().e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strN = z.n();
                final s sVarF = FetchedAppSettingsManager.f(strN);
                if ((sVarF != null && sVarF.d()) || f7497a.i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    f7499c = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    h hVar = new h(activity);
                    f7500d = hVar;
                    d dVar = f7498b;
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
                a aVar = f7497a;
                if (!aVar.i() || f7503g.get()) {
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
            k.f(appId, "$appId");
            boolean z10 = sVar != null && sVar.d();
            boolean zV = z.v();
            if (z10 && zV) {
                f7497a.c(appId);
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
            f7503g.set(z10);
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
