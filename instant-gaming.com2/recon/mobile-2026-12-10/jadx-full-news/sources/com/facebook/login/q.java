package com.facebook.login;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.internal.w0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8565d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ScheduledExecutorService f8566e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.appevents.f f8568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8569c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }

        private a() {
        }
    }

    public q(Context context, String applicationId) {
        PackageInfo packageInfo;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        this.f8567a = applicationId;
        this.f8568b = new com.facebook.appevents.f(context, applicationId);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f8569c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void c(String str, Bundle bundle) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            w0.l0("LoginLogger", "Event: " + str + " | auth_logger_id=" + bundle.getString("0_auth_logger_id") + " | result=" + bundle.getString("2_result") + " | method=" + bundle.getString("3_method") + " | extras=" + bundle.getString("6_extras"));
            this.f8568b.g(str, bundle);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void h(String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            final Bundle bundleB = f8565d.b(str);
            f8566e.schedule(new Runnable() { // from class: com.facebook.login.p
                @Override // java.lang.Runnable
                public final void run() {
                    q.i(this.f8563a, bundleB);
                }
            }, 5L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(q this$0, Bundle bundle) {
        if (m4.a.c(q.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(this$0, "this$0");
            kotlin.jvm.internal.k.f(bundle, "$bundle");
            this$0.c("fb_mobile_login_heartbeat", bundle);
        } catch (Throwable th) {
            m4.a.b(th, q.class);
        }
    }

    public static /* synthetic */ void l(q qVar, String str, String str2, String str3, int i10, Object obj) {
        if (m4.a.c(q.class)) {
            return;
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        try {
            qVar.k(str, str2, str3);
        } catch (Throwable th) {
            m4.a.b(th, q.class);
        }
    }

    public final String b() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f8567a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f8565d.b(str);
            if (str3 != null) {
                bundleB.putString("2_result", str3);
            }
            if (str4 != null) {
                bundleB.putString("5_error_message", str4);
            }
            if (str5 != null) {
                bundleB.putString("4_error_code", str5);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                bundleB.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            bundleB.putString("3_method", str2);
            c(str6, bundleB);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void e(String str, String str2, String str3) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f8565d.b(str);
            bundleB.putString("3_method", str2);
            c(str3, bundleB);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void f(String str, String str2, String str3) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f8565d.b(str);
            bundleB.putString("3_method", str2);
            c(str3, bundleB);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void g(String str, Map loggingExtras, LoginClient.Result.Code code, Map map, Exception exc, String str2) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(loggingExtras, "loggingExtras");
            Bundle bundleB = f8565d.b(str);
            if (code != null) {
                bundleB.putString("2_result", code.b());
            }
            if ((exc != null ? exc.getMessage() : null) != null) {
                bundleB.putString("5_error_message", exc.getMessage());
            }
            JSONObject jSONObject = loggingExtras.isEmpty() ? null : new JSONObject(loggingExtras);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleB.putString("6_extras", jSONObject.toString());
            }
            c(str2, bundleB);
            if (code == LoginClient.Result.Code.SUCCESS) {
                h(str);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void j(LoginClient.Request pendingLoginRequest, String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(pendingLoginRequest, "pendingLoginRequest");
            Bundle bundleB = f8565d.b(pendingLoginRequest.c());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("login_behavior", pendingLoginRequest.m().toString());
                jSONObject.put("request_code", LoginClient.f8399q.b());
                jSONObject.put("permissions", TextUtils.join(",", pendingLoginRequest.q()));
                jSONObject.put("default_audience", pendingLoginRequest.h().toString());
                jSONObject.put("isReauthorize", pendingLoginRequest.w());
                String str2 = this.f8569c;
                if (str2 != null) {
                    jSONObject.put("facebookVersion", str2);
                }
                if (pendingLoginRequest.n() != null) {
                    jSONObject.put("target_app", pendingLoginRequest.n().toString());
                }
                bundleB.putString("6_extras", jSONObject.toString());
            } catch (JSONException unused) {
            }
            c(str, bundleB);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void k(String str, String str2, String str3) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f8565d.b("");
            bundleB.putString("2_result", LoginClient.Result.Code.ERROR.b());
            bundleB.putString("5_error_message", str2);
            bundleB.putString("3_method", str3);
            c(str, bundleB);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
