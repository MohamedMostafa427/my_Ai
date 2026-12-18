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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b implements u, h, e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14105s = t.i("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14106a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j2.a f14108e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14109h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s f14112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a1 f14113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.work.b f14114m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Boolean f14116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final WorkConstraintsTracker f14117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o2.b f14118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f14119r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14107c = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f14110i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f14111j = z.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f14115n = new HashMap();

    /* JADX INFO: renamed from: j2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0184b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f14120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f14121b;

        private C0184b(int i10, long j10) {
            this.f14120a = i10;
            this.f14121b = j10;
        }
    }

    public b(Context context, androidx.work.b bVar, m mVar, s sVar, a1 a1Var, o2.b bVar2) {
        this.f14106a = context;
        d0 d0VarL = bVar.l();
        this.f14108e = new j2.a(this, d0VarL, bVar.a());
        this.f14119r = new d(d0VarL, a1Var);
        this.f14118q = bVar2;
        this.f14117p = new WorkConstraintsTracker(mVar);
        this.f14114m = bVar;
        this.f14112k = sVar;
        this.f14113l = a1Var;
    }

    private void f() {
        this.f14116o = Boolean.valueOf(g0.b(this.f14106a, this.f14114m));
    }

    private void g() {
        if (this.f14109h) {
            return;
        }
        this.f14112k.e(this);
        this.f14109h = true;
    }

    private void h(n2.z zVar) {
        u1 u1Var;
        synchronized (this.f14110i) {
            u1Var = (u1) this.f14107c.remove(zVar);
        }
        if (u1Var != null) {
            t.e().a(f14105s, "Stopping tracking for " + zVar);
            u1Var.d(null);
        }
    }

    private long i(m0 m0Var) {
        long jMax;
        synchronized (this.f14110i) {
            try {
                n2.z zVarA = s1.a(m0Var);
                C0184b c0184b = (C0184b) this.f14115n.get(zVarA);
                if (c0184b == null) {
                    c0184b = new C0184b(m0Var.f15717k, this.f14114m.a().currentTimeMillis());
                    this.f14115n.put(zVarA, c0184b);
                }
                jMax = c0184b.f14121b + (((long) Math.max((m0Var.f15717k - c0184b.f14120a) - 5, 0)) * 30000);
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
            if (this.f14111j.e(zVarA)) {
                return;
            }
            t.e().a(f14105s, "Constraints met: Scheduling work ID " + zVarA);
            y yVarB = this.f14111j.b(zVarA);
            this.f14119r.c(yVarB);
            this.f14113l.b(yVarB);
            return;
        }
        t.e().a(f14105s, "Constraints not met: Cancelling work ID " + zVarA);
        y yVarC = this.f14111j.c(zVarA);
        if (yVarC != null) {
            this.f14119r.b(yVarC);
            this.f14113l.d(yVarC, ((androidx.work.impl.constraints.b.C0078b) bVar).a());
        }
    }

    @Override // androidx.work.impl.u
    public void b(m0... m0VarArr) {
        if (this.f14116o == null) {
            f();
        }
        if (!this.f14116o.booleanValue()) {
            t.e().f(f14105s, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<m0> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (m0 m0Var : m0VarArr) {
            if (!this.f14111j.e(s1.a(m0Var))) {
                long jMax = Math.max(m0Var.c(), i(m0Var));
                long jCurrentTimeMillis = this.f14114m.a().currentTimeMillis();
                if (m0Var.f15708b == WorkInfo.State.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        j2.a aVar = this.f14108e;
                        if (aVar != null) {
                            aVar.a(m0Var, jMax);
                        }
                    } else if (m0Var.m()) {
                        androidx.work.d dVar = m0Var.f15716j;
                        if (dVar.j()) {
                            t.e().a(f14105s, "Ignoring " + m0Var + ". Requires device idle.");
                        } else if (dVar.g()) {
                            t.e().a(f14105s, "Ignoring " + m0Var + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(m0Var);
                            hashSet2.add(m0Var.f15707a);
                        }
                    } else if (!this.f14111j.e(s1.a(m0Var))) {
                        t.e().a(f14105s, "Starting work for " + m0Var.f15707a);
                        y yVarF = this.f14111j.f(m0Var);
                        this.f14119r.c(yVarF);
                        this.f14113l.b(yVarF);
                    }
                }
            }
        }
        synchronized (this.f14110i) {
            try {
                if (!hashSet.isEmpty()) {
                    t.e().a(f14105s, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (m0 m0Var2 : hashSet) {
                        n2.z zVarA = s1.a(m0Var2);
                        if (!this.f14107c.containsKey(zVarA)) {
                            this.f14107c.put(zVarA, WorkConstraintsTrackerKt.c(this.f14117p, m0Var2, this.f14118q.a(), this));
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
        y yVarC = this.f14111j.c(zVar);
        if (yVarC != null) {
            this.f14119r.b(yVarC);
        }
        h(zVar);
        if (z10) {
            return;
        }
        synchronized (this.f14110i) {
            this.f14115n.remove(zVar);
        }
    }

    @Override // androidx.work.impl.u
    public boolean d() {
        return false;
    }

    @Override // androidx.work.impl.u
    public void e(String str) {
        if (this.f14116o == null) {
            f();
        }
        if (!this.f14116o.booleanValue()) {
            t.e().f(f14105s, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        t.e().a(f14105s, "Cancelling work ID " + str);
        j2.a aVar = this.f14108e;
        if (aVar != null) {
            aVar.b(str);
        }
        for (y yVar : this.f14111j.remove(str)) {
            this.f14119r.b(yVar);
            this.f14113l.e(yVar);
        }
    }
}
