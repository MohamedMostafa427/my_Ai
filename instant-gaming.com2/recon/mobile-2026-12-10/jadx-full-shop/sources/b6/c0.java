package b6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d0 f6135a;

    /* synthetic */ c0(d0 d0Var, b0 b0Var) {
        this.f6135a = d0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6135a.f6138b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        d0 d0Var = this.f6135a;
        d0Var.c().post(new z(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f6135a.f6138b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        d0 d0Var = this.f6135a;
        d0Var.c().post(new a0(this));
    }
}
