package androidx.work.multiprocess;

import android.os.RemoteException;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f5921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f5922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ListenableFuture f5923c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f5924c = t.i("ListenableCallbackRbl");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f5925a;

        public a(d dVar) {
            this.f5925a = dVar;
        }

        public static void a(c cVar, Throwable th) {
            try {
                cVar.z(th.getMessage());
            } catch (RemoteException e10) {
                t.e().d(f5924c, "Unable to notify failures in operation", e10);
            }
        }

        public static void b(c cVar, byte[] bArr) {
            try {
                cVar.V(bArr);
            } catch (RemoteException e10) {
                t.e().d(f5924c, "Unable to notify successful operation", e10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object obj = this.f5925a.f5923c.get();
                d dVar = this.f5925a;
                b(dVar.f5922b, dVar.b(obj));
            } catch (Throwable th) {
                a(this.f5925a.f5922b, th);
            }
        }
    }

    public d(Executor executor, c cVar, ListenableFuture listenableFuture) {
        this.f5921a = executor;
        this.f5922b = cVar;
        this.f5923c = listenableFuture;
    }

    public void a() {
        this.f5923c.addListener(new a(this), this.f5921a);
    }

    public abstract byte[] b(Object obj);
}
