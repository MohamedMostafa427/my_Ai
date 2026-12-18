package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k5.k;
import k5.l;
import k5.m;
import q0.y0;
import r0.s;
import r0.v;
import t5.j;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c implements t5.b {
    private static final int D = k.f14591d0;
    private static final int E = l.A;
    private int A;
    private final Set B;
    private final b1.c.AbstractC0088c C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.c f10339a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10340c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f10341e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f10342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o f10343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f10344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b1.c f10349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10353s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10354t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10355u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WeakReference f10356v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private WeakReference f10357w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f10358x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private VelocityTracker f10359y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private j f10360z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends b1.c.AbstractC0088c {
        a() {
        }

        @Override // b1.c.AbstractC0088c
        public int a(View view, int i10, int i11) {
            return j0.a.b(i10, SideSheetBehavior.this.f10339a.g(), SideSheetBehavior.this.f10339a.f());
        }

        @Override // b1.c.AbstractC0088c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // b1.c.AbstractC0088c
        public int d(View view) {
            return SideSheetBehavior.this.f10352r + SideSheetBehavior.this.g0();
        }

        @Override // b1.c.AbstractC0088c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f10346l) {
                SideSheetBehavior.this.C0(1);
            }
        }

        @Override // b1.c.AbstractC0088c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewB0 = SideSheetBehavior.this.b0();
            if (viewB0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewB0.getLayoutParams()) != null) {
                SideSheetBehavior.this.f10339a.p(marginLayoutParams, view.getLeft(), view.getRight());
                viewB0.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.W(view, i10);
        }

        @Override // b1.c.AbstractC0088c
        public void l(View view, float f10, float f11) {
            int iS = SideSheetBehavior.this.S(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.H0(view, iS, sideSheetBehavior.G0());
        }

        @Override // b1.c.AbstractC0088c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f10347m == 1 || SideSheetBehavior.this.f10356v == null || SideSheetBehavior.this.f10356v.get() != view) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.C0(5);
            if (SideSheetBehavior.this.f10356v == null || SideSheetBehavior.this.f10356v.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.f10356v.get()).requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f10366c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(this.f10370a);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.f10365b = false;
            if (SideSheetBehavior.this.f10349o != null && SideSheetBehavior.this.f10349o.n(true)) {
                cVar.b(cVar.f10364a);
            } else if (SideSheetBehavior.this.f10347m == 2) {
                SideSheetBehavior.this.C0(cVar.f10364a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f10356v == null || SideSheetBehavior.this.f10356v.get() == null) {
                return;
            }
            this.f10364a = i10;
            if (this.f10365b) {
                return;
            }
            ((View) SideSheetBehavior.this.f10356v.get()).postOnAnimation(this.f10366c);
            this.f10365b = true;
        }
    }

    public SideSheetBehavior() {
        this.f10344j = new c();
        this.f10346l = true;
        this.f10347m = 5;
        this.f10348n = 5;
        this.f10351q = 0.1f;
        this.f10358x = -1;
        this.B = new LinkedHashSet();
        this.C = new a();
    }

    private void A0(View view, int i10) {
        z0(Gravity.getAbsoluteGravity(((CoordinatorLayout.f) view.getLayoutParams()).f2680c, i10) == 3 ? 1 : 0);
    }

    private boolean D0() {
        if (this.f10349o != null) {
            return this.f10346l || this.f10347m == 1;
        }
        return false;
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i10, View view, v.a aVar) {
        sideSheetBehavior.B0(i10);
        return true;
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.f10356v.get();
        if (view != null) {
            sideSheetBehavior.H0(view, i10, false);
        }
    }

    private boolean F0(View view) {
        return (view.isShown() || y0.o(view) != null) && this.f10346l;
    }

    public static /* synthetic */ void G(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.f10339a.o(marginLayoutParams, l5.a.c(i10, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(View view, int i10, boolean z10) {
        if (!s0(view, i10, z10)) {
            C0(i10);
        } else {
            C0(2);
            this.f10344j.b(i10);
        }
    }

    private void I0() {
        View view;
        WeakReference weakReference = this.f10356v;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        y0.d0(view, 262144);
        y0.d0(view, 1048576);
        if (this.f10347m != 5) {
            u0(view, s.a.f17087y, 5);
        }
        if (this.f10347m != 3) {
            u0(view, s.a.f17085w, 3);
        }
    }

    private void J0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference weakReference = this.f10356v;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f10356v.get();
        View viewB0 = b0();
        if (viewB0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewB0.getLayoutParams()) == null) {
            return;
        }
        this.f10339a.o(marginLayoutParams, (int) ((this.f10352r * view.getScaleX()) + this.f10355u));
        viewB0.requestLayout();
    }

    private void K0(o oVar) {
        i iVar = this.f10341e;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(oVar);
        }
    }

    private void L0(View view) {
        int i10 = this.f10347m == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int Q(int i10, View view) {
        int i11 = this.f10347m;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f10339a.h(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f10339a.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f10347m);
    }

    private float R(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int S(View view, float f10, float f11) {
        if (q0(f10)) {
            return 3;
        }
        if (E0(view, f10)) {
            return (this.f10339a.m(f10, f11) || this.f10339a.l(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && d.a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - c0()) < Math.abs(left - this.f10339a.e()) ? 3 : 5;
    }

    private void T() {
        WeakReference weakReference = this.f10357w;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f10357w = null;
    }

    private v U(final int i10) {
        return new v() { // from class: y5.a
            @Override // r0.v
            public final boolean a(View view, v.a aVar) {
                return SideSheetBehavior.E(this.f18730a, i10, view, aVar);
            }
        };
    }

    private void V(Context context) {
        if (this.f10343i == null) {
            return;
        }
        i iVar = new i(this.f10343i);
        this.f10341e = iVar;
        iVar.Y(context);
        ColorStateList colorStateList = this.f10342h;
        if (colorStateList != null) {
            this.f10341e.k0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f10341e.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(View view, int i10) {
        if (this.B.isEmpty()) {
            return;
        }
        this.f10339a.b(i10);
        Iterator it = this.B.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    private void X(View view) {
        if (y0.o(view) == null) {
            y0.l0(view, view.getResources().getString(D));
        }
    }

    private int Y(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, RecyclerView.UNDEFINED_DURATION);
    }

    private ValueAnimator.AnimatorUpdateListener a0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewB0 = b0();
        if (viewB0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewB0.getLayoutParams()) == null) {
            return null;
        }
        final int iC = this.f10339a.c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: y5.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.G(this.f18734a, marginLayoutParams, iC, viewB0, valueAnimator);
            }
        };
    }

    private int d0() {
        com.google.android.material.sidesheet.c cVar = this.f10339a;
        return (cVar == null || cVar.j() == 0) ? 5 : 3;
    }

    private CoordinatorLayout.f m0() {
        View view;
        WeakReference weakReference = this.f10356v;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) view.getLayoutParams();
    }

    private boolean n0() {
        CoordinatorLayout.f fVarM0 = m0();
        return fVarM0 != null && ((ViewGroup.MarginLayoutParams) fVarM0).leftMargin > 0;
    }

    private boolean o0() {
        CoordinatorLayout.f fVarM0 = m0();
        return fVarM0 != null && ((ViewGroup.MarginLayoutParams) fVarM0).rightMargin > 0;
    }

    private boolean p0(MotionEvent motionEvent) {
        return D0() && R((float) this.A, motionEvent.getX()) > ((float) this.f10349o.A());
    }

    private boolean q0(float f10) {
        return this.f10339a.k(f10);
    }

    private boolean r0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    private boolean s0(View view, int i10, boolean z10) {
        int iH0 = h0(i10);
        b1.c cVarL0 = l0();
        if (cVarL0 == null) {
            return false;
        }
        if (z10) {
            return cVarL0.P(iH0, view.getTop());
        }
        return cVarL0.R(view, iH0, view.getTop());
    }

    private void t0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f10357w != null || (i10 = this.f10358x) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f10357w = new WeakReference(viewFindViewById);
    }

    private void u0(View view, s.a aVar, int i10) {
        y0.f0(view, aVar, null, U(i10));
    }

    private void v0() {
        VelocityTracker velocityTracker = this.f10359y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f10359y = null;
        }
    }

    private void w0(View view, Runnable runnable) {
        if (r0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void z0(int i10) {
        com.google.android.material.sidesheet.c cVar = this.f10339a;
        if (cVar == null || cVar.j() != i10) {
            if (i10 == 0) {
                this.f10339a = new com.google.android.material.sidesheet.b(this);
                if (this.f10343i == null || o0()) {
                    return;
                }
                o.b bVarW = this.f10343i.w();
                bVarW.I(0.0f).z(0.0f);
                K0(bVarW.m());
                return;
            }
            if (i10 == 1) {
                this.f10339a = new com.google.android.material.sidesheet.a(this);
                if (this.f10343i == null || n0()) {
                    return;
                }
                o.b bVarW2 = this.f10343i.w();
                bVarW2.E(0.0f).v(0.0f);
                K0(bVarW2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    public void B0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.f10356v;
        if (weakReference == null || weakReference.get() == null) {
            C0(i10);
        } else {
            w0((View) this.f10356v.get(), new Runnable() { // from class: y5.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.F(this.f18732a, i10);
                }
            });
        }
    }

    void C0(int i10) {
        View view;
        if (this.f10347m == i10) {
            return;
        }
        this.f10347m = i10;
        if (i10 == 3 || i10 == 5) {
            this.f10348n = i10;
        }
        WeakReference weakReference = this.f10356v;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        L0(view);
        Iterator it = this.B.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
        I0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f10347m == 1 && actionMasked == 0) {
            return true;
        }
        if (D0()) {
            this.f10349o.G(motionEvent);
        }
        if (actionMasked == 0) {
            v0();
        }
        if (this.f10359y == null) {
            this.f10359y = VelocityTracker.obtain();
        }
        this.f10359y.addMovement(motionEvent);
        if (D0() && actionMasked == 2 && !this.f10350p && p0(motionEvent)) {
            this.f10349o.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f10350p;
    }

    boolean E0(View view, float f10) {
        return this.f10339a.n(view, f10);
    }

    public boolean G0() {
        return true;
    }

    int Z() {
        return this.f10352r;
    }

    public View b0() {
        WeakReference weakReference = this.f10357w;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int c0() {
        return this.f10339a.d();
    }

    @Override // t5.b
    public void cancelBackProgress() {
        j jVar = this.f10360z;
        if (jVar == null) {
            return;
        }
        jVar.f();
    }

    public float e0() {
        return this.f10351q;
    }

    float f0() {
        return 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f10356v = null;
        this.f10349o = null;
        this.f10360z = null;
    }

    int g0() {
        return this.f10355u;
    }

    int h0(int i10) {
        if (i10 == 3) {
            return c0();
        }
        if (i10 == 5) {
            return this.f10339a.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    @Override // t5.b
    public void handleBackInvoked() {
        j jVar = this.f10360z;
        if (jVar == null) {
            return;
        }
        androidx.activity.b bVarC = jVar.c();
        if (bVarC == null || Build.VERSION.SDK_INT < 34) {
            B0(5);
        } else {
            this.f10360z.h(bVarC, d0(), new b(), a0());
        }
    }

    int i0() {
        return this.f10354t;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f10356v = null;
        this.f10349o = null;
        this.f10360z = null;
    }

    int j0() {
        return this.f10353s;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        b1.c cVar;
        if (!F0(view)) {
            this.f10350p = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v0();
        }
        if (this.f10359y == null) {
            this.f10359y = VelocityTracker.obtain();
        }
        this.f10359y.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.A = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f10350p) {
            this.f10350p = false;
            return false;
        }
        return (this.f10350p || (cVar = this.f10349o) == null || !cVar.Q(motionEvent)) ? false : true;
    }

    int k0() {
        return 500;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f10356v == null) {
            this.f10356v = new WeakReference(view);
            this.f10360z = new j(view);
            i iVar = this.f10341e;
            if (iVar != null) {
                view.setBackground(iVar);
                i iVar2 = this.f10341e;
                float elevation = this.f10345k;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                iVar2.j0(elevation);
            } else {
                ColorStateList colorStateList = this.f10342h;
                if (colorStateList != null) {
                    y0.n0(view, colorStateList);
                }
            }
            L0(view);
            I0();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            X(view);
        }
        A0(view, i10);
        if (this.f10349o == null) {
            this.f10349o = b1.c.p(coordinatorLayout, this.C);
        }
        int iH = this.f10339a.h(view);
        coordinatorLayout.onLayoutChild(view, i10);
        this.f10353s = coordinatorLayout.getWidth();
        this.f10354t = this.f10339a.i(coordinatorLayout);
        this.f10352r = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f10355u = marginLayoutParams != null ? this.f10339a.a(marginLayoutParams) : 0;
        y0.T(view, Q(iH, view));
        t0(coordinatorLayout);
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
        }
        return true;
    }

    b1.c l0() {
        return this.f10349o;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(Y(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), Y(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    @Override // t5.b
    public void startBackProgress(androidx.activity.b bVar) {
        j jVar = this.f10360z;
        if (jVar == null) {
            return;
        }
        jVar.j(bVar);
    }

    @Override // t5.b
    public void updateBackProgress(androidx.activity.b bVar) {
        j jVar = this.f10360z;
        if (jVar == null) {
            return;
        }
        jVar.l(bVar, d0());
        J0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.a() != null) {
            super.x(coordinatorLayout, view, savedState.a());
        }
        int i10 = savedState.f10361e;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f10347m = i10;
        this.f10348n = i10;
    }

    public void x0(int i10) {
        this.f10358x = i10;
        T();
        WeakReference weakReference = this.f10356v;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !view.isLaidOut()) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    public void y0(boolean z10) {
        this.f10346l = z10;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f10361e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10361e = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10361e);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f10361e = sideSheetBehavior.f10347m;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10344j = new c();
        this.f10346l = true;
        this.f10347m = 5;
        this.f10348n = 5;
        this.f10351q = 0.1f;
        this.f10358x = -1;
        this.B = new LinkedHashSet();
        this.C = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.I9);
        int i10 = m.K9;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.f10342h = u5.c.a(context, typedArrayObtainStyledAttributes, i10);
        }
        if (typedArrayObtainStyledAttributes.hasValue(m.N9)) {
            this.f10343i = o.e(context, attributeSet, 0, E).m();
        }
        int i11 = m.M9;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            x0(typedArrayObtainStyledAttributes.getResourceId(i11, -1));
        }
        V(context);
        this.f10345k = typedArrayObtainStyledAttributes.getDimension(m.J9, -1.0f);
        y0(typedArrayObtainStyledAttributes.getBoolean(m.L9, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f10340c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
