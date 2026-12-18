package s;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.b f17211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComponentName f17212b;

    b(e.b bVar, ComponentName componentName) {
        this.f17211a = bVar;
        this.f17212b = componentName;
    }

    public static boolean a(Context context, String str, d dVar) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, dVar, 33);
    }

    public static boolean b(Context context, String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return a(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    public e c(s.a aVar) {
        BinderC0240b binderC0240b = new BinderC0240b(aVar);
        try {
            if (this.f17211a.Y(binderC0240b)) {
                return new e(this.f17211a, binderC0240b, this.f17212b);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public boolean d(long j10) {
        try {
            return this.f17211a.y(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17213a;

        a(Context context) {
            this.f17213a = context;
        }

        @Override // s.d
        public final void a(ComponentName componentName, b bVar) {
            bVar.d(0L);
            this.f17213a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class BinderC0240b extends e.a.AbstractBinderC0159a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f17214h = new Handler(Looper.getMainLooper());

        BinderC0240b(s.a aVar) {
        }

        @Override // e.a
        public void e0(Bundle bundle) {
        }

        @Override // e.a
        public void O(String str, Bundle bundle) {
        }

        @Override // e.a
        public void R(int i10, Bundle bundle) {
        }

        @Override // e.a
        public void b0(String str, Bundle bundle) {
        }

        @Override // e.a
        public void g0(int i10, Uri uri, boolean z10, Bundle bundle) {
        }
    }
}
