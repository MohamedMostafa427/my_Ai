package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager2.i f5260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewPager2 f5261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f5262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f5263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f5266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5272m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5275c;

        a() {
        }

        void a() {
            this.f5273a = -1;
            this.f5274b = 0.0f;
            this.f5275c = 0;
        }
    }

    e(ViewPager2 viewPager2) {
        this.f5261b = viewPager2;
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        this.f5262c = recyclerView;
        this.f5263d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f5266g = new a();
        q();
    }

    private void c(int i10, float f10, int i11) {
        ViewPager2.i iVar = this.f5260a;
        if (iVar != null) {
            iVar.b(i10, f10, i11);
        }
    }

    private void d(int i10) {
        ViewPager2.i iVar = this.f5260a;
        if (iVar != null) {
            iVar.c(i10);
        }
    }

    private void e(int i10) {
        if ((this.f5264e == 3 && this.f5265f == 0) || this.f5265f == i10) {
            return;
        }
        this.f5265f = i10;
        ViewPager2.i iVar = this.f5260a;
        if (iVar != null) {
            iVar.a(i10);
        }
    }

    private int f() {
        return this.f5263d.c2();
    }

    private boolean l() {
        int i10 = this.f5264e;
        return i10 == 1 || i10 == 4;
    }

    private void q() {
        this.f5264e = 0;
        this.f5265f = 0;
        this.f5266g.a();
        this.f5267h = -1;
        this.f5268i = -1;
        this.f5269j = false;
        this.f5270k = false;
        this.f5272m = false;
        this.f5271l = false;
    }

    private void s(boolean z10) {
        this.f5272m = z10;
        this.f5264e = z10 ? 4 : 1;
        int i10 = this.f5268i;
        if (i10 != -1) {
            this.f5267h = i10;
            this.f5268i = -1;
        } else if (this.f5267h == -1) {
            this.f5267h = f();
        }
        e(1);
    }

    private void t() {
        int top;
        a aVar = this.f5266g;
        int iC2 = this.f5263d.c2();
        aVar.f5273a = iC2;
        if (iC2 == -1) {
            aVar.a();
            return;
        }
        View viewH = this.f5263d.H(iC2);
        if (viewH == null) {
            aVar.a();
            return;
        }
        int iE0 = this.f5263d.e0(viewH);
        int iN0 = this.f5263d.n0(viewH);
        int iQ0 = this.f5263d.q0(viewH);
        int iM = this.f5263d.M(viewH);
        ViewGroup.LayoutParams layoutParams = viewH.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iE0 += marginLayoutParams.leftMargin;
            iN0 += marginLayoutParams.rightMargin;
            iQ0 += marginLayoutParams.topMargin;
            iM += marginLayoutParams.bottomMargin;
        }
        int height = viewH.getHeight() + iQ0 + iM;
        int width = viewH.getWidth() + iE0 + iN0;
        if (this.f5263d.p2() == 0) {
            top = (viewH.getLeft() - iE0) - this.f5262c.getPaddingLeft();
            if (this.f5261b.isRtl()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewH.getTop() - iQ0) - this.f5262c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f5275c = i10;
        if (i10 >= 0) {
            aVar.f5274b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f5263d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f5275c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i10) {
        if (!(this.f5264e == 1 && this.f5265f == 1) && i10 == 1) {
            s(false);
            return;
        }
        if (l() && i10 == 2) {
            if (this.f5270k) {
                e(2);
                this.f5269j = true;
                return;
            }
            return;
        }
        if (l() && i10 == 0) {
            t();
            if (this.f5270k) {
                a aVar = this.f5266g;
                if (aVar.f5275c == 0) {
                    int i11 = this.f5267h;
                    int i12 = aVar.f5273a;
                    if (i11 != i12) {
                        d(i12);
                    }
                }
            } else {
                int i13 = this.f5266g.f5273a;
                if (i13 != -1) {
                    c(i13, 0.0f, 0);
                }
            }
            e(0);
            q();
        }
        if (this.f5264e == 2 && i10 == 0 && this.f5271l) {
            t();
            a aVar2 = this.f5266g;
            if (aVar2.f5275c == 0) {
                int i14 = this.f5268i;
                int i15 = aVar2.f5273a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    d(i15);
                }
                e(0);
                q();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i10, int i11) {
        a aVar;
        int i12;
        this.f5270k = true;
        t();
        if (this.f5269j) {
            this.f5269j = false;
            if (i11 > 0) {
                aVar = this.f5266g;
                if (aVar.f5275c != 0) {
                    i12 = aVar.f5273a + 1;
                } else {
                    i12 = this.f5266g.f5273a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f5261b.isRtl()) {
                        aVar = this.f5266g;
                        if (aVar.f5275c != 0) {
                            i12 = aVar.f5273a + 1;
                        }
                    }
                }
                i12 = this.f5266g.f5273a;
            }
            this.f5268i = i12;
            if (this.f5267h != i12) {
                d(i12);
            }
        } else if (this.f5264e == 0) {
            int i13 = this.f5266g.f5273a;
            if (i13 == -1) {
                i13 = 0;
            }
            d(i13);
        }
        a aVar2 = this.f5266g;
        int i14 = aVar2.f5273a;
        if (i14 == -1) {
            i14 = 0;
        }
        c(i14, aVar2.f5274b, aVar2.f5275c);
        a aVar3 = this.f5266g;
        int i15 = aVar3.f5273a;
        int i16 = this.f5268i;
        if ((i15 == i16 || i16 == -1) && aVar3.f5275c == 0 && this.f5265f != 1) {
            e(0);
            q();
        }
    }

    double g() {
        t();
        a aVar = this.f5266g;
        return ((double) aVar.f5273a) + ((double) aVar.f5274b);
    }

    int h() {
        return this.f5265f;
    }

    boolean i() {
        return this.f5265f == 1;
    }

    boolean j() {
        return this.f5272m;
    }

    boolean k() {
        return this.f5265f == 0;
    }

    void m() {
        this.f5264e = 4;
        s(true);
    }

    void n() {
        this.f5271l = true;
    }

    void o() {
        if (!i() || this.f5272m) {
            this.f5272m = false;
            t();
            a aVar = this.f5266g;
            if (aVar.f5275c != 0) {
                e(2);
                return;
            }
            int i10 = aVar.f5273a;
            if (i10 != this.f5267h) {
                d(i10);
            }
            e(0);
            q();
        }
    }

    void p(int i10, boolean z10) {
        this.f5264e = z10 ? 2 : 3;
        this.f5272m = false;
        boolean z11 = this.f5268i != i10;
        this.f5268i = i10;
        e(2);
        if (z11) {
            d(i10);
        }
    }

    void r(ViewPager2.i iVar) {
        this.f5260a = iVar;
    }
}
