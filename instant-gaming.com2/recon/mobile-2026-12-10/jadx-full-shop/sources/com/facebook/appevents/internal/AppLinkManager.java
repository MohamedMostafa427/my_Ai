package com.facebook.appevents.internal;

import a4.p;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.z;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import org.json.JSONObject;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AppLinkManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7778c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile AppLinkManager f7779d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f7780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f7781b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final AppLinkManager a() {
            AppLinkManager appLinkManagerA = AppLinkManager.a();
            if (appLinkManagerA != null) {
                return appLinkManagerA;
            }
            synchronized (this) {
                kotlin.jvm.internal.f fVar = null;
                if (!z.L()) {
                    return null;
                }
                AppLinkManager appLinkManagerA2 = AppLinkManager.a();
                if (appLinkManagerA2 == null) {
                    appLinkManagerA2 = new AppLinkManager(fVar);
                    AppLinkManager.b(appLinkManagerA2);
                }
                return appLinkManagerA2;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            j.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            j.f(activity, "activity");
            AppLinkManager appLinkManagerA = AppLinkManager.f7778c.a();
            if (appLinkManagerA != null) {
                appLinkManagerA.k(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            j.f(activity, "activity");
            j.f(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            j.f(activity, "activity");
            AppLinkManager appLinkManagerA = AppLinkManager.f7778c.a();
            if (appLinkManagerA != null) {
                appLinkManagerA.k(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            j.f(activity, "activity");
        }
    }

    public /* synthetic */ AppLinkManager(kotlin.jvm.internal.f fVar) {
        this();
    }

    public static final /* synthetic */ AppLinkManager a() {
        if (m4.a.c(AppLinkManager.class)) {
            return null;
        }
        try {
            return f7779d;
        } catch (Throwable th) {
            m4.a.b(th, AppLinkManager.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(AppLinkManager appLinkManager) {
        if (m4.a.c(AppLinkManager.class)) {
            return;
        }
        try {
            f7779d = appLinkManager;
        } catch (Throwable th) {
            m4.a.b(th, AppLinkManager.class);
        }
    }

    private final String g(String str) {
        if (!m4.a.c(this) && str != null) {
            try {
                if (str.length() != 0) {
                    try {
                        String queryParameter = new Uri.Builder().scheme("https").authority("localhost").encodedQuery(str).build().getQueryParameter("utm_content");
                        if (queryParameter == null) {
                            return null;
                        }
                        Object objOpt = new JSONObject(queryParameter).opt("fbc");
                        String str2 = objOpt instanceof String ? (String) objOpt : null;
                        if (str2 != null && str2.length() > 0) {
                            return str2;
                        }
                    } catch (Exception unused) {
                    }
                    return null;
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
        return null;
    }

    private final SharedPreferences j() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            Object value = this.f7781b.getValue();
            j.e(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void c(Uri uri) {
        String string;
        if (m4.a.c(this)) {
            return;
        }
        if (uri != null) {
            try {
                string = uri.toString();
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        } else {
            string = null;
        }
        if (string == null || string.length() == 0 || !z.r()) {
            return;
        }
        j().edit().putString("inbound_url", string).apply();
    }

    public final void d() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j().edit().remove("inbound_url").apply();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final String e(Intent intent) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(intent, "intent");
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString("campaign_ids");
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String f(Uri uri) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(uri, "uri");
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter).getString("campaign_ids");
            } catch (Exception unused) {
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String h() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            if (p.c()) {
                return i("inbound_url");
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final String i(String key) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            j.f(key, "key");
            return j().getString(key, null);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final void k(Activity activity) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(activity, "activity");
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            j.e(intent, "activity.intent");
            l(data, intent);
            m(data);
            c(data);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void l(Uri uri, Intent intent) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(uri, "uri");
            j.f(intent, "intent");
            String strF = f(uri);
            if (strF == null) {
                strF = e(intent);
            }
            if (strF != null) {
                j().edit().putString("campaign_ids", strF).apply();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void m(Uri uri) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(uri, "uri");
            String queryParameter = uri.getQueryParameter("fbclid");
            if (queryParameter != null && queryParameter.length() != 0) {
                j().edit().putString("click_id", queryParameter).apply();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void n(String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            String strG = g(str);
            if (strG == null) {
                return;
            }
            String string = j().getString("click_id", null);
            if (string != null && string.length() != 0) {
                return;
            }
            j().edit().putString("click_id", strG).apply();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void o(Application application) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(application, "application");
            if (this.f7780a.compareAndSet(false, true)) {
                application.registerActivityLifecycleCallbacks(new b());
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private AppLinkManager() {
        this.f7780a = new AtomicBoolean(false);
        this.f7781b = kotlin.a.b(new m8.a() { // from class: com.facebook.appevents.internal.AppLinkManager$preferences$2
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences invoke() {
                return z.m().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
            }
        });
    }
}
