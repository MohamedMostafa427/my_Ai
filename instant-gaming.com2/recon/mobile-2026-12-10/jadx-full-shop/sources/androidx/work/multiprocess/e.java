package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f5926e = t.i("ListenableWorkerImplClient");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f5927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f5928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5929c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5930d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements ServiceConnection {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f5931b = t.i("ListenableWorkerImplSession");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.work.impl.utils.futures.a f5932a = androidx.work.impl.utils.futures.a.q();

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            t.e().k(f5931b, "Binding died");
            this.f5932a.o(new RuntimeException("Binding died"));
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            t.e().c(f5931b, "Unable to bind to service");
            this.f5932a.o(new RuntimeException("Cannot bind to service " + componentName));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            t.e().a(f5931b, "Service connected");
            this.f5932a.n(androidx.work.multiprocess.a.AbstractBinderC0080a.q0(iBinder));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            t.e().k(f5931b, "Service disconnected");
            this.f5932a.o(new RuntimeException("Service disconnected"));
        }
    }

    public e(Context context, Executor executor) {
        this.f5927a = context;
        this.f5928b = executor;
    }

    private static void d(a aVar, Throwable th) {
        t.e().d(f5926e, "Unable to bind to service", th);
        aVar.f5932a.o(th);
    }

    public ListenableFuture a(ComponentName componentName, f fVar) {
        return b(c(componentName), fVar);
    }

    public ListenableFuture b(ListenableFuture listenableFuture, f fVar) {
        return RemoteExecuteKt.a(this.f5928b, listenableFuture, fVar);
    }

    public ListenableFuture c(ComponentName componentName) {
        androidx.work.impl.utils.futures.a aVar;
        synchronized (this.f5929c) {
            try {
                if (this.f5930d == null) {
                    t.e().a(f5926e, "Binding to " + componentName.getPackageName() + ", " + componentName.getClassName());
                    this.f5930d = new a();
                    try {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        if (!this.f5927a.bindService(intent, this.f5930d, 1)) {
                            d(this.f5930d, new RuntimeException("Unable to bind to service"));
                        }
                    } catch (Throwable th) {
                        d(this.f5930d, th);
                    }
                }
                aVar = this.f5930d.f5932a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public void e() {
        synchronized (this.f5929c) {
            try {
                a aVar = this.f5930d;
                if (aVar != null) {
                    this.f5927a.unbindService(aVar);
                    this.f5930d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
