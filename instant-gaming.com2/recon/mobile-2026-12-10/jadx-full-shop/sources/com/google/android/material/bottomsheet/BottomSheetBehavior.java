package com.google.android.material.bottomsheet;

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
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.c0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import k5.k;
import k5.l;
import k5.m;
import q0.x1;
import q0.y0;
import r0.s;
import r0.v;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c implements t5.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f9333p0 = l.f14623j;
    private int A;
    private int B;
    private boolean C;
    private o D;
    private boolean E;
    private final h F;
    private ValueAnimator G;
    int H;
    int I;
    int J;
    float K;
    int L;
    float M;
    boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    int S;
    int T;
    b1.c U;
    private boolean V;
    private int W;
    private boolean X;
    private float Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9334a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    int f9335a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    int f9336b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9337c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    WeakReference f9338c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    WeakReference f9339d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9340e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    WeakReference f9341e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    WeakReference f9342f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ArrayList f9343g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f9344h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private VelocityTracker f9345h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9346i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    t5.f f9347i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9348j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    int f9349j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9350k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f9351k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9352l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    boolean f9353l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9354m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Map f9355m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i f9356n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    final SparseIntArray f9357n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f9358o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final b1.c.AbstractC0088c f9359o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9360p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9361q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9362r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9363s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9364t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f9365u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f9366v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f9367w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f9368x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f9369y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f9370z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f9376a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f9377c;

        a(View view, int i10) {
            this.f9376a = view;
            this.f9377c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.e1(this.f9376a, this.f9377c, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.X0(5);
            WeakReference weakReference = BottomSheetBehavior.this.f9338c0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((View) BottomSheetBehavior.this.f9338c0.get()).requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f9356n != null) {
                BottomSheetBehavior.this.f9356n.l0(fFloatValue);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d implements c0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9381a;

        d(boolean z10) {
            this.f9381a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.c0.d
        public x1 a(View view, x1 x1Var, c0.e eVar) {
            boolean z10;
            g0.b bVarF = x1Var.f(x1.l.e());
            g0.b bVarF2 = x1Var.f(x1.l.d());
            BottomSheetBehavior.this.B = bVarF.f13441b;
            boolean zN = c0.n(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f9364t) {
                BottomSheetBehavior.this.A = x1Var.i();
                paddingBottom = eVar.f9952d + BottomSheetBehavior.this.A;
            }
            if (BottomSheetBehavior.this.f9365u) {
                paddingLeft = (zN ? eVar.f9951c : eVar.f9949a) + bVarF.f13440a;
            }
            if (BottomSheetBehavior.this.f9366v) {
                paddingRight = (zN ? eVar.f9949a : eVar.f9951c) + bVarF.f13442c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f9368x) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = bVarF.f13440a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f9369y) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = bVarF.f13442c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f9370z) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = bVarF.f13441b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f9381a) {
                BottomSheetBehavior.this.f9362r = bVarF2.f13443d;
            }
            if (!BottomSheetBehavior.this.f9364t && !this.f9381a) {
                return x1Var;
            }
            BottomSheetBehavior.this.j1(false);
            return x1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends b1.c.AbstractC0088c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9383a;

        e() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f9336b0 + bottomSheetBehavior.n0()) / 2;
        }

        @Override // b1.c.AbstractC0088c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // b1.c.AbstractC0088c
        public int b(View view, int i10, int i11) {
            return j0.a.b(i10, BottomSheetBehavior.this.n0(), e(view));
        }

        @Override // b1.c.AbstractC0088c
        public int e(View view) {
            return BottomSheetBehavior.this.f0() ? BottomSheetBehavior.this.f9336b0 : BottomSheetBehavior.this.L;
        }

        @Override // b1.c.AbstractC0088c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.P) {
                BottomSheetBehavior.this.X0(1);
            }
        }

        @Override // b1.c.AbstractC0088c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.k0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // b1.c.AbstractC0088c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.N && bottomSheetBehavior.b1(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f9346i) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f9337c || Math.abs(view.getTop() - BottomSheetBehavior.this.n0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.J)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f9337c) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.J;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.L)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.c1()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.L) || BottomSheetBehavior.this.c1()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.I) < Math.abs(top - BottomSheetBehavior.this.L)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f9337c) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.J) >= Math.abs(top2 - BottomSheetBehavior.this.L) || BottomSheetBehavior.this.c1()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f9337c) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f9383a;
                if (BottomSheetBehavior.this.c1()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.Z0(jUptimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f9336b0)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.J) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.e1(view, i10, bottomSheetBehavior4.d1());
        }

        @Override // b1.c.AbstractC0088c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.S;
            if (i11 == 1 || bottomSheetBehavior.f9353l0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f9349j0 == i10) {
                WeakReference weakReference = bottomSheetBehavior.f9342f0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f9383a = SystemClock.uptimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f9338c0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9385a;

        f(int i10) {
            this.f9385a = i10;
        }

        @Override // r0.v
        public boolean a(View view, v.a aVar) {
            BottomSheetBehavior.this.W0(this.f9385a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f9334a = 0;
        this.f9337c = true;
        this.f9340e = false;
        this.f9360p = -1;
        this.f9361q = -1;
        this.F = new h(this, null);
        this.K = 0.5f;
        this.M = -1.0f;
        this.P = true;
        this.Q = true;
        this.S = 4;
        this.T = 4;
        this.Y = 0.1f;
        this.f9343g0 = new ArrayList();
        this.f9351k0 = -1;
        this.f9357n0 = new SparseIntArray();
        this.f9359o0 = new e();
    }

    private boolean A0(CoordinatorLayout coordinatorLayout, int i10, int i11) {
        WeakReference weakReference = this.f9342f0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.isPointInChildBounds(view, i10, i11);
    }

    private void C0(View view, s.a aVar, int i10) {
        y0.f0(view, aVar, null, h0(i10));
    }

    private void D0() {
        this.f9349j0 = -1;
        this.f9351k0 = -1;
        VelocityTracker velocityTracker = this.f9345h0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9345h0 = null;
        }
    }

    private void E0(SavedState savedState) {
        int i10 = this.f9334a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f9348j = savedState.f9372h;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f9337c = savedState.f9373i;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.N = savedState.f9374j;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.O = savedState.f9375k;
        }
    }

    private void F0(View view, Runnable runnable) {
        if (x0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private int X(View view, int i10, int i11) {
        return y0.c(view, view.getResources().getString(i10), h0(i11));
    }

    private void Y0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || u0() || this.f9350k) ? false : true;
        if (this.f9364t || this.f9365u || this.f9366v || this.f9368x || this.f9369y || this.f9370z || z10) {
            c0.f(view, new d(z10));
        }
    }

    private void Z() {
        int iD0 = d0();
        if (this.f9337c) {
            this.L = Math.max(this.f9336b0 - iD0, this.I);
        } else {
            this.L = this.f9336b0 - iD0;
        }
    }

    private float a0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    private boolean a1() {
        if (this.U != null) {
            return this.P || this.S == 1;
        }
        return false;
    }

    private void b0() {
        this.J = (int) (this.f9336b0 * (1.0f - this.K));
    }

    private float c0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f9356n == null || (weakReference = this.f9338c0) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f9338c0.get();
        if (!r0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(a0(this.f9356n.R(), rootWindowInsets.getRoundedCorner(0)), a0(this.f9356n.S(), rootWindowInsets.getRoundedCorner(1)));
    }

    private int d0() {
        int i10;
        if (this.f9350k) {
            return Math.min(Math.max(this.f9352l, this.f9336b0 - ((this.f9335a0 * 9) / 16)), this.Z) + this.A;
        }
        return (this.f9363s || this.f9364t || (i10 = this.f9362r) <= 0) ? this.f9348j + this.A : Math.max(this.f9348j, i10 + this.f9354m);
    }

    private float e0(int i10) {
        float f10;
        float fN0;
        int i11 = this.L;
        if (i10 > i11 || i11 == n0()) {
            int i12 = this.L;
            f10 = i12 - i10;
            fN0 = this.f9336b0 - i12;
        } else {
            int i13 = this.L;
            f10 = i13 - i10;
            fN0 = i13 - n0();
        }
        return f10 / fN0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1(View view, int i10, boolean z10) {
        int iP0 = p0(i10);
        b1.c cVar = this.U;
        if (cVar == null || (!z10 ? cVar.R(view, view.getLeft(), iP0) : cVar.P(view.getLeft(), iP0))) {
            X0(i10);
            return;
        }
        X0(2);
        h1(i10, true);
        this.F.c(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0() {
        return v0() && w0();
    }

    private void f1() {
        WeakReference weakReference = this.f9338c0;
        if (weakReference != null) {
            g1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f9339d0;
        if (weakReference2 != null) {
            g1((View) weakReference2.get(), 1);
        }
    }

    private void g0(View view, int i10) {
        if (view == null) {
            return;
        }
        y0.d0(view, 524288);
        y0.d0(view, 262144);
        y0.d0(view, 1048576);
        int i11 = this.f9357n0.get(i10, -1);
        if (i11 != -1) {
            y0.d0(view, i11);
            this.f9357n0.delete(i10);
        }
    }

    private void g1(View view, int i10) {
        if (view == null) {
            return;
        }
        g0(view, i10);
        if (!this.f9337c && this.S != 6) {
            this.f9357n0.put(i10, X(view, k.f14588c, 6));
        }
        if (this.N && w0() && this.S != 5) {
            C0(view, s.a.f17087y, 5);
        }
        int i11 = this.S;
        if (i11 == 3) {
            C0(view, s.a.f17086x, this.f9337c ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            C0(view, s.a.f17085w, this.f9337c ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            C0(view, s.a.f17086x, 4);
            C0(view, s.a.f17085w, 3);
        }
    }

    private v h0(int i10) {
        return new f(i10);
    }

    private void h1(int i10, boolean z10) {
        boolean zS0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.E == (zS0 = s0()) || this.f9356n == null) {
            return;
        }
        this.E = zS0;
        if (!z10 || (valueAnimator = this.G) == null) {
            ValueAnimator valueAnimator2 = this.G;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.G.cancel();
            }
            this.f9356n.l0(this.E ? c0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.G.reverse();
        } else {
            this.G.setFloatValues(this.f9356n.G(), zS0 ? c0() : 1.0f);
            this.G.start();
        }
    }

    private void i0(Context context) {
        if (this.D == null) {
            return;
        }
        i iVar = new i(this.D);
        this.f9356n = iVar;
        iVar.Y(context);
        ColorStateList colorStateList = this.f9358o;
        if (colorStateList != null) {
            this.f9356n.k0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f9356n.setTint(typedValue.data);
    }

    private void i1(boolean z10) {
        Map map;
        WeakReference weakReference = this.f9338c0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f9355m0 != null) {
                    return;
                } else {
                    this.f9355m0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f9338c0.get()) {
                    if (z10) {
                        this.f9355m0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f9340e) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f9340e && (map = this.f9355m0) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.f9355m0.get(childAt)).intValue());
                    }
                }
            }
            if (!z10) {
                this.f9355m0 = null;
            } else if (this.f9340e) {
                ((View) this.f9338c0.get()).sendAccessibilityEvent(8);
            }
        }
    }

    private void j0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c0(), 1.0f);
        this.G = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.G.addUpdateListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(boolean z10) {
        View view;
        if (this.f9338c0 != null) {
            Z();
            if (this.S != 4 || (view = (View) this.f9338c0.get()) == null) {
                return;
            }
            if (z10) {
                W0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    private int m0(int i10, int i11, int i12, int i13) {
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

    private int p0(int i10) {
        if (i10 == 3) {
            return n0();
        }
        if (i10 == 4) {
            return this.L;
        }
        if (i10 == 5) {
            return this.f9336b0;
        }
        if (i10 == 6) {
            return this.J;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float q0() {
        VelocityTracker velocityTracker = this.f9345h0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f9344h);
        return this.f9345h0.getYVelocity(this.f9349j0);
    }

    private boolean r0() {
        WeakReference weakReference = this.f9338c0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f9338c0.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean s0() {
        if (this.S == 3) {
            return this.C || r0();
        }
        return false;
    }

    private boolean x0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    private boolean z0(CoordinatorLayout coordinatorLayout, int i10, int i11) {
        WeakReference weakReference = this.f9341e0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.isPointInChildBounds(view, i10, i11);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.W = 0;
        this.X = false;
        return (i10 & 2) != 0;
    }

    public void B0(g gVar) {
        this.f9343g0.remove(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference weakReference;
        int i11 = 3;
        if (view.getTop() == n0()) {
            X0(3);
            return;
        }
        if (!y0() || ((weakReference = this.f9342f0) != null && view2 == weakReference.get() && this.X)) {
            if (this.W > 0) {
                if (!this.f9337c && view.getTop() > this.J) {
                    i11 = 6;
                }
            } else if (this.N && b1(view, q0())) {
                i11 = 5;
            } else if (this.W == 0) {
                int top = view.getTop();
                if (!this.f9337c) {
                    int i12 = this.J;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.L)) {
                            if (c1()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.L)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.I) >= Math.abs(top - this.L)) {
                    i11 = 4;
                }
            } else {
                if (!this.f9337c) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.J) < Math.abs(top2 - this.L)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            e1(view, i11, false);
            this.X = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.S == 1 && actionMasked == 0) {
            return true;
        }
        if (a1()) {
            this.U.G(motionEvent);
        }
        if (actionMasked == 0) {
            D0();
        }
        if (this.f9345h0 == null) {
            this.f9345h0 = VelocityTracker.obtain();
        }
        this.f9345h0.addMovement(motionEvent);
        if (a1() && actionMasked == 2 && !this.V && Math.abs(this.f9351k0 - motionEvent.getY()) > this.U.A()) {
            this.U.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.V;
    }

    void G0(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f9339d0) == null) {
            this.f9339d0 = new WeakReference(view);
            g1(view, 1);
        } else {
            g0((View) weakReference.get(), 1);
            this.f9339d0 = null;
        }
    }

    void H0(BottomSheetDragHandleView bottomSheetDragHandleView) {
        this.f9341e0 = bottomSheetDragHandleView != null ? new WeakReference(bottomSheetDragHandleView) : null;
    }

    public void I0(boolean z10) {
        this.P = z10;
    }

    public void J0(boolean z10) {
        this.Q = z10;
    }

    public void K0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.H = i10;
        h1(this.S, true);
    }

    public void L0(boolean z10) {
        if (this.f9337c == z10) {
            return;
        }
        this.f9337c = z10;
        if (this.f9338c0 != null) {
            Z();
        }
        X0((this.f9337c && this.S == 6) ? 3 : this.S);
        h1(this.S, true);
        f1();
    }

    public void M0(boolean z10) {
        this.f9363s = z10;
    }

    public void N0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.K = f10;
        if (this.f9338c0 != null) {
            b0();
        }
    }

    public void O0(boolean z10) {
        if (this.N != z10) {
            this.N = z10;
            if (!z10 && this.S == 5) {
                W0(4);
            }
            f1();
        }
    }

    public void P0(int i10) {
        this.f9361q = i10;
    }

    public void Q0(int i10) {
        this.f9360p = i10;
    }

    public void R0(int i10) {
        S0(i10, false);
    }

    public final void S0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f9350k) {
                return;
            } else {
                this.f9350k = true;
            }
        } else {
            if (!this.f9350k && this.f9348j == i10) {
                return;
            }
            this.f9350k = false;
            this.f9348j = Math.max(0, i10);
        }
        j1(z10);
    }

    public void T0(int i10) {
        this.f9334a = i10;
    }

    public void U0(int i10) {
        this.f9346i = i10;
    }

    public void V0(boolean z10) {
        this.O = z10;
    }

    public void W0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.N || i10 != 5) {
            int i11 = (i10 == 6 && this.f9337c && p0(i10) <= this.I) ? 3 : i10;
            WeakReference weakReference = this.f9338c0;
            if (weakReference == null || weakReference.get() == null) {
                X0(i10);
            } else {
                View view = (View) this.f9338c0.get();
                F0(view, new a(view, i11));
            }
        }
    }

    void X0(int i10) {
        View view;
        if (this.S == i10) {
            return;
        }
        this.S = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.N && i10 == 5)) {
            this.T = i10;
        }
        WeakReference weakReference = this.f9338c0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            i1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            i1(false);
        }
        h1(i10, true);
        for (int i11 = 0; i11 < this.f9343g0.size(); i11++) {
            ((g) this.f9343g0.get(i11)).c(view, i10);
        }
        f1();
    }

    public void Y(g gVar) {
        if (this.f9343g0.contains(gVar)) {
            return;
        }
        this.f9343g0.add(gVar);
    }

    public boolean Z0(long j10, float f10) {
        return false;
    }

    boolean b1(View view, float f10) {
        if (this.O) {
            return true;
        }
        if (w0() && view.getTop() >= this.L) {
            return Math.abs((((float) view.getTop()) + (f10 * this.Y)) - ((float) this.L)) / ((float) d0()) > 0.5f;
        }
        return false;
    }

    public boolean c1() {
        return false;
    }

    @Override // t5.b
    public void cancelBackProgress() {
        t5.f fVar = this.f9347i0;
        if (fVar == null) {
            return;
        }
        fVar.f();
    }

    public boolean d1() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f9338c0 = null;
        this.U = null;
        this.f9347i0 = null;
    }

    @Override // t5.b
    public void handleBackInvoked() {
        t5.f fVar = this.f9347i0;
        if (fVar == null) {
            return;
        }
        androidx.activity.b bVarC = fVar.c();
        if (bVarC == null || Build.VERSION.SDK_INT < 34) {
            W0(this.N ? 5 : 4);
        } else if (this.N) {
            this.f9347i0.h(bVarC, new b());
        } else {
            this.f9347i0.i(bVarC, null);
            W0(4);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f9338c0 = null;
        this.U = null;
        this.f9347i0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        b1.c cVar;
        if (!view.isShown() || !this.P) {
            this.V = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            D0();
        }
        if (this.f9345h0 == null) {
            this.f9345h0 = VelocityTracker.obtain();
        }
        this.f9345h0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            this.f9351k0 = y10;
            if (this.S != 2 && A0(coordinatorLayout, x10, y10)) {
                this.f9349j0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!z0(coordinatorLayout, x10, this.f9351k0)) {
                    this.f9353l0 = true;
                }
            }
            this.V = this.f9349j0 == -1 && !coordinatorLayout.isPointInChildBounds(view, x10, this.f9351k0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f9353l0 = false;
            this.f9349j0 = -1;
            if (this.V) {
                this.V = false;
                return false;
            }
        }
        if (!this.V && (cVar = this.U) != null && cVar.Q(motionEvent)) {
            return true;
        }
        WeakReference weakReference = this.f9342f0;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        return (actionMasked != 2 || view2 == null || this.V || this.S == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.U == null || (i10 = this.f9351k0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.U.A())) ? false : true;
    }

    void k0(int i10) {
        View view = (View) this.f9338c0.get();
        if (view == null || this.f9343g0.isEmpty()) {
            return;
        }
        float fE0 = e0(i10);
        for (int i11 = 0; i11 < this.f9343g0.size(); i11++) {
            ((g) this.f9343g0.get(i11)).b(view, fE0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f9338c0 == null) {
            this.f9352l = coordinatorLayout.getResources().getDimensionPixelSize(k5.e.f14454i);
            Y0(view);
            y0.B0(view, new com.google.android.material.bottomsheet.d(view));
            this.f9338c0 = new WeakReference(view);
            this.f9347i0 = new t5.f(view);
            i iVar = this.f9356n;
            if (iVar != null) {
                view.setBackground(iVar);
                i iVar2 = this.f9356n;
                float elevation = this.M;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                iVar2.j0(elevation);
            } else {
                ColorStateList colorStateList = this.f9358o;
                if (colorStateList != null) {
                    y0.n0(view, colorStateList);
                }
            }
            f1();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.U == null) {
            this.U = b1.c.p(coordinatorLayout, this.f9359o0);
        }
        int top = view.getTop();
        coordinatorLayout.onLayoutChild(view, i10);
        this.f9335a0 = coordinatorLayout.getWidth();
        this.f9336b0 = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.Z = height;
        int iMin = this.f9336b0;
        int i11 = iMin - height;
        int i12 = this.B;
        if (i11 < i12) {
            if (this.f9367w) {
                int i13 = this.f9361q;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.Z = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f9361q;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.Z = iMin2;
            }
        }
        this.I = Math.max(0, this.f9336b0 - this.Z);
        b0();
        Z();
        int i15 = this.S;
        if (i15 == 3) {
            y0.U(view, n0());
        } else if (i15 == 6) {
            y0.U(view, this.J);
        } else if (this.N && i15 == 5) {
            y0.U(view, this.f9336b0);
        } else if (i15 == 4) {
            y0.U(view, this.L);
        } else if (i15 == 1 || i15 == 2) {
            y0.U(view, top - view.getTop());
        }
        h1(this.S, false);
        this.f9342f0 = new WeakReference(l0(view));
        for (int i16 = 0; i16 < this.f9343g0.size(); i16++) {
            ((g) this.f9343g0.get(i16)).a(view);
        }
        return true;
    }

    View l0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewL0 = l0(viewGroup.getChildAt(i10));
                if (viewL0 != null) {
                    return viewL0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f9360p, marginLayoutParams.width), m0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f9361q, marginLayoutParams.height));
        return true;
    }

    public int n0() {
        if (this.f9337c) {
            return this.I;
        }
        return Math.max(this.H, this.f9367w ? 0 : this.B);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference weakReference;
        return y0() && (weakReference = this.f9342f0) != null && view2 == weakReference.get() && (!(this.S == 3 || this.R) || super.o(coordinatorLayout, view, view2, f10, f11));
    }

    public int o0() {
        return this.S;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f9342f0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!y0() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (!this.X && !this.Q && view2 == view3 && view2.canScrollVertically(1)) {
                    this.R = true;
                    return;
                }
                if (i13 < n0()) {
                    int iN0 = top - n0();
                    iArr[1] = iN0;
                    y0.U(view, -iN0);
                    X0(3);
                } else {
                    if (!this.P) {
                        return;
                    }
                    iArr[1] = i11;
                    y0.U(view, -i11);
                    X0(1);
                }
            } else if (i11 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.X && !this.Q && view2 == view3 && zCanScrollVertically) {
                    this.R = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i13 > this.L && !f0()) {
                        int i14 = top - this.L;
                        iArr[1] = i14;
                        y0.U(view, -i14);
                        X0(4);
                    } else {
                        if (!this.P) {
                            return;
                        }
                        iArr[1] = i11;
                        y0.U(view, -i11);
                        X0(1);
                    }
                }
            }
            k0(view.getTop());
            this.W = i11;
            this.X = true;
            this.R = false;
        }
    }

    @Override // t5.b
    public void startBackProgress(androidx.activity.b bVar) {
        t5.f fVar = this.f9347i0;
        if (fVar == null) {
            return;
        }
        fVar.j(bVar);
    }

    public boolean t0() {
        return this.f9337c;
    }

    public boolean u0() {
        return this.f9363s;
    }

    @Override // t5.b
    public void updateBackProgress(androidx.activity.b bVar) {
        t5.f fVar = this.f9347i0;
        if (fVar == null) {
            return;
        }
        fVar.l(bVar);
    }

    public boolean v0() {
        return this.N;
    }

    public boolean w0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.x(coordinatorLayout, view, savedState.a());
        E0(savedState);
        int i10 = savedState.f9371e;
        if (i10 == 1 || i10 == 2) {
            this.S = 4;
            this.T = 4;
        } else {
            this.S = i10;
            this.T = i10;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    public boolean y0() {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f9389c;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f9388b = false;
                b1.c cVar = BottomSheetBehavior.this.U;
                if (cVar != null && cVar.n(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f9387a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.S == 2) {
                    bottomSheetBehavior.X0(hVar2.f9387a);
                }
            }
        }

        private h() {
            this.f9389c = new a();
        }

        void c(int i10) {
            WeakReference weakReference = BottomSheetBehavior.this.f9338c0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f9387a = i10;
            if (this.f9388b) {
                return;
            }
            ((View) BottomSheetBehavior.this.f9338c0.get()).postOnAnimation(this.f9389c);
            this.f9388b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f9371e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9372h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f9373i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f9374j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f9375k;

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
            this.f9371e = parcel.readInt();
            this.f9372h = parcel.readInt();
            this.f9373i = parcel.readInt() == 1;
            this.f9374j = parcel.readInt() == 1;
            this.f9375k = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f9371e);
            parcel.writeInt(this.f9372h);
            parcel.writeInt(this.f9373i ? 1 : 0);
            parcel.writeInt(this.f9374j ? 1 : 0);
            parcel.writeInt(this.f9375k ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f9371e = bottomSheetBehavior.S;
            this.f9372h = bottomSheetBehavior.f9348j;
            this.f9373i = bottomSheetBehavior.f9337c;
            this.f9374j = bottomSheetBehavior.N;
            this.f9375k = bottomSheetBehavior.O;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f9334a = 0;
        this.f9337c = true;
        this.f9340e = false;
        this.f9360p = -1;
        this.f9361q = -1;
        this.F = new h(this, null);
        this.K = 0.5f;
        this.M = -1.0f;
        this.P = true;
        this.Q = true;
        this.S = 4;
        this.T = 4;
        this.Y = 0.1f;
        this.f9343g0 = new ArrayList();
        this.f9351k0 = -1;
        this.f9357n0 = new SparseIntArray();
        this.f9359o0 = new e();
        this.f9354m = context.getResources().getDimensionPixelSize(k5.e.M0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.D0);
        int i11 = m.H0;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.f9358o = u5.c.a(context, typedArrayObtainStyledAttributes, i11);
        }
        if (typedArrayObtainStyledAttributes.hasValue(m.f14642a1)) {
            this.D = o.e(context, attributeSet, k5.c.f14373f, f9333p0).m();
        }
        i0(context);
        j0();
        this.M = typedArrayObtainStyledAttributes.getDimension(m.G0, -1.0f);
        int i12 = m.E0;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            Q0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, -1));
        }
        int i13 = m.F0;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            P0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = m.O0;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i14);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            R0(i10);
        } else {
            R0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, -1));
        }
        O0(typedArrayObtainStyledAttributes.getBoolean(m.N0, false));
        M0(typedArrayObtainStyledAttributes.getBoolean(m.S0, false));
        L0(typedArrayObtainStyledAttributes.getBoolean(m.L0, true));
        V0(typedArrayObtainStyledAttributes.getBoolean(m.R0, false));
        I0(typedArrayObtainStyledAttributes.getBoolean(m.I0, true));
        J0(typedArrayObtainStyledAttributes.getBoolean(m.J0, true));
        T0(typedArrayObtainStyledAttributes.getInt(m.P0, 0));
        N0(typedArrayObtainStyledAttributes.getFloat(m.M0, 0.5f));
        int i15 = m.K0;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i15);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            K0(typedValuePeekValue2.data);
        } else {
            K0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i15, 0));
        }
        U0(typedArrayObtainStyledAttributes.getInt(m.Q0, 500));
        this.f9364t = typedArrayObtainStyledAttributes.getBoolean(m.W0, false);
        this.f9365u = typedArrayObtainStyledAttributes.getBoolean(m.X0, false);
        this.f9366v = typedArrayObtainStyledAttributes.getBoolean(m.Y0, false);
        this.f9367w = typedArrayObtainStyledAttributes.getBoolean(m.Z0, true);
        this.f9368x = typedArrayObtainStyledAttributes.getBoolean(m.T0, false);
        this.f9369y = typedArrayObtainStyledAttributes.getBoolean(m.U0, false);
        this.f9370z = typedArrayObtainStyledAttributes.getBoolean(m.V0, false);
        this.C = typedArrayObtainStyledAttributes.getBoolean(m.f14654b1, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f9344h = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class g {
        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);

        void a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}
