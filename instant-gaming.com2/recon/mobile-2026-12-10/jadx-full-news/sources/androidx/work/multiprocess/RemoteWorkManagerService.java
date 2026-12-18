package androidx.work.multiprocess;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerService extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f5919c = t.i("RemoteWorkManagerService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IBinder f5920a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        t.e().f(f5919c, "Binding to RemoteWorkManager");
        return this.f5920a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f5920a = new j(this);
    }
}
