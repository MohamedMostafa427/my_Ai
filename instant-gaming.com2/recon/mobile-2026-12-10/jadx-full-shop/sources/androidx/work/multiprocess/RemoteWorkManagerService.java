package androidx.work.multiprocess;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerService extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f5914c = t.i("RemoteWorkManagerService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IBinder f5915a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        t.e().f(f5914c, "Binding to RemoteWorkManager");
        return this.f5915a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f5915a = new j(this);
    }
}
