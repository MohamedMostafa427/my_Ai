package j2;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkInfo;
import androidx.work.d0;
import androidx.work.impl.a1;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.h;
import androidx.work.impl.e;
import androidx.work.impl.s;
import androidx.work.impl.u;
import androidx.work.impl.utils.g0;
import androidx.work.impl.y;
import androidx.work.impl.z;
import androidx.work.t;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlinx.coroutines.u1;
import l2.m;
import n2.m0;
import n2.s1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements u, h, e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14122s = t.i("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14123a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j2.a f14125e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14126h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s f14129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a1 f14130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.work.b f14131m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Boolean f14133o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final WorkConstraintsTracker f14134p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o2.b f14135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f14136r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14124c = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f14127i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f14128j = z.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f14132n = new HashMap();

    /* JADX INFO: renamed from: j2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0185b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f14137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f14138b;

        private C0185b(int i10, long j10) {
            this.f14137a = i10;
            this.f14138b = j10;
        }
    }

    public b(Context context, androidx.work.b bVar, m mVar, s sVar, a1 a1Var, o2.b bVar2) {
        this.f14123a = context;
        d0 d0VarL = bVar.l();
        this.f14125e = new j2.a(this, d0VarL, bVar.a());
        this.f14136r = new d(d0VarL, a1Var);
        this.f14135q = bVar2;
        this.f14134p = new WorkConstraintsTracker(mVar);
        this.f14131m = bVar;
        this.f14129k = sVar;
        this.f14130l = a1Var;
    }

    private void f() {
        this.f14133o = Boolean.valueOf(g0.b(this.f14123a, this.f14131m));
    }

    private void g() {
        if (this.f14126h) {
            return;
        }
        this.f14129k.e(this);
        this.f14126h = true;
    }

    private void h(n2.z zVar) {
        u1 u1Var;
        synchronized (this.f14127i) {
            u1Var = (u1) this.f14124c.remove(zVar);
        }
        if (u1Var != null) {
            t.e().a(f14122s, "Stopping tracking for " + zVar);
            u1Var.d(null);
        }
    }

    private long i(m0 m0Var) {
        long jMax;
        synchronized (this.f14127i) {
            try {
                n2.z zVarA = s1.a(m0Var);
                C0185b c0185b = (C0185b) this.f14132n.get(zVarA);
                if (c0185b == null) {
                    c0185b = new C0185b(m0Var.f15733k, this.f14131m.a().currentTimeMillis());
                    this.f14132n.put(zVarA, c0185b);
                }
                jMax = c0185b.f14138b + (((long) Math.max((m0Var.f15733k - c0185b.f14137a) - 5, 0)) * 30000);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jMax;
    }

    @Override // androidx.work.impl.constraints.h
    public void a(m0 m0Var, androidx.work.impl.constraints.b bVar) {
        n2.z zVarA = s1.a(m0Var);
        if (bVar instanceof androidx.work.impl.constraints.b.a) {
            if (this.f14128j.e(zVarA)) {
                return;
            }
            t.e().a(f14122s, "Constraints met: Scheduling work ID " + zVarA);
            y yVarB = this.f14128j.b(zVarA);
            this.f14136r.c(yVarB);
            this.f14130l.b(yVarB);
            return;
        }
        t.e().a(f14122s, "Constraints not met: Cancelling work ID " + zVarA);
        y yVarC = this.f14128j.c(zVarA);
        if (yVarC != null) {
            this.f14136r.b(yVarC);
            this.f14130l.d(yVarC, ((androidx.work.impl.constraints.b.C0078b) bVar).a());
        }
    }

    @Override // androidx.work.impl.u
    public void b(m0... m0VarArr) {
        if (this.f14133o == null) {
            f();
        }
        if (!this.f14133o.booleanValue()) {
            t.e().f(f14122s, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<m0> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (m0 m0Var : m0VarArr) {
            if (!this.f14128j.e(s1.a(m0Var))) {
                long jMax = Math.max(m0Var.c(), i(m0Var));
                long jCurrentTimeMillis = this.f14131m.a().currentTimeMillis();
                if (m0Var.f15724b == WorkInfo.State.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        j2.a aVar = this.f14125e;
                        if (aVar != null) {
                            aVar.a(m0Var, jMax);
                        }
                    } else if (m0Var.m()) {
                        androidx.work.d dVar = m0Var.f15732j;
                        if (dVar.j()) {
                            t.e().a(f14122s, "Ignoring " + m0Var + ". Requires device idle.");
                        } else if (dVar.g()) {
                            t.e().a(f14122s, "Ignoring " + m0Var + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(m0Var);
                            hashSet2.add(m0Var.f15723a);
                        }
                    } else if (!this.f14128j.e(s1.a(m0Var))) {
                        t.e().a(f14122s, "Starting work for " + m0Var.f15723a);
                        y yVarF = this.f14128j.f(m0Var);
                        this.f14136r.c(yVarF);
                        this.f14130l.b(yVarF);
                    }
                }
            }
        }
        synchronized (this.f14127i) {
            try {
                if (!hashSet.isEmpty()) {
                    t.e().a(f14122s, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (m0 m0Var2 : hashSet) {
                        n2.z zVarA = s1.a(m0Var2);
                        if (!this.f14124c.containsKey(zVarA)) {
                            this.f14124c.put(zVarA, WorkConstraintsTrackerKt.c(this.f14134p, m0Var2, this.f14135q.a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.e
    public void c(n2.z zVar, boolean z10) {
        y yVarC = this.f14128j.c(zVar);
        if (yVarC != null) {
            this.f14136r.b(yVarC);
        }
        h(zVar);
        if (z10) {
            return;
        }
        synchronized (this.f14127i) {
            this.f14132n.remove(zVar);
        }
    }

    @Override // androidx.work.impl.u
    public boolean d() {
        return false;
    }

    @Override // androidx.work.impl.u
    public void e(String str) {
        if (this.f14133o == null) {
            f();
        }
        if (!this.f14133o.booleanValue()) {
            t.e().f(f14122s, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        t.e().a(f14122s, "Cancelling work ID " + str);
        j2.a aVar = this.f14125e;
        if (aVar != null) {
            aVar.b(str);
        }
        for (y yVar : this.f14128j.remove(str)) {
            this.f14136r.b(yVar);
            this.f14130l.e(yVar);
        }
    }
}
