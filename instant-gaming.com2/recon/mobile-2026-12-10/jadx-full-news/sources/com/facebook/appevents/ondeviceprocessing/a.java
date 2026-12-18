package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.Set;
import kotlin.collections.c0;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7814a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f7815b = c0.i("fb_mobile_purchase", "StartTrial", "Subscribe");

    private a() {
    }

    private final boolean c(AppEvent appEvent) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return !appEvent.h() || (appEvent.h() && f7815b.contains(appEvent.f()));
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final boolean d() {
        if (m4.a.c(a.class)) {
            return false;
        }
        try {
            return (z.D(z.m()) || w0.b0() || !RemoteServiceWrapper.b()) ? false : true;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return false;
        }
    }

    public static final void e(final String applicationId, final AppEvent event) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(applicationId, "applicationId");
            k.f(event, "event");
            if (f7814a.c(event)) {
                z.w().execute(new Runnable() { // from class: c4.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.appevents.ondeviceprocessing.a.f(applicationId, event);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String applicationId, AppEvent event) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(applicationId, "$applicationId");
            k.f(event, "$event");
            RemoteServiceWrapper.c(applicationId, kotlin.collections.k.e(event));
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public static final void g(final String str, final String str2) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            final Context contextM = z.m();
            if (contextM == null || str == null || str2 == null) {
                return;
            }
            z.w().execute(new Runnable() { // from class: c4.b
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.appevents.ondeviceprocessing.a.h(contextM, str2, str);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, String str, String str2) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            k.f(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String str3 = str2 + "pingForOnDevice";
            if (sharedPreferences.getLong(str3, 0L) == 0) {
                RemoteServiceWrapper.e(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str3, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }
}
