package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e0 extends androidx.work.h0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f5660j = androidx.work.t.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e1 f5661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExistingWorkPolicy f5663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f5665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f5666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f5667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.w f5669i;

    public e0(e1 e1Var, List list) {
        this(e1Var, null, ExistingWorkPolicy.KEEP, list, null);
    }

    public static /* synthetic */ z7.m a(e0 e0Var) {
        e0Var.getClass();
        androidx.work.impl.utils.k.b(e0Var);
        return z7.m.f18828a;
    }

    private static boolean j(e0 e0Var, Set set) {
        set.addAll(e0Var.d());
        Set setM = m(e0Var);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setM.contains((String) it.next())) {
                return true;
            }
        }
        List listF = e0Var.f();
        if (listF != null && !listF.isEmpty()) {
            Iterator it2 = listF.iterator();
            while (it2.hasNext()) {
                if (j((e0) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(e0Var.d());
        return false;
    }

    public static Set m(e0 e0Var) {
        HashSet hashSet = new HashSet();
        List listF = e0Var.f();
        if (listF != null && !listF.isEmpty()) {
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((e0) it.next()).d());
            }
        }
        return hashSet;
    }

    public androidx.work.w b() {
        if (this.f5668h) {
            androidx.work.t.e().k(f5660j, "Already enqueued work ids (" + TextUtils.join(", ", this.f5665e) + ")");
        } else {
            this.f5669i = androidx.work.a0.c(this.f5661a.m().o(), "EnqueueRunnable_" + c().name(), this.f5661a.v().c(), new m8.a() { // from class: androidx.work.impl.d0
                @Override // m8.a
                public final Object invoke() {
                    return e0.a(this.f5657a);
                }
            });
        }
        return this.f5669i;
    }

    public ExistingWorkPolicy c() {
        return this.f5663c;
    }

    public List d() {
        return this.f5665e;
    }

    public String e() {
        return this.f5662b;
    }

    public List f() {
        return this.f5667g;
    }

    public List g() {
        return this.f5664d;
    }

    public e1 h() {
        return this.f5661a;
    }

    public boolean i() {
        return j(this, new HashSet());
    }

    public boolean k() {
        return this.f5668h;
    }

    public void l() {
        this.f5668h = true;
    }

    public e0(e1 e1Var, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(e1Var, str, existingWorkPolicy, list, null);
    }

    public e0(e1 e1Var, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.f5661a = e1Var;
        this.f5662b = str;
        this.f5663c = existingWorkPolicy;
        this.f5664d = list;
        this.f5667g = list2;
        this.f5665e = new ArrayList(list.size());
        this.f5666f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f5666f.addAll(((e0) it.next()).f5666f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && ((androidx.work.j0) list.get(i10)).d().h() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strB = ((androidx.work.j0) list.get(i10)).b();
            this.f5665e.add(strB);
            this.f5666f.add(strB);
        }
    }
}
