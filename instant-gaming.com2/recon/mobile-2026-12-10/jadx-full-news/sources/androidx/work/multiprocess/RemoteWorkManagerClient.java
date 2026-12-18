package androidx.work.multiprocess;

import android.content.Context;
import android.content.ServiceConnection;
import androidx.work.d0;
import androidx.work.impl.e1;
import androidx.work.t;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerClient extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f5907i = t.i("RemoteWorkManagerClient");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q.a f5908j = new q.a() { // from class: androidx.work.multiprocess.i
        @Override // q.a
        public final Object apply(Object obj) {
            return RemoteWorkManagerClient.a((byte[]) obj);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f5909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e1 f5910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f5911c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f5913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f5914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f5915g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f5912d = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f5916h = new b(this);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a implements ServiceConnection {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f5917c = t.i("SessionHandler");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RemoteWorkManagerClient f5918a;

        public b(RemoteWorkManagerClient remoteWorkManagerClient) {
            this.f5918a = remoteWorkManagerClient;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5918a.c();
            synchronized (this.f5918a.d()) {
                this.f5918a.c();
                this.f5918a.b();
            }
        }
    }

    public RemoteWorkManagerClient(Context context, e1 e1Var) {
        this.f5909a = context.getApplicationContext();
        this.f5910b = e1Var;
        this.f5911c = e1Var.v().c();
        this.f5914f = e1Var.m().k();
        this.f5915g = e1Var.m().l();
    }

    public static /* synthetic */ Void a(byte[] bArr) {
        return null;
    }

    public a b() {
        return null;
    }

    public long c() {
        return this.f5913e;
    }

    public Object d() {
        return this.f5912d;
    }
}
