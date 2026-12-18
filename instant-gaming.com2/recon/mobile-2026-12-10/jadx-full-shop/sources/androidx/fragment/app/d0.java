package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends androidx.lifecycle.o0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final androidx.lifecycle.p0.c f3712i = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3716e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f3713b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f3714c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f3715d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3717f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3718g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3719h = false;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements androidx.lifecycle.p0.c {
        a() {
        }

        @Override // androidx.lifecycle.p0.c
        public androidx.lifecycle.o0 a(Class cls) {
            return new d0(true);
        }
    }

    d0(boolean z10) {
        this.f3716e = z10;
    }

    private void h(String str, boolean z10) {
        d0 d0Var = (d0) this.f3714c.get(str);
        if (d0Var != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(d0Var.f3714c.keySet());
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    d0Var.g((String) obj, true);
                }
            }
            d0Var.d();
            this.f3714c.remove(str);
        }
        androidx.lifecycle.q0 q0Var = (androidx.lifecycle.q0) this.f3715d.get(str);
        if (q0Var != null) {
            q0Var.a();
            this.f3715d.remove(str);
        }
    }

    static d0 k(androidx.lifecycle.q0 q0Var) {
        return (d0) new androidx.lifecycle.p0(q0Var, f3712i).a(d0.class);
    }

    @Override // androidx.lifecycle.o0
    protected void d() {
        if (FragmentManager.H0(3)) {
            toString();
        }
        this.f3717f = true;
    }

    void e(Fragment fragment) {
        if (this.f3719h) {
            FragmentManager.H0(2);
        } else {
            if (this.f3713b.containsKey(fragment.mWho)) {
                return;
            }
            this.f3713b.put(fragment.mWho, fragment);
            if (FragmentManager.H0(2)) {
                fragment.toString();
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d0.class == obj.getClass()) {
            d0 d0Var = (d0) obj;
            if (this.f3713b.equals(d0Var.f3713b) && this.f3714c.equals(d0Var.f3714c) && this.f3715d.equals(d0Var.f3715d)) {
                return true;
            }
        }
        return false;
    }

    void f(Fragment fragment, boolean z10) {
        if (FragmentManager.H0(3)) {
            Objects.toString(fragment);
        }
        h(fragment.mWho, z10);
    }

    void g(String str, boolean z10) {
        FragmentManager.H0(3);
        h(str, z10);
    }

    public int hashCode() {
        return (((this.f3713b.hashCode() * 31) + this.f3714c.hashCode()) * 31) + this.f3715d.hashCode();
    }

    Fragment i(String str) {
        return (Fragment) this.f3713b.get(str);
    }

    d0 j(Fragment fragment) {
        d0 d0Var = (d0) this.f3714c.get(fragment.mWho);
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this.f3716e);
        this.f3714c.put(fragment.mWho, d0Var2);
        return d0Var2;
    }

    Collection l() {
        return new ArrayList(this.f3713b.values());
    }

    androidx.lifecycle.q0 m(Fragment fragment) {
        androidx.lifecycle.q0 q0Var = (androidx.lifecycle.q0) this.f3715d.get(fragment.mWho);
        if (q0Var != null) {
            return q0Var;
        }
        androidx.lifecycle.q0 q0Var2 = new androidx.lifecycle.q0();
        this.f3715d.put(fragment.mWho, q0Var2);
        return q0Var2;
    }

    boolean n() {
        return this.f3717f;
    }

    void o(Fragment fragment) {
        if (this.f3719h) {
            FragmentManager.H0(2);
        } else {
            if (this.f3713b.remove(fragment.mWho) == null || !FragmentManager.H0(2)) {
                return;
            }
            fragment.toString();
        }
    }

    void p(boolean z10) {
        this.f3719h = z10;
    }

    boolean q(Fragment fragment) {
        if (this.f3713b.containsKey(fragment.mWho)) {
            return this.f3716e ? this.f3717f : !this.f3718g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f3713b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f3714c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f3715d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
