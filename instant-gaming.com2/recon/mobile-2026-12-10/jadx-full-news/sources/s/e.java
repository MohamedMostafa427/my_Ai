package s;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17224a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.b f17225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f17226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ComponentName f17227d;

    e(e.b bVar, e.a aVar, ComponentName componentName) {
        this.f17225b = bVar;
        this.f17226c = aVar;
        this.f17227d = componentName;
    }

    IBinder a() {
        return this.f17226c.asBinder();
    }

    ComponentName b() {
        return this.f17227d;
    }

    public boolean c(Uri uri, Bundle bundle, List list) {
        try {
            return this.f17225b.u(this.f17226c, uri, bundle, list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
