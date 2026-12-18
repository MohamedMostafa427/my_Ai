package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a extends InstallReferrerClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6587a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j5.a f6589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f6590d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InstallReferrerStateListener f6591a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            r2.a.a("InstallReferrerClient", "Install Referrer service connected.");
            a.this.f6589c = j5.a.AbstractBinderC0185a.q0(iBinder);
            a.this.f6587a = 2;
            this.f6591a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            r2.a.b("InstallReferrerClient", "Install Referrer service disconnected.");
            a.this.f6589c = null;
            a.this.f6587a = 0;
            this.f6591a.b();
        }

        private b(InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f6591a = installReferrerStateListener;
        }
    }

    public a(Context context) {
        this.f6588b = context.getApplicationContext();
    }

    private boolean g() {
        try {
            return this.f6588b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void a() {
        this.f6587a = 3;
        if (this.f6590d != null) {
            r2.a.a("InstallReferrerClient", "Unbinding from service.");
            this.f6588b.unbindService(this.f6590d);
            this.f6590d = null;
        }
        this.f6589c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails b() throws RemoteException {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f6588b.getPackageName());
        try {
            return new ReferrerDetails(this.f6589c.a(bundle));
        } catch (RemoteException e10) {
            r2.a.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f6587a = 0;
            throw e10;
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void d(InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (h()) {
            r2.a.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.a(0);
            return;
        }
        int i10 = this.f6587a;
        if (i10 == 1) {
            r2.a.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            installReferrerStateListener.a(3);
            return;
        }
        if (i10 == 3) {
            r2.a.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.a(3);
            return;
        }
        r2.a.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.f6588b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f6587a = 0;
            r2.a.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            installReferrerStateListener.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !g()) {
            r2.a.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f6587a = 0;
            installReferrerStateListener.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(installReferrerStateListener);
        this.f6590d = bVar;
        try {
            if (this.f6588b.bindService(intent2, bVar, 1)) {
                r2.a.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            r2.a.b("InstallReferrerClient", "Connection to service is blocked.");
            this.f6587a = 0;
            installReferrerStateListener.a(1);
        } catch (SecurityException unused) {
            r2.a.b("InstallReferrerClient", "No permission to connect to service.");
            this.f6587a = 0;
            installReferrerStateListener.a(4);
        }
    }

    public boolean h() {
        return (this.f6587a != 2 || this.f6589c == null || this.f6590d == null) ? false : true;
    }
}
