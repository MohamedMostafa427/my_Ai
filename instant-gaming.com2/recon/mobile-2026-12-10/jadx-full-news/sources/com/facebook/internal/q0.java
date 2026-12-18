package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f8216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f8217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f8219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f8224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8225k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(message, "message");
                    q0.this.c(message);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(Bundle bundle);
    }

    public q0(Context context, int i10, int i11, int i12, String applicationId, String redirectURI, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(applicationId, "applicationId");
        kotlin.jvm.internal.k.f(redirectURI, "redirectURI");
        Context applicationContext = context.getApplicationContext();
        this.f8215a = applicationContext != null ? applicationContext : context;
        this.f8220f = i10;
        this.f8221g = i11;
        this.f8222h = applicationId;
        this.f8223i = redirectURI;
        this.f8224j = i12;
        this.f8225k = str;
        this.f8216b = new a();
    }

    private final void a(Bundle bundle) {
        if (this.f8218d) {
            this.f8218d = false;
            b bVar = this.f8217c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private final void e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f8222h);
        String str = this.f8225k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        String str2 = this.f8223i;
        if (str2 != null) {
            bundle.putString("com.facebook.platform.extra.REDIRECT_URI", str2);
        }
        d(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f8220f);
        messageObtain.arg1 = this.f8224j;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f8216b);
        try {
            Messenger messenger = this.f8219e;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public final void b() {
        this.f8218d = false;
    }

    protected final void c(Message message) {
        kotlin.jvm.internal.k.f(message, "message");
        if (message.what == this.f8221g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f8215a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(Bundle bundle);

    public final void f(b bVar) {
        this.f8217c = bVar;
    }

    public final boolean g() {
        synchronized (this) {
            boolean z10 = false;
            if (this.f8218d) {
                return false;
            }
            if (p0.y(this.f8224j) == -1) {
                return false;
            }
            Intent intentO = p0.o(this.f8215a);
            if (intentO != null) {
                z10 = true;
                this.f8218d = true;
                this.f8215a.bindService(intentO, this, 1);
            }
            return z10;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(service, "service");
        this.f8219e = new Messenger(service);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.k.f(name, "name");
        this.f8219e = null;
        try {
            this.f8215a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
