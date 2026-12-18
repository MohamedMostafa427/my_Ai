package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f3741a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f3742b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f3743c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d0 f3744d;

    g0() {
    }

    void A(d0 d0Var) {
        this.f3744d = d0Var;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f3743c.put(str, bundle) : (Bundle) this.f3743c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f3741a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f3741a) {
            this.f3741a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f3742b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f3742b.get(str) != null;
    }

    void d(int i10) {
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                f0Var.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f3742b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (f0 f0Var : this.f3742b.values()) {
                printWriter.print(str);
                if (f0Var != null) {
                    Fragment fragmentK = f0Var.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f3741a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.f3741a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        f0 f0Var = (f0) this.f3742b.get(str);
        if (f0Var != null) {
            return f0Var.k();
        }
        return null;
    }

    Fragment g(int i10) {
        for (int size = this.f3741a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f3741a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                Fragment fragmentK = f0Var.k();
                if (fragmentK.mFragmentId == i10) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f3741a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f3741a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                Fragment fragmentK = f0Var.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null && (fragmentFindFragmentByWho = f0Var.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f3741a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = (Fragment) this.f3741a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f3741a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f3741a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                arrayList.add(f0Var);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                arrayList.add(f0Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap m() {
        return this.f3743c;
    }

    f0 n(String str) {
        return (f0) this.f3742b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f3741a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f3741a) {
            arrayList = new ArrayList(this.f3741a);
        }
        return arrayList;
    }

    d0 p() {
        return this.f3744d;
    }

    Bundle q(String str) {
        return (Bundle) this.f3743c.get(str);
    }

    void r(f0 f0Var) {
        Fragment fragmentK = f0Var.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f3742b.put(fragmentK.mWho, f0Var);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f3744d.e(fragmentK);
            } else {
                this.f3744d.o(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.H0(2)) {
            fragmentK.toString();
        }
    }

    void s(f0 f0Var) {
        Fragment fragmentK = f0Var.k();
        if (fragmentK.mRetainInstance) {
            this.f3744d.o(fragmentK);
        }
        if (this.f3742b.get(fragmentK.mWho) == f0Var && ((f0) this.f3742b.put(fragmentK.mWho, null)) != null && FragmentManager.H0(2)) {
            fragmentK.toString();
        }
    }

    void t() {
        ArrayList arrayList = this.f3741a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f0 f0Var = (f0) this.f3742b.get(((Fragment) obj).mWho);
            if (f0Var != null) {
                f0Var.m();
            }
        }
        for (f0 f0Var2 : this.f3742b.values()) {
            if (f0Var2 != null) {
                f0Var2.m();
                Fragment fragmentK = f0Var2.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f3743c.containsKey(fragmentK.mWho)) {
                        B(fragmentK.mWho, f0Var2.q());
                    }
                    s(f0Var2);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f3741a) {
            this.f3741a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f3742b.clear();
    }

    void w(List list) {
        this.f3741a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.H0(2)) {
                    fragmentF.toString();
                }
                a(fragmentF);
            }
        }
    }

    void x(HashMap map) {
        this.f3743c.clear();
        this.f3743c.putAll(map);
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f3742b.size());
        for (f0 f0Var : this.f3742b.values()) {
            if (f0Var != null) {
                Fragment fragmentK = f0Var.k();
                B(fragmentK.mWho, f0Var.q());
                arrayList.add(fragmentK.mWho);
                if (FragmentManager.H0(2)) {
                    fragmentK.toString();
                    Objects.toString(fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f3741a) {
            try {
                if (this.f3741a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f3741a.size());
                ArrayList arrayList2 = this.f3741a;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.H0(2)) {
                        fragment.toString();
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
