package i6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f13772a;

    /* synthetic */ r(t tVar, s sVar) {
        this.f13772a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f13772a.f13775b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f13772a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f13772a.f13775b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f13772a.c().post(new q(this));
    }
}
