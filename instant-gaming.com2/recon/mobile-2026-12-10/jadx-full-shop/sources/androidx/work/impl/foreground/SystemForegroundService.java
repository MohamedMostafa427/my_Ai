package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.r;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends r implements androidx.work.impl.foreground.a.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f5683i = t.i("SystemFgService");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SystemForegroundService f5684j = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5685c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.work.impl.foreground.a f5686e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    NotificationManager f5687h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {
        static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                t.e().l(SystemForegroundService.f5683i, "Unable to start foreground service", e10);
            } catch (SecurityException e11) {
                t.e().l(SystemForegroundService.f5683i, "Unable to start foreground service", e11);
            }
        }
    }

    private void f() {
        this.f5687h = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f5686e = aVar;
        aVar.o(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void a(int i10) {
        this.f5685c = true;
        t.e().a(f5683i, "Shutting down.");
        stopForeground(true);
        f5684j = null;
        stopSelf(i10);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void b(int i10, int i11, Notification notification) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            b.a(this, i10, notification, i11);
        } else if (i12 >= 29) {
            a.a(this, i10, notification, i11);
        } else {
            startForeground(i10, notification);
        }
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i10, Notification notification) {
        this.f5687h.notify(i10, notification);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i10) {
        this.f5687h.cancel(i10);
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onCreate() {
        super.onCreate();
        f5684j = this;
        f();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f5686e.l();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f5685c) {
            t.e().f(f5683i, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f5686e.l();
            f();
            this.f5685c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f5686e.m(intent, i11);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f5686e.n(i10, 2048);
    }

    public void onTimeout(int i10, int i11) {
        this.f5686e.n(i10, i11);
    }
}
