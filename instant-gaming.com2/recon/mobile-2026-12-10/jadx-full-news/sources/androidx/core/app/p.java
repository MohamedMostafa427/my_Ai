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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f2805d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static d f2808g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f2810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2804c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set f2806e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f2807f = new Object();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f2813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f2814d;

        b(String str, int i10, String str2, Notification notification) {
            this.f2811a = str;
            this.f2812b = i10;
            this.f2813c = str2;
            this.f2814d = notification;
        }

        @Override // androidx.core.app.p.e
        public void a(f.a aVar) {
            aVar.f0(this.f2811a, this.f2812b, this.f2813c, this.f2814d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f2811a + ", id:" + this.f2812b + ", tag:" + this.f2813c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f2815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f2816b;

        c(ComponentName componentName, IBinder iBinder) {
            this.f2815a = componentName;
            this.f2816b = iBinder;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f2818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f2819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f2820d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set f2821e = new HashSet();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f2822a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            f.a f2824c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f2823b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque f2825d = new ArrayDeque();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f2826e = 0;

            a(ComponentName componentName) {
                this.f2822a = componentName;
            }
        }

        d(Context context) {
            this.f2817a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f2818b = handlerThread;
            handlerThread.start();
            this.f2819c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f2823b) {
                return true;
            }
            boolean zBindService = this.f2817a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f2822a), this, 33);
            aVar.f2823b = zBindService;
            if (zBindService) {
                aVar.f2826e = 0;
            } else {
                Objects.toString(aVar.f2822a);
                this.f2817a.unbindService(this);
            }
            return aVar.f2823b;
        }

        private void b(a aVar) {
            if (aVar.f2823b) {
                this.f2817a.unbindService(this);
                aVar.f2823b = false;
            }
            aVar.f2824c = null;
        }

        private void c(e eVar) {
            j();
            for (a aVar : this.f2820d.values()) {
                aVar.f2825d.add(eVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = (a) this.f2820d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = (a) this.f2820d.get(componentName);
            if (aVar != null) {
                aVar.f2824c = f.a.AbstractBinderC0162a.q0(iBinder);
                aVar.f2826e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = (a) this.f2820d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(aVar.f2822a);
                aVar.f2825d.size();
            }
            if (aVar.f2825d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f2824c == null) {
                i(aVar);
                return;
            }
            while (true) {
                e eVar = (e) aVar.f2825d.peek();
                if (eVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        eVar.toString();
                    }
                    eVar.a(aVar.f2824c);
                    aVar.f2825d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(aVar.f2822a);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(aVar.f2822a);
                }
            }
            if (aVar.f2825d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f2819c.hasMessages(3, aVar.f2822a)) {
                return;
            }
            int i10 = aVar.f2826e;
            int i11 = i10 + 1;
            aVar.f2826e = i11;
            if (i11 <= 6) {
                this.f2819c.sendMessageDelayed(this.f2819c.obtainMessage(3, aVar.f2822a), (1 << i10) * 1000);
            } else {
                aVar.f2825d.size();
                Objects.toString(aVar.f2822a);
                aVar.f2825d.clear();
            }
        }

        private void j() {
            Set setC = p.c(this.f2817a);
            if (setC.equals(this.f2821e)) {
                return;
            }
            this.f2821e = setC;
            List<ResolveInfo> listQueryIntentServices = this.f2817a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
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
                if (!this.f2820d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    this.f2820d.put(componentName2, new a(componentName2));
                }
            }
            Iterator it = this.f2820d.entrySet().iterator();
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
            this.f2819c.obtainMessage(0, eVar).sendToTarget();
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
                e(cVar.f2815a, cVar.f2816b);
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
            this.f2819c.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f2819c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface e {
        void a(f.a aVar);
    }

    private p(Context context) {
        this.f2809a = context;
        this.f2810b = (NotificationManager) context.getSystemService("notification");
    }

    public static p b(Context context) {
        return new p(context);
    }

    public static Set c(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f2804c) {
            if (string != null) {
                try {
                    if (!string.equals(f2805d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f2806e = hashSet;
                        f2805d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f2806e;
        }
        return set;
    }

    private void f(e eVar) {
        synchronized (f2807f) {
            try {
                if (f2808g == null) {
                    f2808g = new d(this.f2809a.getApplicationContext());
                }
                f2808g.h(eVar);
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
        return a.a(this.f2810b);
    }

    public void d(int i10, Notification notification) {
        e(null, i10, notification);
    }

    public void e(String str, int i10, Notification notification) {
        if (!g(notification)) {
            this.f2810b.notify(str, i10, notification);
        } else {
            f(new b(this.f2809a.getPackageName(), i10, str, notification));
            this.f2810b.cancel(str, i10);
        }
    }
}
