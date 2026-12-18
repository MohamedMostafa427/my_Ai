package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.google.android.material.card.MaterialCardView;
import q0.f1;
import q0.h1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1317m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1318n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1319o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1320p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1321q;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1322a;

        a() {
            this.f1322a = new androidx.appcompat.view.menu.a(s0.this.f1305a.getContext(), 0, R.id.home, 0, 0, s0.this.f1313i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0 s0Var = s0.this;
            Window.Callback callback = s0Var.f1316l;
            if (callback == null || !s0Var.f1317m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1322a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1324a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1325b;

        b(int i10) {
            this.f1325b = i10;
        }

        @Override // q0.h1, q0.g1
        public void a(View view) {
            this.f1324a = true;
        }

        @Override // q0.g1
        public void b(View view) {
            if (this.f1324a) {
                return;
            }
            s0.this.f1305a.setVisibility(this.f1325b);
        }

        @Override // q0.h1, q0.g1
        public void c(View view) {
            s0.this.f1305a.setVisibility(0);
        }
    }

    public s0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, j.h.f13951a, j.e.f13891n);
    }

    private void D(CharSequence charSequence) {
        this.f1313i = charSequence;
        if ((this.f1306b & 8) != 0) {
            this.f1305a.setTitle(charSequence);
            if (this.f1312h) {
                y0.l0(this.f1305a.getRootView(), charSequence);
            }
        }
    }

    private void E() {
        if ((this.f1306b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1315k)) {
                this.f1305a.setNavigationContentDescription(this.f1320p);
            } else {
                this.f1305a.setNavigationContentDescription(this.f1315k);
            }
        }
    }

    private void F() {
        if ((this.f1306b & 4) == 0) {
            this.f1305a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1305a;
        Drawable drawable = this.f1311g;
        if (drawable == null) {
            drawable = this.f1321q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void G() {
        Drawable drawable;
        int i10 = this.f1306b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1310f) == null) {
            drawable = this.f1309e;
        }
        this.f1305a.setLogo(drawable);
    }

    private int u() {
        if (this.f1305a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1321q = this.f1305a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f1311g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.f1314j = charSequence;
        if ((this.f1306b & 8) != 0) {
            this.f1305a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.f1312h = true;
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.v
    public void a() {
        this.f1305a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.v
    public void b(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1307c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1305a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1307c);
            }
        }
        this.f1307c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1319o != 2) {
            return;
        }
        this.f1305a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1307c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f660a = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.v
    public boolean c() {
        return this.f1305a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.v
    public boolean canShowOverflowMenu() {
        return this.f1305a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void collapseActionView() {
        this.f1305a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.v
    public void d(int i10) {
        View view;
        int i11 = this.f1306b ^ i10;
        this.f1306b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    E();
                }
                F();
            }
            if ((i11 & 3) != 0) {
                G();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1305a.setTitle(this.f1313i);
                    this.f1305a.setSubtitle(this.f1314j);
                } else {
                    this.f1305a.setTitle((CharSequence) null);
                    this.f1305a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f1308d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1305a.addView(view);
            } else {
                this.f1305a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.v
    public void e(SparseArray sparseArray) {
        this.f1305a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.v
    public Menu f() {
        return this.f1305a.getMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void g(int i10) {
        x(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.v
    public Context getContext() {
        return this.f1305a.getContext();
    }

    @Override // androidx.appcompat.widget.v
    public CharSequence getTitle() {
        return this.f1305a.getTitle();
    }

    @Override // androidx.appcompat.widget.v
    public int h() {
        return this.f1319o;
    }

    @Override // androidx.appcompat.widget.v
    public boolean hideOverflowMenu() {
        return this.f1305a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public f1 i(int i10, long j10) {
        return y0.e(this.f1305a).b(i10 == 0 ? 1.0f : 0.0f).e(j10).g(new b(i10));
    }

    @Override // androidx.appcompat.widget.v
    public boolean isOverflowMenuShowPending() {
        return this.f1305a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.v
    public boolean isOverflowMenuShowing() {
        return this.f1305a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.v
    public boolean j() {
        return this.f1309e != null;
    }

    @Override // androidx.appcompat.widget.v
    public void k(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f1305a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.v
    public void l(int i10) {
        this.f1305a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.v
    public ViewGroup m() {
        return this.f1305a;
    }

    @Override // androidx.appcompat.widget.v
    public void o(SparseArray sparseArray) {
        this.f1305a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.v
    public boolean p() {
        return this.f1310f != null;
    }

    @Override // androidx.appcompat.widget.v
    public int q() {
        return this.f1306b;
    }

    @Override // androidx.appcompat.widget.v
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.v
    public void setMenu(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        if (this.f1318n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1305a.getContext());
            this.f1318n = actionMenuPresenter;
            actionMenuPresenter.i(j.f.f13910g);
        }
        this.f1318n.setCallback(aVar);
        this.f1305a.setMenu((androidx.appcompat.view.menu.e) menu, this.f1318n);
    }

    @Override // androidx.appcompat.widget.v
    public void setMenuPrepared() {
        this.f1317m = true;
    }

    @Override // androidx.appcompat.widget.v
    public void setWindowCallback(Window.Callback callback) {
        this.f1316l = callback;
    }

    @Override // androidx.appcompat.widget.v
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1312h) {
            return;
        }
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.v
    public boolean showOverflowMenu() {
        return this.f1305a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void t(boolean z10) {
        this.f1305a.setCollapsible(z10);
    }

    public void v(View view) {
        View view2 = this.f1308d;
        if (view2 != null && (this.f1306b & 16) != 0) {
            this.f1305a.removeView(view2);
        }
        this.f1308d = view;
        if (view == null || (this.f1306b & 16) == 0) {
            return;
        }
        this.f1305a.addView(view);
    }

    public void w(int i10) {
        if (i10 == this.f1320p) {
            return;
        }
        this.f1320p = i10;
        if (TextUtils.isEmpty(this.f1305a.getNavigationContentDescription())) {
            y(this.f1320p);
        }
    }

    public void x(Drawable drawable) {
        this.f1310f = drawable;
        G();
    }

    public void y(int i10) {
        z(i10 == 0 ? null : getContext().getString(i10));
    }

    public void z(CharSequence charSequence) {
        this.f1315k = charSequence;
        E();
    }

    public s0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1319o = 0;
        this.f1320p = 0;
        this.f1305a = toolbar;
        this.f1313i = toolbar.getTitle();
        this.f1314j = toolbar.getSubtitle();
        this.f1312h = this.f1313i != null;
        this.f1311g = toolbar.getNavigationIcon();
        o0 o0VarV = o0.v(toolbar.getContext(), null, j.j.f13975a, j.a.f13834c, 0);
        this.f1321q = o0VarV.g(j.j.f14038l);
        if (z10) {
            CharSequence charSequenceP = o0VarV.p(j.j.f14068r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                C(charSequenceP);
            }
            CharSequence charSequenceP2 = o0VarV.p(j.j.f14058p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                B(charSequenceP2);
            }
            Drawable drawableG = o0VarV.g(j.j.f14048n);
            if (drawableG != null) {
                x(drawableG);
            }
            Drawable drawableG2 = o0VarV.g(j.j.f14043m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1311g == null && (drawable = this.f1321q) != null) {
                A(drawable);
            }
            d(o0VarV.k(j.j.f14017h, 0));
            int iN = o0VarV.n(j.j.f14011g, 0);
            if (iN != 0) {
                v(LayoutInflater.from(this.f1305a.getContext()).inflate(iN, (ViewGroup) this.f1305a, false));
                d(this.f1306b | 16);
            }
            int iM = o0VarV.m(j.j.f14028j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1305a.getLayoutParams();
                layoutParams.height = iM;
                this.f1305a.setLayoutParams(layoutParams);
            }
            int iE = o0VarV.e(j.j.f14005f, -1);
            int iE2 = o0VarV.e(j.j.f13999e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1305a.setContentInsetsRelative(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = o0VarV.n(j.j.f14073s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1305a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iN2);
            }
            int iN3 = o0VarV.n(j.j.f14063q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1305a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iN3);
            }
            int iN4 = o0VarV.n(j.j.f14053o, 0);
            if (iN4 != 0) {
                this.f1305a.setPopupTheme(iN4);
            }
        } else {
            this.f1306b = u();
        }
        o0VarV.x();
        w(i10);
        this.f1315k = this.f1305a.getNavigationContentDescription();
        this.f1305a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.v
    public void setIcon(Drawable drawable) {
        this.f1309e = drawable;
        G();
    }

    @Override // androidx.appcompat.widget.v
    public void r() {
    }

    @Override // androidx.appcompat.widget.v
    public void s() {
    }

    @Override // androidx.appcompat.widget.v
    public void n(boolean z10) {
    }
}
