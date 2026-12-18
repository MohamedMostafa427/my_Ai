package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.w0;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static SharedPreferences f8686l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f8675a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8676b = p0.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f8677c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f8678d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f8679e = new a(true, "com.facebook.sdk.AutoInitEnabled");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f8680f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f8681g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f8682h = new a(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f8683i = new a(true, "com.facebook.sdk.AutoLogMetaDataEnabled");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f8684j = new a(true, "com.facebook.sdk.AutoLogProductImprovementEnabled");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f8685k = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AtomicBoolean f8687m = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f8690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f8691d;

        public a(boolean z10, String key) {
            kotlin.jvm.internal.k.f(key, "key");
            this.f8688a = z10;
            this.f8689b = key;
        }

        public final boolean a() {
            return this.f8688a;
        }

        public final String b() {
            return this.f8689b;
        }

        public final long c() {
            return this.f8691d;
        }

        public final Boolean d() {
            return this.f8690c;
        }

        public final boolean e() {
            Boolean bool = this.f8690c;
            return bool != null ? bool.booleanValue() : this.f8688a;
        }

        public final void f(long j10) {
            this.f8691d = j10;
        }

        public final void g(Boolean bool) {
            this.f8690c = bool;
        }
    }

    private p0() {
    }

    private final boolean b() {
        Boolean bool;
        if (m4.a.c(this)) {
            return false;
        }
        try {
            Map mapG = FetchedAppSettingsManager.g();
            return f8680f.e() && ((mapG == null || (bool = (Boolean) mapG.get("auto_log_app_events_enabled")) == null) ? true : bool.booleanValue());
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final Boolean c() {
        if (m4.a.c(p0.class)) {
            return null;
        }
        try {
            f8675a.k();
            SharedPreferences sharedPreferences = f8686l;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.k.u("userSettingPref");
                sharedPreferences = null;
            }
            if (!sharedPreferences.contains("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp")) {
                return null;
            }
            SharedPreferences sharedPreferences2 = f8686l;
            if (sharedPreferences2 == null) {
                kotlin.jvm.internal.k.u("userSettingPref");
                sharedPreferences2 = null;
            }
            return Boolean.valueOf(sharedPreferences2.getBoolean("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp", false));
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return null;
        }
    }

    public static final boolean d() {
        if (m4.a.c(p0.class)) {
            return false;
        }
        try {
            f8675a.k();
            return f8681g.e();
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return false;
        }
    }

    public static final boolean e() {
        if (m4.a.c(p0.class)) {
            return false;
        }
        try {
            f8675a.k();
            return f8679e.e();
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return false;
        }
    }

    public static final boolean f() {
        if (m4.a.c(p0.class)) {
            return false;
        }
        try {
            p0 p0Var = f8675a;
            p0Var.k();
            return p0Var.b();
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return false;
        }
    }

    public static final boolean g() {
        if (m4.a.c(p0.class)) {
            return false;
        }
        try {
            f8675a.k();
            return f8683i.e();
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return false;
        }
    }

    public static final boolean h() {
        if (m4.a.c(p0.class)) {
            return false;
        }
        try {
            f8675a.k();
            return f8682h.e();
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
            return false;
        }
    }

    private final void i() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            a aVar = f8682h;
            q(aVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.d() == null || jCurrentTimeMillis - aVar.c() >= 604800000) {
                aVar.g(null);
                aVar.f(0L);
                if (f8678d.compareAndSet(false, true)) {
                    z.w().execute(new Runnable() { // from class: com.facebook.o0
                        @Override // java.lang.Runnable
                        public final void run() {
                            p0.j(jCurrentTimeMillis);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(long j10) {
        com.facebook.internal.s sVarV;
        if (m4.a.c(p0.class)) {
            return;
        }
        try {
            if (f8681g.e() && (sVarV = FetchedAppSettingsManager.v(z.n(), false)) != null && sVarV.d()) {
                com.facebook.internal.b bVarF = com.facebook.internal.b.f8051h.f(z.m());
                String strM = (bVarF == null || bVarF.m() == null) ? null : bVarF.m();
                if (strM != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("advertiser_id", strM);
                    bundle.putString("fields", "auto_event_setup_enabled");
                    GraphRequest graphRequestX = GraphRequest.f7247n.x(null, "app", null);
                    graphRequestX.G(bundle);
                    JSONObject jSONObjectC = graphRequestX.k().c();
                    if (jSONObjectC != null) {
                        a aVar = f8682h;
                        aVar.g(Boolean.valueOf(jSONObjectC.optBoolean("auto_event_setup_enabled", false)));
                        aVar.f(j10);
                        f8675a.s(aVar);
                    }
                }
            }
            f8678d.set(false);
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
        }
    }

    private final void k() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (z.L() && f8677c.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = z.m().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                kotlin.jvm.internal.k.e(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                f8686l = sharedPreferences;
                l(f8680f, f8681g, f8679e, f8683i, f8684j);
                i();
                p();
                o();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void l(a... aVarArr) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            for (a aVar : aVarArr) {
                if (aVar == f8682h) {
                    i();
                } else if (aVar.d() == null) {
                    q(aVar);
                    if (aVar.d() == null) {
                        m(aVar);
                    }
                } else {
                    s(aVar);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void m(a aVar) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            r();
            try {
                Context contextM = z.m();
                ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), 128);
                kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(aVar.b())) {
                    return;
                }
                aVar.g(Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b(), aVar.a())));
                return;
            } catch (PackageManager.NameNotFoundException e10) {
                w0.k0(f8676b, e10);
                return;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
        m4.a.b(th, this);
    }

    public static final void n() {
        if (m4.a.c(p0.class)) {
            return;
        }
        try {
            Context contextM = z.m();
            ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), 128);
            kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            com.facebook.appevents.f fVar = new com.facebook.appevents.f(contextM);
            Bundle bundle2 = new Bundle();
            if (!w0.W()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            fVar.d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            m4.a.b(th, p0.class);
        }
    }

    private final void o() {
        int i10;
        int i11;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f8677c.get() && z.L()) {
                Context contextM = z.m();
                int i12 = (f8679e.e() ? 1 : 0) | ((f8680f.e() ? 1 : 0) << 1) | ((f8681g.e() ? 1 : 0) << 2) | ((f8685k.e() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f8686l;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.u("userSettingPref");
                    sharedPreferences = null;
                }
                int i13 = 0;
                int i14 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i14 != i12) {
                    SharedPreferences sharedPreferences3 = f8686l;
                    if (sharedPreferences3 == null) {
                        kotlin.jvm.internal.k.u("userSettingPref");
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i12).apply();
                    try {
                        ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), 128);
                        kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i11 = 0;
                            i10 = 0;
                            while (i13 < 4) {
                                try {
                                    i10 |= (applicationInfo.metaData.containsKey(strArr[i13]) ? 1 : 0) << i13;
                                    i11 |= (applicationInfo.metaData.getBoolean(strArr[i13], zArr[i13]) ? 1 : 0) << i13;
                                    i13++;
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i13 = i11;
                                    i11 = i13;
                                    i13 = i10;
                                    com.facebook.appevents.f fVar = new com.facebook.appevents.f(contextM);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("usage", i13);
                                    bundle.putInt("initial", i11);
                                    bundle.putInt("previous", i14);
                                    bundle.putInt("current", i12);
                                    fVar.b(bundle);
                                }
                            }
                            i13 = i10;
                        } else {
                            i11 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i10 = 0;
                    }
                    com.facebook.appevents.f fVar2 = new com.facebook.appevents.f(contextM);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("usage", i13);
                    bundle2.putInt("initial", i11);
                    bundle2.putInt("previous", i14);
                    bundle2.putInt("current", i12);
                    fVar2.b(bundle2);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void p() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f8687m.compareAndSet(false, true)) {
                try {
                    Context contextM = z.m();
                    ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), 128);
                    kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                    Bundle bundle = applicationInfo.metaData;
                    if (bundle != null) {
                        bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                        d();
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void q(a aVar) {
        String str = "";
        if (m4.a.c(this)) {
            return;
        }
        try {
            r();
            try {
                SharedPreferences sharedPreferences = f8686l;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.u("userSettingPref");
                    sharedPreferences = null;
                }
                String string = sharedPreferences.getString(aVar.b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.g(Boolean.valueOf(jSONObject.getBoolean("value")));
                    aVar.f(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e10) {
                w0.k0(f8676b, e10);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void r() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f8677c.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void s(a aVar) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            r();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", aVar.d());
                jSONObject.put("last_timestamp", aVar.c());
                SharedPreferences sharedPreferences = f8686l;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.u("userSettingPref");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putString(aVar.b(), jSONObject.toString()).apply();
                o();
            } catch (Exception e10) {
                w0.k0(f8676b, e10);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
