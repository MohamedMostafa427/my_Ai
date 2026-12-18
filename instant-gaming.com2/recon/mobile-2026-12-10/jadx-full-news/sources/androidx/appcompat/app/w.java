package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import q0.f1;
import q0.g1;
import q0.h1;
import q0.i1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class w extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.v f736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ScrollingTabContainerView f739i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f743m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f744n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f745o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f746p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f748r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f751u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f752v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f753w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f755y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f756z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f740j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f741k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f747q = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f749s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f750t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f754x = true;
    final g1 B = new a();
    final g1 C = new b();
    final i1 D = new c();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends h1 {
        a() {
        }

        @Override // q0.g1
        public void b(View view) {
            View view2;
            w wVar = w.this;
            if (wVar.f750t && (view2 = wVar.f738h) != null) {
                view2.setTranslationY(0.0f);
                w.this.f735e.setTranslationY(0.0f);
            }
            w.this.f735e.setVisibility(8);
            w.this.f735e.setTransitioning(false);
            w wVar2 = w.this;
            wVar2.f755y = null;
            wVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = w.this.f734d;
            if (actionBarOverlayLayout != null) {
                y0.g0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends h1 {
        b() {
        }

        @Override // q0.g1
        public void b(View view) {
            w wVar = w.this;
            wVar.f755y = null;
            wVar.f735e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements i1 {
        c() {
        }

        @Override // q0.i1
        public void a(View view) {
            ((View) w.this.f735e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Context f760e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f761h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private androidx.appcompat.view.b.a f762i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private WeakReference f763j;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f760e = context;
            this.f762i = aVar;
            androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(context).X(1);
            this.f761h = eVarX;
            eVarX.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f762i;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f762i == null) {
                return;
            }
            k();
            w.this.f737g.showOverflowMenu();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            w wVar = w.this;
            if (wVar.f743m != this) {
                return;
            }
            if (w.z(wVar.f751u, wVar.f752v, false)) {
                this.f762i.a(this);
            } else {
                w wVar2 = w.this;
                wVar2.f744n = this;
                wVar2.f745o = this.f762i;
            }
            this.f762i = null;
            w.this.y(false);
            w.this.f737g.closeMode();
            w wVar3 = w.this;
            wVar3.f734d.setHideOnContentScrollEnabled(wVar3.A);
            w.this.f743m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f763j;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f761h;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f760e);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return w.this.f737g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return w.this.f737g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (w.this.f743m != this) {
                return;
            }
            this.f761h.i0();
            try {
                this.f762i.c(this, this.f761h);
            } finally {
                this.f761h.h0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return w.this.f737g.isTitleOptional();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            w.this.f737g.setCustomView(view);
            this.f763j = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(w.this.f731a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            w.this.f737g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(w.this.f731a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            w.this.f737g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            w.this.f737g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f761h.i0();
            try {
                return this.f762i.b(this, this.f761h);
            } finally {
                this.f761h.h0();
            }
        }
    }

    public w(Activity activity, boolean z10) {
        this.f733c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z10) {
            return;
        }
        this.f738h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private androidx.appcompat.widget.v D(View view) {
        if (view instanceof androidx.appcompat.widget.v) {
            return (androidx.appcompat.widget.v) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void F() {
        if (this.f753w) {
            this.f753w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f734d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(j.f.f13903q);
        this.f734d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f736f = D(view.findViewById(j.f.f13887a));
        this.f737g = (ActionBarContextView) view.findViewById(j.f.f13892f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(j.f.f13889c);
        this.f735e = actionBarContainer;
        androidx.appcompat.widget.v vVar = this.f736f;
        if (vVar == null || this.f737g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f731a = vVar.getContext();
        boolean z10 = (this.f736f.q() & 4) != 0;
        if (z10) {
            this.f742l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f731a);
        L(aVarB.a() || z10);
        J(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f731a.obtainStyledAttributes(null, j.j.f13958a, j.a.f13817c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(j.j.f14016k, false)) {
            K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.j.f14006i, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void J(boolean z10) {
        this.f748r = z10;
        if (z10) {
            this.f735e.setTabContainer(null);
            this.f736f.b(this.f739i);
        } else {
            this.f736f.b(null);
            this.f735e.setTabContainer(this.f739i);
        }
        boolean z11 = E() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f739i;
        if (scrollingTabContainerView != null) {
            if (z11) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f734d;
                if (actionBarOverlayLayout != null) {
                    y0.g0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f736f.t(!this.f748r && z11);
        this.f734d.setHasNonEmbeddedTabs(!this.f748r && z11);
    }

    private boolean M() {
        return this.f735e.isLaidOut();
    }

    private void N() {
        if (this.f753w) {
            return;
        }
        this.f753w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f734d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z10) {
        if (z(this.f751u, this.f752v, this.f753w)) {
            if (this.f754x) {
                return;
            }
            this.f754x = true;
            C(z10);
            return;
        }
        if (this.f754x) {
            this.f754x = false;
            B(z10);
        }
    }

    static boolean z(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    void A() {
        androidx.appcompat.view.b.a aVar = this.f745o;
        if (aVar != null) {
            aVar.a(this.f744n);
            this.f744n = null;
            this.f745o = null;
        }
    }

    public void B(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f755y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f749s != 0 || (!this.f756z && !z10)) {
            this.B.b(null);
            return;
        }
        this.f735e.setAlpha(1.0f);
        this.f735e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f735e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f735e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        f1 f1VarL = y0.e(this.f735e).l(f10);
        f1VarL.j(this.D);
        hVar2.c(f1VarL);
        if (this.f750t && (view = this.f738h) != null) {
            hVar2.c(y0.e(view).l(f10));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f755y = hVar2;
        hVar2.h();
    }

    public void C(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f755y;
        if (hVar != null) {
            hVar.a();
        }
        this.f735e.setVisibility(0);
        if (this.f749s == 0 && (this.f756z || z10)) {
            this.f735e.setTranslationY(0.0f);
            float f10 = -this.f735e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f735e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f735e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            f1 f1VarL = y0.e(this.f735e).l(0.0f);
            f1VarL.j(this.D);
            hVar2.c(f1VarL);
            if (this.f750t && (view2 = this.f738h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(y0.e(this.f738h).l(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f755y = hVar2;
            hVar2.h();
        } else {
            this.f735e.setAlpha(1.0f);
            this.f735e.setTranslationY(0.0f);
            if (this.f750t && (view = this.f738h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f734d;
        if (actionBarOverlayLayout != null) {
            y0.g0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f736f.h();
    }

    public void H(int i10, int i11) {
        int iQ = this.f736f.q();
        if ((i11 & 4) != 0) {
            this.f742l = true;
        }
        this.f736f.d((i10 & i11) | ((~i11) & iQ));
    }

    public void I(float f10) {
        y0.p0(this.f735e, f10);
    }

    public void K(boolean z10) {
        if (z10 && !this.f734d.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z10;
        this.f734d.setHideOnContentScrollEnabled(z10);
    }

    public void L(boolean z10) {
        this.f736f.n(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f752v) {
            this.f752v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f750t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f752v) {
            return;
        }
        this.f752v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f755y;
        if (hVar != null) {
            hVar.a();
            this.f755y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        androidx.appcompat.widget.v vVar = this.f736f;
        if (vVar == null || !vVar.c()) {
            return false;
        }
        this.f736f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f746p) {
            return;
        }
        this.f746p = z10;
        if (this.f747q.size() <= 0) {
            return;
        }
        android.support.v4.media.a.a(this.f747q.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f736f.q();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f732b == null) {
            TypedValue typedValue = new TypedValue();
            this.f731a.getTheme().resolveAttribute(j.a.f13821g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f732b = new ContextThemeWrapper(this.f731a, i10);
            } else {
                this.f732b = this.f731a;
            }
        }
        return this.f732b;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f731a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f743m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f749s = i10;
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z10) {
        if (this.f742l) {
            return;
        }
        r(z10);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        H(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        H(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        H(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
        H(z10 ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f756z = z10;
        if (z10 || (hVar = this.f755y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f736f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f743m;
        if (dVar != null) {
            dVar.c();
        }
        this.f734d.setHideOnContentScrollEnabled(false);
        this.f737g.killMode();
        d dVar2 = new d(this.f737g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f743m = dVar2;
        dVar2.k();
        this.f737g.initForMode(dVar2);
        y(true);
        return dVar2;
    }

    public void y(boolean z10) {
        f1 f1VarI;
        f1 f1VarI2;
        if (z10) {
            N();
        } else {
            F();
        }
        if (!M()) {
            if (z10) {
                this.f736f.l(4);
                this.f737g.setVisibility(0);
                return;
            } else {
                this.f736f.l(0);
                this.f737g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            f1VarI2 = this.f736f.i(4, 100L);
            f1VarI = this.f737g.setupAnimatorToVisibility(0, 200L);
        } else {
            f1VarI = this.f736f.i(0, 200L);
            f1VarI2 = this.f737g.setupAnimatorToVisibility(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(f1VarI2, f1VarI);
        hVar.h();
    }

    public w(Dialog dialog) {
        G(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}
