package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewPager2.i f5255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewPager2 f5256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f5257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f5258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f5261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5265k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5267m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f5269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5270c;

        a() {
        }

        void a() {
            this.f5268a = -1;
            this.f5269b = 0.0f;
            this.f5270c = 0;
        }
    }

    e(ViewPager2 viewPager2) {
        this.f5256b = viewPager2;
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        this.f5257c = recyclerView;
        this.f5258d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f5261g = new a();
        q();
    }

    private void c(int i10, float f10, int i11) {
        ViewPager2.i iVar = this.f5255a;
        if (iVar != null) {
            iVar.b(i10, f10, i11);
        }
    }

    private void d(int i10) {
        ViewPager2.i iVar = this.f5255a;
        if (iVar != null) {
            iVar.c(i10);
        }
    }

    private void e(int i10) {
        if ((this.f5259e == 3 && this.f5260f == 0) || this.f5260f == i10) {
            return;
        }
        this.f5260f = i10;
        ViewPager2.i iVar = this.f5255a;
        if (iVar != null) {
            iVar.a(i10);
        }
    }

    private int f() {
        return this.f5258d.c2();
    }

    private boolean l() {
        int i10 = this.f5259e;
        return i10 == 1 || i10 == 4;
    }

    private void q() {
        this.f5259e = 0;
        this.f5260f = 0;
        this.f5261g.a();
        this.f5262h = -1;
        this.f5263i = -1;
        this.f5264j = false;
        this.f5265k = false;
        this.f5267m = false;
        this.f5266l = false;
    }

    private void s(boolean z10) {
        this.f5267m = z10;
        this.f5259e = z10 ? 4 : 1;
        int i10 = this.f5263i;
        if (i10 != -1) {
            this.f5262h = i10;
            this.f5263i = -1;
        } else if (this.f5262h == -1) {
            this.f5262h = f();
        }
        e(1);
    }

    private void t() {
        int top;
        a aVar = this.f5261g;
        int iC2 = this.f5258d.c2();
        aVar.f5268a = iC2;
        if (iC2 == -1) {
            aVar.a();
            return;
        }
        View viewH = this.f5258d.H(iC2);
        if (viewH == null) {
            aVar.a();
            return;
        }
        int iE0 = this.f5258d.e0(viewH);
        int iN0 = this.f5258d.n0(viewH);
        int iQ0 = this.f5258d.q0(viewH);
        int iM = this.f5258d.M(viewH);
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
        if (this.f5258d.p2() == 0) {
            top = (viewH.getLeft() - iE0) - this.f5257c.getPaddingLeft();
            if (this.f5256b.isRtl()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewH.getTop() - iQ0) - this.f5257c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f5270c = i10;
        if (i10 >= 0) {
            aVar.f5269b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f5258d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f5270c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i10) {
        if (!(this.f5259e == 1 && this.f5260f == 1) && i10 == 1) {
            s(false);
            return;
        }
        if (l() && i10 == 2) {
            if (this.f5265k) {
                e(2);
                this.f5264j = true;
                return;
            }
            return;
        }
        if (l() && i10 == 0) {
            t();
            if (this.f5265k) {
                a aVar = this.f5261g;
                if (aVar.f5270c == 0) {
                    int i11 = this.f5262h;
                    int i12 = aVar.f5268a;
                    if (i11 != i12) {
                        d(i12);
                    }
                }
            } else {
                int i13 = this.f5261g.f5268a;
                if (i13 != -1) {
                    c(i13, 0.0f, 0);
                }
            }
            e(0);
            q();
        }
        if (this.f5259e == 2 && i10 == 0 && this.f5266l) {
            t();
            a aVar2 = this.f5261g;
            if (aVar2.f5270c == 0) {
                int i14 = this.f5263i;
                int i15 = aVar2.f5268a;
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
        this.f5265k = true;
        t();
        if (this.f5264j) {
            this.f5264j = false;
            if (i11 > 0) {
                aVar = this.f5261g;
                if (aVar.f5270c != 0) {
                    i12 = aVar.f5268a + 1;
                } else {
                    i12 = this.f5261g.f5268a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f5256b.isRtl()) {
                        aVar = this.f5261g;
                        if (aVar.f5270c != 0) {
                            i12 = aVar.f5268a + 1;
                        }
                    }
                }
                i12 = this.f5261g.f5268a;
            }
            this.f5263i = i12;
            if (this.f5262h != i12) {
                d(i12);
            }
        } else if (this.f5259e == 0) {
            int i13 = this.f5261g.f5268a;
            if (i13 == -1) {
                i13 = 0;
            }
            d(i13);
        }
        a aVar2 = this.f5261g;
        int i14 = aVar2.f5268a;
        if (i14 == -1) {
            i14 = 0;
        }
        c(i14, aVar2.f5269b, aVar2.f5270c);
        a aVar3 = this.f5261g;
        int i15 = aVar3.f5268a;
        int i16 = this.f5263i;
        if ((i15 == i16 || i16 == -1) && aVar3.f5270c == 0 && this.f5260f != 1) {
            e(0);
            q();
        }
    }

    double g() {
        t();
        a aVar = this.f5261g;
        return ((double) aVar.f5268a) + ((double) aVar.f5269b);
    }

    int h() {
        return this.f5260f;
    }

    boolean i() {
        return this.f5260f == 1;
    }

    boolean j() {
        return this.f5267m;
    }

    boolean k() {
        return this.f5260f == 0;
    }

    void m() {
        this.f5259e = 4;
        s(true);
    }

    void n() {
        this.f5266l = true;
    }

    void o() {
        if (!i() || this.f5267m) {
            this.f5267m = false;
            t();
            a aVar = this.f5261g;
            if (aVar.f5270c != 0) {
                e(2);
                return;
            }
            int i10 = aVar.f5268a;
            if (i10 != this.f5262h) {
                d(i10);
            }
            e(0);
            q();
        }
    }

    void p(int i10, boolean z10) {
        this.f5259e = z10 ? 2 : 3;
        this.f5267m = false;
        boolean z11 = this.f5263i != i10;
        this.f5263i = i10;
        e(2);
        if (z11) {
            d(i10);
        }
    }

    void r(ViewPager2.i iVar) {
        this.f5255a = iVar;
    }
}
