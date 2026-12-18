package androidx.work.multiprocess;

import android.os.RemoteException;
import androidx.work.t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f5926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f5927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ListenableFuture f5928c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f5929c = t.i("ListenableCallbackRbl");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f5930a;

        public a(d dVar) {
            this.f5930a = dVar;
        }

        public static void a(c cVar, Throwable th) {
            try {
                cVar.z(th.getMessage());
            } catch (RemoteException e10) {
                t.e().d(f5929c, "Unable to notify failures in operation", e10);
            }
        }

        public static void b(c cVar, byte[] bArr) {
            try {
                cVar.V(bArr);
            } catch (RemoteException e10) {
                t.e().d(f5929c, "Unable to notify successful operation", e10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Object obj = this.f5930a.f5928c.get();
                d dVar = this.f5930a;
                b(dVar.f5927b, dVar.b(obj));
            } catch (Throwable th) {
                a(this.f5930a.f5927b, th);
            }
        }
    }

    public d(Executor executor, c cVar, ListenableFuture listenableFuture) {
        this.f5926a = executor;
        this.f5927b = cVar;
        this.f5928c = listenableFuture;
    }

    public void a() {
        this.f5928c.addListener(new a(this), this.f5926a);
    }

    public abstract byte[] b(Object obj);
}
