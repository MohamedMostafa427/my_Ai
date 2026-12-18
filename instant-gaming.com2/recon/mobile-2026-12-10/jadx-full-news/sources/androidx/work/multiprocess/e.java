package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f5931e = t.i("ListenableWorkerImplClient");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f5932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f5933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5934c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5935d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a implements ServiceConnection {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f5936b = t.i("ListenableWorkerImplSession");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.work.impl.utils.futures.a f5937a = androidx.work.impl.utils.futures.a.q();

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            t.e().k(f5936b, "Binding died");
            this.f5937a.o(new RuntimeException("Binding died"));
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            t.e().c(f5936b, "Unable to bind to service");
            this.f5937a.o(new RuntimeException("Cannot bind to service " + componentName));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            t.e().a(f5936b, "Service connected");
            this.f5937a.n(androidx.work.multiprocess.a.AbstractBinderC0080a.q0(iBinder));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            t.e().k(f5936b, "Service disconnected");
            this.f5937a.o(new RuntimeException("Service disconnected"));
        }
    }

    public e(Context context, Executor executor) {
        this.f5932a = context;
        this.f5933b = executor;
    }

    private static void d(a aVar, Throwable th) {
        t.e().d(f5931e, "Unable to bind to service", th);
        aVar.f5937a.o(th);
    }

    public ListenableFuture a(ComponentName componentName, f fVar) {
        return b(c(componentName), fVar);
    }

    public ListenableFuture b(ListenableFuture listenableFuture, f fVar) {
        return RemoteExecuteKt.a(this.f5933b, listenableFuture, fVar);
    }

    public ListenableFuture c(ComponentName componentName) {
        androidx.work.impl.utils.futures.a aVar;
        synchronized (this.f5934c) {
            try {
                if (this.f5935d == null) {
                    t.e().a(f5931e, "Binding to " + componentName.getPackageName() + ", " + componentName.getClassName());
                    this.f5935d = new a();
                    try {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        if (!this.f5932a.bindService(intent, this.f5935d, 1)) {
                            d(this.f5935d, new RuntimeException("Unable to bind to service"));
                        }
                    } catch (Throwable th) {
                        d(this.f5935d, th);
                    }
                }
                aVar = this.f5935d.f5937a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public void e() {
        synchronized (this.f5934c) {
            try {
                a aVar = this.f5935d;
                if (aVar != null) {
                    this.f5932a.unbindService(aVar);
                    this.f5935d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
