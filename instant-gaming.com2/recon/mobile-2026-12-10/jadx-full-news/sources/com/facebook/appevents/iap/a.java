package com.facebook.appevents.iap;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.facebook.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import y3.v;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7627a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7628b = a.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f7629c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f7630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f7631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ServiceConnection f7632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f7633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Intent f7634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f7635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static InAppPurchaseUtils.BillingClientVersion f7636j;

    /* JADX INFO: renamed from: com.facebook.appevents.iap.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class ServiceConnectionC0111a implements ServiceConnection {
        ServiceConnectionC0111a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(service, "service");
            a aVar = a.f7627a;
            a.f7635i = v.a(z.m(), service);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.k.f(name, "name");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c() {
            Context contextM = z.m();
            ArrayList arrayListI = v.i(contextM, a.f7635i);
            a aVar = a.f7627a;
            aVar.f(contextM, arrayListI, false);
            aVar.f(contextM, v.j(contextM, a.f7635i), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d() {
            Context contextM = z.m();
            ArrayList arrayListI = v.i(contextM, a.f7635i);
            if (arrayListI.isEmpty()) {
                arrayListI = v.g(contextM, a.f7635i);
            }
            a.f7627a.f(contextM, arrayListI, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            try {
                z.w().execute(new Runnable() { // from class: y3.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.iap.a.b.c();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.k.f(activity, "activity");
            kotlin.jvm.internal.k.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.k.f(activity, "activity");
            try {
                if (kotlin.jvm.internal.k.a(a.f7631e, Boolean.TRUE) && kotlin.jvm.internal.k.a(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    z.w().execute(new Runnable() { // from class: y3.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.facebook.appevents.iap.a.b.d();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    private a() {
    }

    private final void e() {
        if (f7630d != null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(InAppPurchaseUtils.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        f7630d = boolValueOf;
        if (kotlin.jvm.internal.k.a(boolValueOf, Boolean.FALSE)) {
            return;
        }
        f7631e = Boolean.valueOf(InAppPurchaseUtils.a("com.android.billingclient.api.ProxyBillingActivity") != null);
        v.b();
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
        kotlin.jvm.internal.k.e(intent, "Intent(\"com.android.vend…ge(\"com.android.vending\")");
        f7634h = intent;
        f7632f = new ServiceConnectionC0111a();
        f7633g = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Context context, ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String purchase = (String) obj;
            try {
                String sku = new JSONObject(purchase).getString("productId");
                kotlin.jvm.internal.k.e(sku, "sku");
                kotlin.jvm.internal.k.e(purchase, "purchase");
                map.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException unused) {
            }
        }
        for (Map.Entry entry : v.k(context, arrayList2, f7635i, z10).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) map.get(str);
            if (str3 != null) {
                a4.j.k(str3, str2, z10, f7636j, false, 16, null);
            }
        }
    }

    public static final void g(InAppPurchaseUtils.BillingClientVersion billingClientVersion) {
        kotlin.jvm.internal.k.f(billingClientVersion, "billingClientVersion");
        a aVar = f7627a;
        aVar.e();
        if (!kotlin.jvm.internal.k.a(f7630d, Boolean.FALSE) && a4.j.g()) {
            f7636j = billingClientVersion;
            aVar.h();
        }
    }

    private final void h() {
        if (f7629c.compareAndSet(false, true)) {
            Context contextM = z.m();
            if (contextM instanceof Application) {
                Application application = (Application) contextM;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = f7633g;
                ServiceConnection serviceConnection = null;
                if (activityLifecycleCallbacks == null) {
                    kotlin.jvm.internal.k.u("callbacks");
                    activityLifecycleCallbacks = null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = f7634h;
                if (intent == null) {
                    kotlin.jvm.internal.k.u("intent");
                    intent = null;
                }
                ServiceConnection serviceConnection2 = f7632f;
                if (serviceConnection2 == null) {
                    kotlin.jvm.internal.k.u("serviceConnection");
                } else {
                    serviceConnection = serviceConnection2;
                }
                contextM.bindService(intent, serviceConnection, 1);
            }
        }
    }
}
