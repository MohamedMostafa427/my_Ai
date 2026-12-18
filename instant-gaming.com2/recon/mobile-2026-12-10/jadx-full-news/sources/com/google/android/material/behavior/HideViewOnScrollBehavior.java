package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t5.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f9249s = k5.c.T;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f9250t = k5.c.W;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f9251u = k5.c.f14353d0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f9252a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessibilityManager f9253c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f9254e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LinkedHashSet f9256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TimeInterpolator f9259l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TimeInterpolator f9260m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9261n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9262o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9263p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewPropertyAnimator f9264q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9265r;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideViewOnScrollBehavior.this.f9264q = null;
        }
    }

    public HideViewOnScrollBehavior() {
        this.f9255h = true;
        this.f9256i = new LinkedHashSet();
        this.f9261n = 0;
        this.f9262o = 2;
        this.f9263p = 0;
        this.f9265r = false;
    }

    public static /* synthetic */ void E(HideViewOnScrollBehavior hideViewOnScrollBehavior, View view, boolean z10) {
        if (hideViewOnScrollBehavior.f9255h && z10 && hideViewOnScrollBehavior.O()) {
            hideViewOnScrollBehavior.R(view);
        }
    }

    private void J(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f9264q = this.f9252a.d(view, i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new b());
    }

    private void K(final View view) {
        if (this.f9253c == null) {
            this.f9253c = (AccessibilityManager) d0.a.k(view.getContext(), AccessibilityManager.class);
        }
        if (this.f9253c == null || this.f9254e != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: m5.b
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideViewOnScrollBehavior.E(this.f15603a, view, z10);
            }
        };
        this.f9254e = touchExplorationStateChangeListener;
        this.f9253c.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new a());
    }

    private boolean L(int i10) {
        return i10 == 80 || i10 == 81;
    }

    private boolean M(int i10) {
        return i10 == 3 || i10 == 19;
    }

    private void P(View view, int i10) {
        if (this.f9265r) {
            return;
        }
        int i11 = ((CoordinatorLayout.f) view.getLayoutParams()).f2685c;
        if (L(i11)) {
            Q(1);
        } else {
            Q(M(Gravity.getAbsoluteGravity(i11, i10)) ? 2 : 0);
        }
    }

    private void Q(int i10) {
        d dVar = this.f9252a;
        if (dVar == null || dVar.c() != i10) {
            if (i10 == 0) {
                this.f9252a = new c();
                return;
            }
            if (i10 == 1) {
                this.f9252a = new com.google.android.material.behavior.a();
                return;
            }
            if (i10 == 2) {
                this.f9252a = new com.google.android.material.behavior.b();
                return;
            }
            throw new IllegalArgumentException("Invalid view edge position value: " + i10 + ". Must be 0, 1 or 2.");
        }
    }

    private void V(View view, int i10) {
        this.f9262o = i10;
        Iterator it = this.f9256i.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public boolean N() {
        return this.f9262o == 2;
    }

    public boolean O() {
        return this.f9262o == 1;
    }

    public void R(View view) {
        S(view, true);
    }

    public void S(View view, boolean z10) {
        if (N()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9264q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        V(view, 2);
        int iB = this.f9252a.b();
        if (z10) {
            J(view, iB, this.f9257j, this.f9259l);
        } else {
            this.f9252a.e(view, iB);
        }
    }

    public void T(View view) {
        U(view, true);
    }

    public void U(View view, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (O()) {
            return;
        }
        if (this.f9255h && (accessibilityManager = this.f9253c) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9264q;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        V(view, 1);
        int i10 = this.f9261n + this.f9263p;
        if (z10) {
            J(view, i10, this.f9258k, this.f9260m);
        } else {
            this.f9252a.e(view, i10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        K(view);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        P(view, i10);
        this.f9261n = this.f9252a.a(view, marginLayoutParams);
        this.f9257j = k.f(view.getContext(), f9249s, 225);
        this.f9258k = k.f(view.getContext(), f9250t, 175);
        Context context = view.getContext();
        int i11 = f9251u;
        this.f9259l = k.g(context, i11, l5.a.f15477d);
        this.f9260m = k.g(view.getContext(), i11, l5.a.f15476c);
        return super.l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            T(view);
        } else if (i11 < 0) {
            R(view);
        }
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9255h = true;
        this.f9256i = new LinkedHashSet();
        this.f9261n = 0;
        this.f9262o = 2;
        this.f9263p = 0;
        this.f9265r = false;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideViewOnScrollBehavior.this.f9254e == null || HideViewOnScrollBehavior.this.f9253c == null) {
                return;
            }
            HideViewOnScrollBehavior.this.f9253c.removeTouchExplorationStateChangeListener(HideViewOnScrollBehavior.this.f9254e);
            HideViewOnScrollBehavior.this.f9254e = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
