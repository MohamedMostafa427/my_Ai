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
import com.facebook.internal.y0;
import com.facebook.z;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteServiceWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RemoteServiceWrapper f7815a = new RemoteServiceWrapper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7816b = RemoteServiceWrapper.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f7817c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum ServiceResult {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f7825a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IBinder f7826b;

        public final IBinder a() throws InterruptedException {
            this.f7825a.await(5L, TimeUnit.SECONDS);
            return this.f7826b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            j.f(name, "name");
            this.f7825a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
            j.f(name, "name");
            j.f(serviceBinder, "serviceBinder");
            this.f7826b = serviceBinder;
            this.f7825a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            j.f(name, "name");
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
            if (f7817c == null) {
                f7817c = Boolean.valueOf(f7815a.a(z.m()) != null);
            }
            Boolean bool = f7817c;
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
            j.f(applicationId, "applicationId");
            j.f(appEvents, "appEvents");
            return f7815a.d(EventType.CUSTOM_APP_EVENTS, applicationId, appEvents);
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
                        r4.a aVarQ0 = r4.a.AbstractBinderC0235a.q0(iBinderA);
                        Bundle bundleA = b.a(eventType, str, list);
                        if (bundleA != null) {
                            aVarQ0.g(bundleA);
                            y0.l0(f7816b, "Successfully sent events to the remote service: " + bundleA);
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    contextM.unbindService(aVar);
                    y0.l0(f7816b, "Unbound from the remote service");
                    return serviceResult2;
                } catch (RemoteException e10) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    str2 = f7816b;
                    y0.k0(str2, e10);
                    contextM.unbindService(aVar);
                    y0.l0(str2, "Unbound from the remote service");
                    return serviceResult;
                } catch (InterruptedException e11) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    str2 = f7816b;
                    y0.k0(str2, e11);
                    contextM.unbindService(aVar);
                    y0.l0(str2, "Unbound from the remote service");
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM.unbindService(aVar);
                y0.l0(f7816b, "Unbound from the remote service");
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
            j.f(applicationId, "applicationId");
            return f7815a.d(EventType.MOBILE_APP_INSTALL, applicationId, k.l());
        } catch (Throwable th) {
            m4.a.b(th, RemoteServiceWrapper.class);
            return null;
        }
    }
}
