package androidx.fragment.app;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends h0 implements FragmentManager.l {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f3702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f3703u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f3704v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f3705w;

    a(FragmentManager fragmentManager) {
        super(fragmentManager.s0(), fragmentManager.u0() != null ? fragmentManager.u0().f().getClassLoader() : null);
        this.f3704v = -1;
        this.f3705w = false;
        this.f3702t = fragmentManager;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment A(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f3749c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3749c.get(size);
            int i10 = aVar.f3766a;
            if (i10 == 1) {
                arrayList.remove(aVar.f3767b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f3767b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f3767b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f3767b;
                        break;
                    case 10:
                        aVar.f3774i = aVar.f3773h;
                        break;
                }
            } else {
                arrayList.add(aVar.f3767b);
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
        if (!this.f3755i) {
            return true;
        }
        this.f3702t.g(this);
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
        this.f3702t.a0(this, false);
    }

    @Override // androidx.fragment.app.h0
    public void j() {
        l();
        this.f3702t.a0(this, true);
    }

    @Override // androidx.fragment.app.h0
    public h0 k(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f3702t) {
            return super.k(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.h0
    void m(int i10, Fragment fragment, String str, int i11) {
        super.m(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f3702t;
    }

    @Override // androidx.fragment.app.h0
    public h0 n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f3702t) {
            return super.n(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void r(int i10) {
        if (this.f3755i) {
            if (FragmentManager.H0(2)) {
                toString();
            }
            int size = this.f3749c.size();
            for (int i11 = 0; i11 < size; i11++) {
                h0.a aVar = (h0.a) this.f3749c.get(i11);
                Fragment fragment = aVar.f3767b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.H0(2)) {
                        Objects.toString(aVar.f3767b);
                        int i12 = aVar.f3767b.mBackStackNesting;
                    }
                }
            }
        }
    }

    int s(boolean z10) {
        if (this.f3703u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.H0(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new m0("FragmentManager"));
            t("  ", printWriter);
            printWriter.close();
        }
        this.f3703u = true;
        if (this.f3755i) {
            this.f3704v = this.f3702t.k();
        } else {
            this.f3704v = -1;
        }
        this.f3702t.X(this, z10);
        return this.f3704v;
    }

    public void t(String str, PrintWriter printWriter) {
        u(str, printWriter, true);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3704v >= 0) {
            sb.append(" #");
            sb.append(this.f3704v);
        }
        if (this.f3757k != null) {
            sb.append(" ");
            sb.append(this.f3757k);
        }
        sb.append("}");
        return sb.toString();
    }

    public void u(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f3757k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f3704v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f3703u);
            if (this.f3754h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f3754h));
            }
            if (this.f3750d != 0 || this.f3751e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3750d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3751e));
            }
            if (this.f3752f != 0 || this.f3753g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f3752f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f3753g));
            }
            if (this.f3758l != 0 || this.f3759m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3758l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f3759m);
            }
            if (this.f3760n != 0 || this.f3761o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f3760n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f3761o);
            }
        }
        if (this.f3749c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f3749c.size();
        for (int i10 = 0; i10 < size; i10++) {
            h0.a aVar = (h0.a) this.f3749c.get(i10);
            switch (aVar.f3766a) {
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
                    str2 = "cmd=" + aVar.f3766a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f3767b);
            if (z10) {
                if (aVar.f3769d != 0 || aVar.f3770e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3769d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3770e));
                }
                if (aVar.f3771f != 0 || aVar.f3772g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f3771f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f3772g));
                }
            }
        }
    }

    void v() {
        int size = this.f3749c.size();
        for (int i10 = 0; i10 < size; i10++) {
            h0.a aVar = (h0.a) this.f3749c.get(i10);
            Fragment fragment = aVar.f3767b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3705w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f3754h);
                fragment.setSharedElementNames(this.f3762p, this.f3763q);
            }
            switch (aVar.f3766a) {
                case 1:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, false);
                    this.f3702t.h(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3766a);
                case 3:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.c1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.E0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, false);
                    this.f3702t.o1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.v(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, false);
                    this.f3702t.m(fragment);
                    break;
                case 8:
                    this.f3702t.m1(fragment);
                    break;
                case 9:
                    this.f3702t.m1(null);
                    break;
                case 10:
                    this.f3702t.l1(fragment, aVar.f3774i);
                    break;
            }
        }
    }

    void w() {
        for (int size = this.f3749c.size() - 1; size >= 0; size--) {
            h0.a aVar = (h0.a) this.f3749c.get(size);
            Fragment fragment = aVar.f3767b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f3705w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.h1(this.f3754h));
                fragment.setSharedElementNames(this.f3763q, this.f3762p);
            }
            switch (aVar.f3766a) {
                case 1:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, true);
                    this.f3702t.c1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3766a);
                case 3:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.h(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.o1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, true);
                    this.f3702t.E0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.m(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f3769d, aVar.f3770e, aVar.f3771f, aVar.f3772g);
                    this.f3702t.k1(fragment, true);
                    this.f3702t.v(fragment);
                    break;
                case 8:
                    this.f3702t.m1(null);
                    break;
                case 9:
                    this.f3702t.m1(fragment);
                    break;
                case 10:
                    this.f3702t.l1(fragment, aVar.f3773h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    Fragment x(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f3749c.size()) {
            h0.a aVar = (h0.a) this.f3749c.get(i10);
            int i11 = aVar.f3766a;
            if (i11 == 1) {
                arrayList.add(aVar.f3767b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f3767b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f3749c.add(i10, new h0.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            h0.a aVar2 = new h0.a(3, fragment4, true);
                            aVar2.f3769d = aVar.f3769d;
                            aVar2.f3771f = aVar.f3771f;
                            aVar2.f3770e = aVar.f3770e;
                            aVar2.f3772g = aVar.f3772g;
                            this.f3749c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f3749c.remove(i10);
                    i10--;
                } else {
                    aVar.f3766a = 1;
                    aVar.f3768c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f3767b);
                Fragment fragment5 = aVar.f3767b;
                if (fragment5 == fragment2) {
                    this.f3749c.add(i10, new h0.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f3767b);
            } else if (i11 == 8) {
                this.f3749c.add(i10, new h0.a(9, fragment2, true));
                aVar.f3768c = true;
                i10++;
                fragment2 = aVar.f3767b;
            }
            i10++;
        }
        return fragment2;
    }

    public String y() {
        return this.f3757k;
    }

    public void z() {
        if (this.f3765s != null) {
            for (int i10 = 0; i10 < this.f3765s.size(); i10++) {
                ((Runnable) this.f3765s.get(i10)).run();
            }
            this.f3765s = null;
        }
    }
}
