package s;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17240a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.b f17241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f17242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ComponentName f17243d;

    e(e.b bVar, e.a aVar, ComponentName componentName) {
        this.f17241b = bVar;
        this.f17242c = aVar;
        this.f17243d = componentName;
    }

    IBinder a() {
        return this.f17242c.asBinder();
    }

    ComponentName b() {
        return this.f17243d;
    }

    public boolean c(Uri uri, Bundle bundle, List list) {
        try {
            return this.f17241b.u(this.f17242c, uri, bundle, list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
