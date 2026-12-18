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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f8236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f8237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f8239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f8240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f8244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8245k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                    kotlin.jvm.internal.j.f(message, "message");
                    r0.this.c(message);
                } catch (Throwable th) {
                    m4.a.b(th, this);
                }
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a(Bundle bundle);
    }

    public r0(Context context, int i10, int i11, int i12, String applicationId, String redirectURI, String str) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(applicationId, "applicationId");
        kotlin.jvm.internal.j.f(redirectURI, "redirectURI");
        Context applicationContext = context.getApplicationContext();
        this.f8235a = applicationContext != null ? applicationContext : context;
        this.f8240f = i10;
        this.f8241g = i11;
        this.f8242h = applicationId;
        this.f8243i = redirectURI;
        this.f8244j = i12;
        this.f8245k = str;
        this.f8236b = new a();
    }

    private final void a(Bundle bundle) {
        if (this.f8238d) {
            this.f8238d = false;
            b bVar = this.f8237c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private final void e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f8242h);
        String str = this.f8245k;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        String str2 = this.f8243i;
        if (str2 != null) {
            bundle.putString("com.facebook.platform.extra.REDIRECT_URI", str2);
        }
        d(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f8240f);
        messageObtain.arg1 = this.f8244j;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f8236b);
        try {
            Messenger messenger = this.f8239e;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public final void b() {
        this.f8238d = false;
    }

    protected final void c(Message message) {
        kotlin.jvm.internal.j.f(message, "message");
        if (message.what == this.f8241g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f8235a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(Bundle bundle);

    public final void f(b bVar) {
        this.f8237c = bVar;
    }

    public final boolean g() {
        synchronized (this) {
            boolean z10 = false;
            if (this.f8238d) {
                return false;
            }
            if (q0.y(this.f8244j) == -1) {
                return false;
            }
            Intent intentO = q0.o(this.f8235a);
            if (intentO != null) {
                z10 = true;
                this.f8238d = true;
                this.f8235a.bindService(intentO, this, 1);
            }
            return z10;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(service, "service");
        this.f8239e = new Messenger(service);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.j.f(name, "name");
        this.f8239e = null;
        try {
            this.f8235a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
