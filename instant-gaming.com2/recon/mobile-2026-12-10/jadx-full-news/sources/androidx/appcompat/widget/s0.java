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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1323n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1324o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1325p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1326q;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1327a;

        a() {
            this.f1327a = new androidx.appcompat.view.menu.a(s0.this.f1310a.getContext(), 0, R.id.home, 0, 0, s0.this.f1318i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s0 s0Var = s0.this;
            Window.Callback callback = s0Var.f1321l;
            if (callback == null || !s0Var.f1322m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1327a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1329a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1330b;

        b(int i10) {
            this.f1330b = i10;
        }

        @Override // q0.h1, q0.g1
        public void a(View view) {
            this.f1329a = true;
        }

        @Override // q0.g1
        public void b(View view) {
            if (this.f1329a) {
                return;
            }
            s0.this.f1310a.setVisibility(this.f1330b);
        }

        @Override // q0.h1, q0.g1
        public void c(View view) {
            s0.this.f1310a.setVisibility(0);
        }
    }

    public s0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, j.h.f13934a, j.e.f13874n);
    }

    private void D(CharSequence charSequence) {
        this.f1318i = charSequence;
        if ((this.f1311b & 8) != 0) {
            this.f1310a.setTitle(charSequence);
            if (this.f1317h) {
                y0.l0(this.f1310a.getRootView(), charSequence);
            }
        }
    }

    private void E() {
        if ((this.f1311b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1320k)) {
                this.f1310a.setNavigationContentDescription(this.f1325p);
            } else {
                this.f1310a.setNavigationContentDescription(this.f1320k);
            }
        }
    }

    private void F() {
        if ((this.f1311b & 4) == 0) {
            this.f1310a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1310a;
        Drawable drawable = this.f1316g;
        if (drawable == null) {
            drawable = this.f1326q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void G() {
        Drawable drawable;
        int i10 = this.f1311b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1315f) == null) {
            drawable = this.f1314e;
        }
        this.f1310a.setLogo(drawable);
    }

    private int u() {
        if (this.f1310a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1326q = this.f1310a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f1316g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.f1319j = charSequence;
        if ((this.f1311b & 8) != 0) {
            this.f1310a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.f1317h = true;
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.v
    public void a() {
        this.f1310a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.v
    public void b(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1312c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1310a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1312c);
            }
        }
        this.f1312c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1324o != 2) {
            return;
        }
        this.f1310a.addView(scrollingTabContainerView, 0);
        Toolbar.g gVar = (Toolbar.g) this.f1312c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) gVar).width = -2;
        ((ViewGroup.MarginLayoutParams) gVar).height = -2;
        gVar.f665a = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.v
    public boolean c() {
        return this.f1310a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.v
    public boolean canShowOverflowMenu() {
        return this.f1310a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void collapseActionView() {
        this.f1310a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.v
    public void d(int i10) {
        View view;
        int i11 = this.f1311b ^ i10;
        this.f1311b = i10;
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
                    this.f1310a.setTitle(this.f1318i);
                    this.f1310a.setSubtitle(this.f1319j);
                } else {
                    this.f1310a.setTitle((CharSequence) null);
                    this.f1310a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f1313d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1310a.addView(view);
            } else {
                this.f1310a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.v
    public void e(SparseArray sparseArray) {
        this.f1310a.saveHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.v
    public Menu f() {
        return this.f1310a.getMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void g(int i10) {
        x(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.v
    public Context getContext() {
        return this.f1310a.getContext();
    }

    @Override // androidx.appcompat.widget.v
    public CharSequence getTitle() {
        return this.f1310a.getTitle();
    }

    @Override // androidx.appcompat.widget.v
    public int h() {
        return this.f1324o;
    }

    @Override // androidx.appcompat.widget.v
    public boolean hideOverflowMenu() {
        return this.f1310a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public f1 i(int i10, long j10) {
        return y0.e(this.f1310a).b(i10 == 0 ? 1.0f : 0.0f).e(j10).g(new b(i10));
    }

    @Override // androidx.appcompat.widget.v
    public boolean isOverflowMenuShowPending() {
        return this.f1310a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.v
    public boolean isOverflowMenuShowing() {
        return this.f1310a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.v
    public boolean j() {
        return this.f1314e != null;
    }

    @Override // androidx.appcompat.widget.v
    public void k(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.e.a aVar2) {
        this.f1310a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.v
    public void l(int i10) {
        this.f1310a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.v
    public ViewGroup m() {
        return this.f1310a;
    }

    @Override // androidx.appcompat.widget.v
    public void o(SparseArray sparseArray) {
        this.f1310a.restoreHierarchyState(sparseArray);
    }

    @Override // androidx.appcompat.widget.v
    public boolean p() {
        return this.f1315f != null;
    }

    @Override // androidx.appcompat.widget.v
    public int q() {
        return this.f1311b;
    }

    @Override // androidx.appcompat.widget.v
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.v
    public void setMenu(Menu menu, androidx.appcompat.view.menu.k.a aVar) {
        if (this.f1323n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1310a.getContext());
            this.f1323n = actionMenuPresenter;
            actionMenuPresenter.i(j.f.f13893g);
        }
        this.f1323n.setCallback(aVar);
        this.f1310a.setMenu((androidx.appcompat.view.menu.e) menu, this.f1323n);
    }

    @Override // androidx.appcompat.widget.v
    public void setMenuPrepared() {
        this.f1322m = true;
    }

    @Override // androidx.appcompat.widget.v
    public void setWindowCallback(Window.Callback callback) {
        this.f1321l = callback;
    }

    @Override // androidx.appcompat.widget.v
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1317h) {
            return;
        }
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.v
    public boolean showOverflowMenu() {
        return this.f1310a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.v
    public void t(boolean z10) {
        this.f1310a.setCollapsible(z10);
    }

    public void v(View view) {
        View view2 = this.f1313d;
        if (view2 != null && (this.f1311b & 16) != 0) {
            this.f1310a.removeView(view2);
        }
        this.f1313d = view;
        if (view == null || (this.f1311b & 16) == 0) {
            return;
        }
        this.f1310a.addView(view);
    }

    public void w(int i10) {
        if (i10 == this.f1325p) {
            return;
        }
        this.f1325p = i10;
        if (TextUtils.isEmpty(this.f1310a.getNavigationContentDescription())) {
            y(this.f1325p);
        }
    }

    public void x(Drawable drawable) {
        this.f1315f = drawable;
        G();
    }

    public void y(int i10) {
        z(i10 == 0 ? null : getContext().getString(i10));
    }

    public void z(CharSequence charSequence) {
        this.f1320k = charSequence;
        E();
    }

    public s0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1324o = 0;
        this.f1325p = 0;
        this.f1310a = toolbar;
        this.f1318i = toolbar.getTitle();
        this.f1319j = toolbar.getSubtitle();
        this.f1317h = this.f1318i != null;
        this.f1316g = toolbar.getNavigationIcon();
        o0 o0VarV = o0.v(toolbar.getContext(), null, j.j.f13958a, j.a.f13817c, 0);
        this.f1326q = o0VarV.g(j.j.f14021l);
        if (z10) {
            CharSequence charSequenceP = o0VarV.p(j.j.f14051r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                C(charSequenceP);
            }
            CharSequence charSequenceP2 = o0VarV.p(j.j.f14041p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                B(charSequenceP2);
            }
            Drawable drawableG = o0VarV.g(j.j.f14031n);
            if (drawableG != null) {
                x(drawableG);
            }
            Drawable drawableG2 = o0VarV.g(j.j.f14026m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1316g == null && (drawable = this.f1326q) != null) {
                A(drawable);
            }
            d(o0VarV.k(j.j.f14000h, 0));
            int iN = o0VarV.n(j.j.f13994g, 0);
            if (iN != 0) {
                v(LayoutInflater.from(this.f1310a.getContext()).inflate(iN, (ViewGroup) this.f1310a, false));
                d(this.f1311b | 16);
            }
            int iM = o0VarV.m(j.j.f14011j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1310a.getLayoutParams();
                layoutParams.height = iM;
                this.f1310a.setLayoutParams(layoutParams);
            }
            int iE = o0VarV.e(j.j.f13988f, -1);
            int iE2 = o0VarV.e(j.j.f13982e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1310a.setContentInsetsRelative(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = o0VarV.n(j.j.f14056s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1310a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), iN2);
            }
            int iN3 = o0VarV.n(j.j.f14046q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1310a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), iN3);
            }
            int iN4 = o0VarV.n(j.j.f14036o, 0);
            if (iN4 != 0) {
                this.f1310a.setPopupTheme(iN4);
            }
        } else {
            this.f1311b = u();
        }
        o0VarV.x();
        w(i10);
        this.f1320k = this.f1310a.getNavigationContentDescription();
        this.f1310a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.v
    public void setIcon(Drawable drawable) {
        this.f1314e = drawable;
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
