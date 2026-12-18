package androidx.work.multiprocess;

import android.content.Context;
import android.content.ServiceConnection;
import androidx.work.d0;
import androidx.work.impl.e1;
import androidx.work.t;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerClient extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f5902i = t.i("RemoteWorkManagerClient");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q.a f5903j = new q.a() { // from class: androidx.work.multiprocess.i
        @Override // q.a
        public final Object apply(Object obj) {
            return RemoteWorkManagerClient.a((byte[]) obj);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f5904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e1 f5905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f5906c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f5908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f5909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f5910g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f5907d = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f5911h = new b(this);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements ServiceConnection {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f5912c = t.i("SessionHandler");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RemoteWorkManagerClient f5913a;

        public b(RemoteWorkManagerClient remoteWorkManagerClient) {
            this.f5913a = remoteWorkManagerClient;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5913a.c();
            synchronized (this.f5913a.d()) {
                this.f5913a.c();
                this.f5913a.b();
            }
        }
    }

    public RemoteWorkManagerClient(Context context, e1 e1Var) {
        this.f5904a = context.getApplicationContext();
        this.f5905b = e1Var;
        this.f5906c = e1Var.v().c();
        this.f5909f = e1Var.m().k();
        this.f5910g = e1Var.m().l();
    }

    public static /* synthetic */ Void a(byte[] bArr) {
        return null;
    }

    public a b() {
        return null;
    }

    public long c() {
        return this.f5908e;
    }

    public Object d() {
        return this.f5907d;
    }
}
