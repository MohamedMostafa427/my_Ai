package j2;

import androidx.work.d0;
import androidx.work.impl.u;
import androidx.work.t;
import java.util.HashMap;
import java.util.Map;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f14098e = t.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u f14099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f14100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.a f14101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14102d = new HashMap();

    /* JADX INFO: renamed from: j2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class RunnableC0183a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f14103a;

        RunnableC0183a(m0 m0Var) {
            this.f14103a = m0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.e().a(a.f14098e, "Scheduling work " + this.f14103a.f15707a);
            a.this.f14099a.b(this.f14103a);
        }
    }

    public a(u uVar, d0 d0Var, androidx.work.a aVar) {
        this.f14099a = uVar;
        this.f14100b = d0Var;
        this.f14101c = aVar;
    }

    public void a(m0 m0Var, long j10) {
        Runnable runnable = (Runnable) this.f14102d.remove(m0Var.f15707a);
        if (runnable != null) {
            this.f14100b.b(runnable);
        }
        RunnableC0183a runnableC0183a = new RunnableC0183a(m0Var);
        this.f14102d.put(m0Var.f15707a, runnableC0183a);
        this.f14100b.a(j10 - this.f14101c.currentTimeMillis(), runnableC0183a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f14102d.remove(str);
        if (runnable != null) {
            this.f14100b.b(runnable);
        }
    }
}
