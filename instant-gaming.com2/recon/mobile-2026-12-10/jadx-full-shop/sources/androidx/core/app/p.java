package androidx.core.app;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f2800d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static d f2803g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f2805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2799c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set f2801e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f2802f = new Object();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f2808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f2809d;

        b(String str, int i10, String str2, Notification notification) {
            this.f2806a = str;
            this.f2807b = i10;
            this.f2808c = str2;
            this.f2809d = notification;
        }

        @Override // androidx.core.app.p.e
        public void a(f.a aVar) {
            aVar.f0(this.f2806a, this.f2807b, this.f2808c, this.f2809d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f2806a + ", id:" + this.f2807b + ", tag:" + this.f2808c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f2810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f2811b;

        c(ComponentName componentName, IBinder iBinder) {
            this.f2810a = componentName;
            this.f2811b = iBinder;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f2813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f2814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f2815d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set f2816e = new HashSet();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f2817a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            f.a f2819c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f2818b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque f2820d = new ArrayDeque();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f2821e = 0;

            a(ComponentName componentName) {
                this.f2817a = componentName;
            }
        }

        d(Context context) {
            this.f2812a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f2813b = handlerThread;
            handlerThread.start();
            this.f2814c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f2818b) {
                return true;
            }
            boolean zBindService = this.f2812a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f2817a), this, 33);
            aVar.f2818b = zBindService;
            if (zBindService) {
                aVar.f2821e = 0;
            } else {
                Objects.toString(aVar.f2817a);
                this.f2812a.unbindService(this);
            }
            return aVar.f2818b;
        }

        private void b(a aVar) {
            if (aVar.f2818b) {
                this.f2812a.unbindService(this);
                aVar.f2818b = false;
            }
            aVar.f2819c = null;
        }

        private void c(e eVar) {
            j();
            for (a aVar : this.f2815d.values()) {
                aVar.f2820d.add(eVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f2815d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f2815d.get(componentName);
            if (aVar != null) {
                aVar.f2819c = f.a.AbstractBinderC0163a.q0(iBinder);
                aVar.f2821e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f2815d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(aVar.f2817a);
                aVar.f2820d.size();
            }
            if (aVar.f2820d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f2819c == null) {
                i(aVar);
                return;
            }
            while (true) {
                e eVar = (e) aVar.f2820d.peek();
                if (eVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        eVar.toString();
                    }
                    eVar.a(aVar.f2819c);
                    aVar.f2820d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(aVar.f2817a);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(aVar.f2817a);
                }
            }
            if (aVar.f2820d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f2814c.hasMessages(3, aVar.f2817a)) {
                return;
            }
            int i10 = aVar.f2821e;
            int i11 = i10 + 1;
            aVar.f2821e = i11;
            if (i11 <= 6) {
                this.f2814c.sendMessageDelayed(this.f2814c.obtainMessage(3, aVar.f2817a), (1 << i10) * 1000);
            } else {
                aVar.f2820d.size();
                Objects.toString(aVar.f2817a);
                aVar.f2820d.clear();
            }
        }

        private void j() {
            Set setC = p.c(this.f2812a);
            if (setC.equals(this.f2816e)) {
                return;
            }
            this.f2816e = setC;
            List<ResolveInfo> listQueryIntentServices = this.f2812a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setC.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName.toString();
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f2815d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    this.f2815d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f2815d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    b((a) entry.getValue());
                    it.remove();
                }
            }
        }

        public void h(e eVar) {
            this.f2814c.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((e) message.obj);
                return true;
            }
            if (i10 == 1) {
                c cVar = (c) message.obj;
                e(cVar.f2810a, cVar.f2811b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2814c.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2814c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface e {
        void a(f.a aVar);
    }

    private p(Context context) {
        this.f2804a = context;
        this.f2805b = (NotificationManager) context.getSystemService("notification");
    }

    public static p b(Context context) {
        return new p(context);
    }

    public static Set c(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f2799c) {
            if (string != null) {
                try {
                    if (!string.equals(f2800d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f2801e = hashSet;
                        f2800d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f2801e;
        }
        return set;
    }

    private void f(e eVar) {
        synchronized (f2802f) {
            try {
                if (f2803g == null) {
                    f2803g = new d(this.f2804a.getApplicationContext());
                }
                f2803g.h(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean g(Notification notification) {
        Bundle bundleA = m.a(notification);
        return bundleA != null && bundleA.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        return a.a(this.f2805b);
    }

    public void d(int i10, Notification notification) {
        e(null, i10, notification);
    }

    public void e(String str, int i10, Notification notification) {
        if (!g(notification)) {
            this.f2805b.notify(str, i10, notification);
        } else {
            f(new b(this.f2804a.getPackageName(), i10, str, notification));
            this.f2805b.cancel(str, i10);
        }
    }
}
