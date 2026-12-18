package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f8109a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f8110b = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    private e() {
    }

    public static final String a() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            Context contextM = com.facebook.z.m();
            List<ResolveInfo> listQueryIntentServices = contextM.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            kotlin.jvm.internal.k.e(listQueryIntentServices, "context.packageManager.q…ervices(serviceIntent, 0)");
            HashSet hashSetR = kotlin.collections.e.R(f8110b);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSetR.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final String b() {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + com.facebook.z.m().getPackageName();
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }

    public static final String c(String developerDefinedRedirectURI) {
        if (m4.a.c(e.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            if (x0.e(com.facebook.z.m(), developerDefinedRedirectURI)) {
                return developerDefinedRedirectURI;
            }
            return x0.e(com.facebook.z.m(), b()) ? b() : "";
        } catch (Throwable th) {
            m4.a.b(th, e.class);
            return null;
        }
    }
}
