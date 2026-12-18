package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.Set;
import kotlin.collections.c0;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7827a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f7828b = c0.i("fb_mobile_purchase", "StartTrial", "Subscribe");

    private a() {
    }

    private final boolean c(AppEvent appEvent) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return !appEvent.h() || (appEvent.h() && f7828b.contains(appEvent.f()));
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
            return (z.D(z.m()) || y0.b0() || !RemoteServiceWrapper.b()) ? false : true;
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
            j.f(applicationId, "applicationId");
            j.f(event, "event");
            if (f7827a.c(event)) {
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
            j.f(applicationId, "$applicationId");
            j.f(event, "$event");
            RemoteServiceWrapper.c(applicationId, k.e(event));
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
            if (str == null || str2 == null) {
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
            j.f(context, "$context");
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
