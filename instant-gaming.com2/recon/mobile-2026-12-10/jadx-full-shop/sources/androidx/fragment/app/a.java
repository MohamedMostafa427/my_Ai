package androidx.fragment.app;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends h0 implements FragmentManager.l {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f3697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f3698u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f3699v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f3700w;

    a(FragmentManager fragmentManager) {
        super(fragmentManager.s0(), fragmentManager.u0() != null ? fragmentManager.u0().f().getClassLoader() : null);
        this.f3699v = -1;
        this.f3700w = false;
        this.f3697t = fragmentManager;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment A(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f3744c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3744c.get(size);
            int i10 = aVar.f3761a;
            if (i10 == 1) {
                arrayList.remove(aVar.f3762b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f3762b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f3762b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f3762b;
                        break;
                    case 10:
                        aVar.f3769i = aVar.f3768h;
                        break;
                }
            } else {
                arrayList.add(aVar.f3762b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.l
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.H0(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f3750i) {
            return true;
        }
        this.f3697t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.h0
    public int g() {
        return s(false);
    }

    @Override // androidx.fragment.app.h0
    public int h() {
        return s(true);
    }

    @Override // androidx.fragment.app.h0
    public void i() {
        l();
        this.f3697t.a0(this, false);
    }

    @Override // androidx.fragment.app.h0
    public void j() {
        l();
        this.f3697t.a0(this, true);
    }

    @Override // androidx.fragment.app.h0
    public h0 k(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f3697t) {
            return super.k(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.h0
    void m(int i10, Fragment fragment, String str, int i11) {
        super.m(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f3697t;
    }

    @Override // androidx.fragment.app.h0
    public h0 n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f3697t) {
            return super.n(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void r(int i10) {
        if (this.f3750i) {
            if (FragmentManager.H0(2)) {
                toString();
            }
            int size = this.f3744c.size();
            for (int i11 = 0; i11 < size; i11++) {
                h0.a aVar = (h0.a) this.f3744c.get(i11);
                Fragment fragment = aVar.f3762b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.H0(2)) {
                        Objects.toString(aVar.f3762b);
                        int i12 = aVar.f3762b.mBackStackNesting;
                    }
                }
            }
        }
    }

    int s(boolean z10) {
        if (this.f3698u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.H0(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
            t("  ", printWriter);
            printWriter.close();
        }
        this.f3698u = true;
        if (this.f3750i) {
            this.f3699v = this.f3697t.k();
        } else {
            this.f3699v = -1;
        }
        this.f3697t.X(this, z10);
        return this.f3699v;
    }

    public void t(String str, PrintWriter printWriter) {
        u(str, printWriter, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3699v >= 0) {
            sb.append(" #");
            sb.append(this.f3699v);
        }
        if (this.f3752k != null) {
            sb.append(" ");
            sb.append(this.f3752k);
        }
        sb.append("}");
        return sb.toString();
    }

    public void u(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3752k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3699v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3698u);
            if (this.f3749h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3749h));
            }
            if (this.f3745d != 0 || this.f3746e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3745d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3746e));
            }
            if (this.f3747f != 0 || this.f3748g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3747f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3748g));
            }
            if (this.f3753l != 0 || this.f3754m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3753l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3754m);
            }
            if (this.f3755n != 0 || this.f3756o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3755n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3756o);
            }
        }
        if (this.f3744c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f3744c.size();
        for (int i10 = 0; i10 < size; i10++) {
            h0.a aVar = (h0.a) this.f3744c.get(i10);
            switch (aVar.f3761a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f3761a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f3762b);
            if (z10) {
                if (aVar.f3764d != 0 || aVar.f3765e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3764d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3765e));
                }
                if (aVar.f3766f != 0 || aVar.f3767g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3766f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3767g));
                }
            }
        }
    }

    void v() {
        int size = this.f3744c.size();
        for (int i10 = 0; i10 < size; i10++) {
            h0.a aVar = (h0.a) this.f3744c.get(i10);
            Fragment fragment = aVar.f3762b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3700w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f3749h);
                fragment.setSharedElementNames(this.f3757p, this.f3758q);
            }
            switch (aVar.f3761a) {
                case 1:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, false);
                    this.f3697t.h(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3761a);
                case 3:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.c1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.E0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, false);
                    this.f3697t.o1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.v(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, false);
                    this.f3697t.m(fragment);
                    break;
                case 8:
                    this.f3697t.m1(fragment);
                    break;
                case 9:
                    this.f3697t.m1(null);
                    break;
                case 10:
                    this.f3697t.l1(fragment, aVar.f3769i);
                    break;
            }
        }
    }

    void w() {
        for (int size = this.f3744c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3744c.get(size);
            Fragment fragment = aVar.f3762b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3700w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.h1(this.f3749h));
                fragment.setSharedElementNames(this.f3758q, this.f3757p);
            }
            switch (aVar.f3761a) {
                case 1:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, true);
                    this.f3697t.c1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3761a);
                case 3:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.h(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.o1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, true);
                    this.f3697t.E0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.m(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3764d, aVar.f3765e, aVar.f3766f, aVar.f3767g);
                    this.f3697t.k1(fragment, true);
                    this.f3697t.v(fragment);
                    break;
                case 8:
                    this.f3697t.m1(null);
                    break;
                case 9:
                    this.f3697t.m1(fragment);
                    break;
                case 10:
                    this.f3697t.l1(fragment, aVar.f3768h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment x(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f3744c.size()) {
            h0.a aVar = (h0.a) this.f3744c.get(i10);
            int i11 = aVar.f3761a;
            if (i11 == 1) {
                arrayList.add(aVar.f3762b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f3762b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f3744c.add(i10, new h0.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            h0.a aVar2 = new h0.a(3, fragment4, true);
                            aVar2.f3764d = aVar.f3764d;
                            aVar2.f3766f = aVar.f3766f;
                            aVar2.f3765e = aVar.f3765e;
                            aVar2.f3767g = aVar.f3767g;
                            this.f3744c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f3744c.remove(i10);
                    i10--;
                } else {
                    aVar.f3761a = 1;
                    aVar.f3763c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f3762b);
                Fragment fragment5 = aVar.f3762b;
                if (fragment5 == fragment2) {
                    this.f3744c.add(i10, new h0.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f3762b);
            } else if (i11 == 8) {
                this.f3744c.add(i10, new h0.a(9, fragment2, true));
                aVar.f3763c = true;
                i10++;
                fragment2 = aVar.f3762b;
            }
            i10++;
        }
        return fragment2;
    }

    public String y() {
        return this.f3752k;
    }

    public void z() {
        if (this.f3760s != null) {
            for (int i10 = 0; i10 < this.f3760s.size(); i10++) {
                ((Runnable) this.f3760s.get(i10)).run();
            }
            this.f3760s = null;
        }
    }
}
