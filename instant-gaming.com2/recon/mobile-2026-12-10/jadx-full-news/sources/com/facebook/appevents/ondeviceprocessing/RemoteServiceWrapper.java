package com.facebook.appevents.ondeviceprocessing;

import a4.i;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.internal.m;
import com.facebook.internal.w0;
import com.facebook.z;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteServiceWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RemoteServiceWrapper f7802a = new RemoteServiceWrapper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7803b = RemoteServiceWrapper.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f7804c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum EventType {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");

        private final String eventType;

        EventType(String str) {
            this.eventType = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.eventType;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum ServiceResult {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f7812a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IBinder f7813b;

        public final IBinder a() throws InterruptedException {
            this.f7812a.await(5L, TimeUnit.SECONDS);
            return this.f7813b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            k.f(name, "name");
            this.f7812a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
            k.f(name, "name");
            k.f(serviceBinder, "serviceBinder");
            this.f7813b = serviceBinder;
            this.f7812a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            k.f(name, "name");
        }
    }

    private RemoteServiceWrapper() {
    }

    private final Intent a(Context context) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && m.a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null && m.a(context, "com.facebook.wakizashi")) {
                    return intent2;
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final boolean b() {
        if (m4.a.c(RemoteServiceWrapper.class)) {
            return false;
        }
        try {
            if (f7804c == null) {
                f7804c = Boolean.valueOf(f7802a.a(z.m()) != null);
            }
            Boolean bool = f7804c;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, RemoteServiceWrapper.class);
            return false;
        }
    }

    public static final ServiceResult c(String applicationId, List appEvents) {
        if (m4.a.c(RemoteServiceWrapper.class)) {
            return null;
        }
        try {
            k.f(applicationId, "applicationId");
            k.f(appEvents, "appEvents");
            return f7802a.d(EventType.CUSTOM_APP_EVENTS, applicationId, appEvents);
        } catch (Throwable th) {
            m4.a.b(th, RemoteServiceWrapper.class);
            return null;
        }
    }

    private final ServiceResult d(EventType eventType, String str, List list) {
        ServiceResult serviceResult;
        String str2;
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ServiceResult serviceResult2 = ServiceResult.SERVICE_NOT_AVAILABLE;
            i.b();
            Context contextM = z.m();
            Intent intentA = a(contextM);
            if (intentA == null) {
                return serviceResult2;
            }
            a aVar = new a();
            try {
                if (!contextM.bindService(intentA, aVar, 1)) {
                    return ServiceResult.SERVICE_ERROR;
                }
                try {
                    IBinder iBinderA = aVar.a();
                    if (iBinderA != null) {
                        r4.a aVarQ0 = r4.a.AbstractBinderC0234a.q0(iBinderA);
                        Bundle bundleA = b.a(eventType, str, list);
                        if (bundleA != null) {
                            aVarQ0.g(bundleA);
                            w0.l0(f7803b, "Successfully sent events to the remote service: " + bundleA);
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    contextM.unbindService(aVar);
                    w0.l0(f7803b, "Unbound from the remote service");
                    return serviceResult2;
                } catch (RemoteException e10) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    str2 = f7803b;
                    w0.k0(str2, e10);
                    contextM.unbindService(aVar);
                    w0.l0(str2, "Unbound from the remote service");
                    return serviceResult;
                } catch (InterruptedException e11) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    str2 = f7803b;
                    w0.k0(str2, e11);
                    contextM.unbindService(aVar);
                    w0.l0(str2, "Unbound from the remote service");
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM.unbindService(aVar);
                w0.l0(f7803b, "Unbound from the remote service");
                throw th;
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
            return null;
        }
    }

    public static final ServiceResult e(String applicationId) {
        if (m4.a.c(RemoteServiceWrapper.class)) {
            return null;
        }
        try {
            k.f(applicationId, "applicationId");
            return f7802a.d(EventType.MOBILE_APP_INSTALL, applicationId, kotlin.collections.k.l());
        } catch (Throwable th) {
            m4.a.b(th, RemoteServiceWrapper.class);
            return null;
        }
    }
}
