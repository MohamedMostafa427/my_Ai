package b6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d0 f6140a;

    /* synthetic */ c0(d0 d0Var, b0 b0Var) {
        this.f6140a = d0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6140a.f6143b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        d0 d0Var = this.f6140a;
        d0Var.c().post(new z(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f6140a.f6143b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        d0 d0Var = this.f6140a;
        d0Var.c().post(new a0(this));
    }
}
