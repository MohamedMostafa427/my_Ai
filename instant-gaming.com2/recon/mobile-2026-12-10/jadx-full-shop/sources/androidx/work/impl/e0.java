package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e0 extends androidx.work.h0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f5655j = androidx.work.t.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e1 f5656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExistingWorkPolicy f5658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f5660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f5661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f5662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.w f5664i;

    public e0(e1 e1Var, List list) {
        this(e1Var, null, ExistingWorkPolicy.KEEP, list, null);
    }

    public static /* synthetic */ z7.m a(e0 e0Var) {
        e0Var.getClass();
        androidx.work.impl.utils.k.b(e0Var);
        return z7.m.f18844a;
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
        if (this.f5663h) {
            androidx.work.t.e().k(f5655j, "Already enqueued work ids (" + TextUtils.join(", ", this.f5660e) + ")");
        } else {
            this.f5664i = androidx.work.a0.c(this.f5656a.m().o(), "EnqueueRunnable_" + c().name(), this.f5656a.v().c(), new m8.a() { // from class: androidx.work.impl.d0
                @Override // m8.a
                public final Object invoke() {
                    return e0.a(this.f5652a);
                }
            });
        }
        return this.f5664i;
    }

    public ExistingWorkPolicy c() {
        return this.f5658c;
    }

    public List d() {
        return this.f5660e;
    }

    public String e() {
        return this.f5657b;
    }

    public List f() {
        return this.f5662g;
    }

    public List g() {
        return this.f5659d;
    }

    public e1 h() {
        return this.f5656a;
    }

    public boolean i() {
        return j(this, new HashSet());
    }

    public boolean k() {
        return this.f5663h;
    }

    public void l() {
        this.f5663h = true;
    }

    public e0(e1 e1Var, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(e1Var, str, existingWorkPolicy, list, null);
    }

    public e0(e1 e1Var, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.f5656a = e1Var;
        this.f5657b = str;
        this.f5658c = existingWorkPolicy;
        this.f5659d = list;
        this.f5662g = list2;
        this.f5660e = new ArrayList(list.size());
        this.f5661f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f5661f.addAll(((e0) it.next()).f5661f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (existingWorkPolicy == ExistingWorkPolicy.REPLACE && ((androidx.work.j0) list.get(i10)).d().h() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strB = ((androidx.work.j0) list.get(i10)).b();
            this.f5660e.add(strB);
            this.f5661f.add(strB);
        }
    }
}
