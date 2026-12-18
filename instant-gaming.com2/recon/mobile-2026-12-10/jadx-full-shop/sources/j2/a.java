package j2;

import androidx.work.d0;
import androidx.work.impl.u;
import androidx.work.t;
import java.util.HashMap;
import java.util.Map;
import n2.m0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f14115e = t.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u f14116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f14117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.a f14118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14119d = new HashMap();

    /* JADX INFO: renamed from: j2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class RunnableC0184a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f14120a;

        RunnableC0184a(m0 m0Var) {
            this.f14120a = m0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.e().a(a.f14115e, "Scheduling work " + this.f14120a.f15723a);
            a.this.f14116a.b(this.f14120a);
        }
    }

    public a(u uVar, d0 d0Var, androidx.work.a aVar) {
        this.f14116a = uVar;
        this.f14117b = d0Var;
        this.f14118c = aVar;
    }

    public void a(m0 m0Var, long j10) {
        Runnable runnable = (Runnable) this.f14119d.remove(m0Var.f15723a);
        if (runnable != null) {
            this.f14117b.b(runnable);
        }
        RunnableC0184a runnableC0184a = new RunnableC0184a(m0Var);
        this.f14119d.put(m0Var.f15723a, runnableC0184a);
        this.f14117b.a(j10 - this.f14118c.currentTimeMillis(), runnableC0184a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f14119d.remove(str);
        if (runnable != null) {
            this.f14117b.b(runnable);
        }
    }
}
