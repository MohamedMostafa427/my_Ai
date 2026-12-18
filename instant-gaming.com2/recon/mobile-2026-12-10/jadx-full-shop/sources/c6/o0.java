package c6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q0 f6427a;

    /* synthetic */ o0(q0 q0Var, p0 p0Var) {
        this.f6427a = q0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6427a.f6431b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f6427a.c().post(new m0(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f6427a.f6431b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f6427a.c().post(new n0(this));
    }
}
