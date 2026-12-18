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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.b f17227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComponentName f17228b;

    b(e.b bVar, ComponentName componentName) {
        this.f17227a = bVar;
        this.f17228b = componentName;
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
        BinderC0241b binderC0241b = new BinderC0241b(aVar);
        try {
            if (this.f17227a.Y(binderC0241b)) {
                return new e(this.f17227a, binderC0241b, this.f17228b);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public boolean d(long j10) {
        try {
            return this.f17227a.y(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17229a;

        a(Context context) {
            this.f17229a = context;
        }

        @Override // s.d
        public final void a(ComponentName componentName, b bVar) {
            bVar.d(0L);
            this.f17229a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class BinderC0241b extends e.a.AbstractBinderC0160a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f17230h = new Handler(Looper.getMainLooper());

        BinderC0241b(s.a aVar) {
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
