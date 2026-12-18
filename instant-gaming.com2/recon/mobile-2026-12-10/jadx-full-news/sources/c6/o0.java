package c6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q0 f6414a;

    /* synthetic */ o0(q0 q0Var, p0 p0Var) {
        this.f6414a = q0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6414a.f6418b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f6414a.c().post(new m0(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f6414a.f6418b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f6414a.c().post(new n0(this));
    }
}
