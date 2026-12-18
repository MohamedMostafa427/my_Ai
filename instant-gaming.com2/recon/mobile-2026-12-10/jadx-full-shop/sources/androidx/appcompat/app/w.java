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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.v f731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ScrollingTabContainerView f734i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f737l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f738m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b f739n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.appcompat.view.b.a f740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f741p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f743r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f746u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f747v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f748w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.h f750y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f751z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f735j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f736k = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f742q = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f744s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f745t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f749x = true;
    final g1 B = new a();
    final g1 C = new b();
    final i1 D = new c();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends h1 {
        a() {
        }

        @Override // q0.g1
        public void b(View view) {
            View view2;
            w wVar = w.this;
            if (wVar.f745t && (view2 = wVar.f733h) != null) {
                view2.setTranslationY(0.0f);
                w.this.f730e.setTranslationY(0.0f);
            }
            w.this.f730e.setVisibility(8);
            w.this.f730e.setTransitioning(false);
            w wVar2 = w.this;
            wVar2.f750y = null;
            wVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = w.this.f729d;
            if (actionBarOverlayLayout != null) {
                y0.g0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends h1 {
        b() {
        }

        @Override // q0.g1
        public void b(View view) {
            w wVar = w.this;
            wVar.f750y = null;
            wVar.f730e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements i1 {
        c() {
        }

        @Override // q0.i1
        public void a(View view) {
            ((View) w.this.f730e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.e.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Context f755e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private androidx.appcompat.view.b.a f757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private WeakReference f758j;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f755e = context;
            this.f757i = aVar;
            androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(context).X(1);
            this.f756h = eVarX;
            eVarX.W(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f757i;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f757i == null) {
                return;
            }
            k();
            w.this.f732g.showOverflowMenu();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            w wVar = w.this;
            if (wVar.f738m != this) {
                return;
            }
            if (w.z(wVar.f746u, wVar.f747v, false)) {
                this.f757i.a(this);
            } else {
                w wVar2 = w.this;
                wVar2.f739n = this;
                wVar2.f740o = this.f757i;
            }
            this.f757i = null;
            w.this.y(false);
            w.this.f732g.closeMode();
            w wVar3 = w.this;
            wVar3.f729d.setHideOnContentScrollEnabled(wVar3.A);
            w.this.f738m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f758j;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f756h;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f755e);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return w.this.f732g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return w.this.f732g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (w.this.f738m != this) {
                return;
            }
            this.f756h.i0();
            try {
                this.f757i.c(this, this.f756h);
            } finally {
                this.f756h.h0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return w.this.f732g.isTitleOptional();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            w.this.f732g.setCustomView(view);
            this.f758j = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(w.this.f726a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            w.this.f732g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(w.this.f726a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            w.this.f732g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            w.this.f732g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f756h.i0();
            try {
                return this.f757i.b(this, this.f756h);
            } finally {
                this.f756h.h0();
            }
        }
    }

    public w(Activity activity, boolean z10) {
        this.f728c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (z10) {
            return;
        }
        this.f733h = decorView.findViewById(R.id.content);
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
        if (this.f748w) {
            this.f748w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f729d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(j.f.f13920q);
        this.f729d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f731f = D(view.findViewById(j.f.f13904a));
        this.f732g = (ActionBarContextView) view.findViewById(j.f.f13909f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(j.f.f13906c);
        this.f730e = actionBarContainer;
        androidx.appcompat.widget.v vVar = this.f731f;
        if (vVar == null || this.f732g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f726a = vVar.getContext();
        boolean z10 = (this.f731f.q() & 4) != 0;
        if (z10) {
            this.f737l = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f726a);
        L(aVarB.a() || z10);
        J(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.f726a.obtainStyledAttributes(null, j.j.f13975a, j.a.f13834c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(j.j.f14033k, false)) {
            K(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.j.f14023i, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void J(boolean z10) {
        this.f743r = z10;
        if (z10) {
            this.f730e.setTabContainer(null);
            this.f731f.b(this.f734i);
        } else {
            this.f731f.b(null);
            this.f730e.setTabContainer(this.f734i);
        }
        boolean z11 = E() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f734i;
        if (scrollingTabContainerView != null) {
            if (z11) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f729d;
                if (actionBarOverlayLayout != null) {
                    y0.g0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f731f.t(!this.f743r && z11);
        this.f729d.setHasNonEmbeddedTabs(!this.f743r && z11);
    }

    private boolean M() {
        return this.f730e.isLaidOut();
    }

    private void N() {
        if (this.f748w) {
            return;
        }
        this.f748w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f729d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        O(false);
    }

    private void O(boolean z10) {
        if (z(this.f746u, this.f747v, this.f748w)) {
            if (this.f749x) {
                return;
            }
            this.f749x = true;
            C(z10);
            return;
        }
        if (this.f749x) {
            this.f749x = false;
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
        androidx.appcompat.view.b.a aVar = this.f740o;
        if (aVar != null) {
            aVar.a(this.f739n);
            this.f739n = null;
            this.f740o = null;
        }
    }

    public void B(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f750y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f744s != 0 || (!this.f751z && !z10)) {
            this.B.b(null);
            return;
        }
        this.f730e.setAlpha(1.0f);
        this.f730e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f730e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f730e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        f1 f1VarL = y0.e(this.f730e).l(f10);
        f1VarL.j(this.D);
        hVar2.c(f1VarL);
        if (this.f745t && (view = this.f733h) != null) {
            hVar2.c(y0.e(view).l(f10));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f750y = hVar2;
        hVar2.h();
    }

    public void C(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f750y;
        if (hVar != null) {
            hVar.a();
        }
        this.f730e.setVisibility(0);
        if (this.f744s == 0 && (this.f751z || z10)) {
            this.f730e.setTranslationY(0.0f);
            float f10 = -this.f730e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f730e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f730e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            f1 f1VarL = y0.e(this.f730e).l(0.0f);
            f1VarL.j(this.D);
            hVar2.c(f1VarL);
            if (this.f745t && (view2 = this.f733h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(y0.e(this.f733h).l(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f750y = hVar2;
            hVar2.h();
        } else {
            this.f730e.setAlpha(1.0f);
            this.f730e.setTranslationY(0.0f);
            if (this.f745t && (view = this.f733h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f729d;
        if (actionBarOverlayLayout != null) {
            y0.g0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f731f.h();
    }

    public void H(int i10, int i11) {
        int iQ = this.f731f.q();
        if ((i11 & 4) != 0) {
            this.f737l = true;
        }
        this.f731f.d((i10 & i11) | ((~i11) & iQ));
    }

    public void I(float f10) {
        y0.p0(this.f730e, f10);
    }

    public void K(boolean z10) {
        if (z10 && !this.f729d.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z10;
        this.f729d.setHideOnContentScrollEnabled(z10);
    }

    public void L(boolean z10) {
        this.f731f.n(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f747v) {
            this.f747v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f745t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f747v) {
            return;
        }
        this.f747v = true;
        O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f750y;
        if (hVar != null) {
            hVar.a();
            this.f750y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        androidx.appcompat.widget.v vVar = this.f731f;
        if (vVar == null || !vVar.c()) {
            return false;
        }
        this.f731f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f741p) {
            return;
        }
        this.f741p = z10;
        if (this.f742q.size() <= 0) {
            return;
        }
        android.support.v4.media.a.a(this.f742q.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f731f.q();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f727b == null) {
            TypedValue typedValue = new TypedValue();
            this.f726a.getTheme().resolveAttribute(j.a.f13838g, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f727b = new ContextThemeWrapper(this.f726a, i10);
            } else {
                this.f727b = this.f726a;
            }
        }
        return this.f727b;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        J(androidx.appcompat.view.a.b(this.f726a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f738m;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f744s = i10;
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z10) {
        if (this.f737l) {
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
        this.f751z = z10;
        if (z10 || (hVar = this.f750y) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f731f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b x(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f738m;
        if (dVar != null) {
            dVar.c();
        }
        this.f729d.setHideOnContentScrollEnabled(false);
        this.f732g.killMode();
        d dVar2 = new d(this.f732g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f738m = dVar2;
        dVar2.k();
        this.f732g.initForMode(dVar2);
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
                this.f731f.l(4);
                this.f732g.setVisibility(0);
                return;
            } else {
                this.f731f.l(0);
                this.f732g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            f1VarI2 = this.f731f.i(4, 100L);
            f1VarI = this.f732g.setupAnimatorToVisibility(0, 200L);
        } else {
            f1VarI = this.f731f.i(0, 200L);
            f1VarI2 = this.f732g.setupAnimatorToVisibility(8, 100L);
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
