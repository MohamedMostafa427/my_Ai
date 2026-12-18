package i6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class r implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f13789a;

    /* synthetic */ r(t tVar, s sVar) {
        this.f13789a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f13789a.f13792b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f13789a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f13789a.f13792b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f13789a.c().post(new q(this));
    }
}
