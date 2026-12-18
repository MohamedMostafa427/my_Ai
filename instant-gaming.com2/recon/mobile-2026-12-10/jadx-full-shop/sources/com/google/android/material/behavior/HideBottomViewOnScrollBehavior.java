package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t5.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f9246q = k5.c.T;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f9247r = k5.c.W;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f9248s = k5.c.f14370d0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f9249a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9250c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9251e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeInterpolator f9252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimeInterpolator f9253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessibilityManager f9255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f9256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9257m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f9258n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9259o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewPropertyAnimator f9260p;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f9260p = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface c {
    }

    public HideBottomViewOnScrollBehavior() {
        this.f9249a = new LinkedHashSet();
        this.f9254j = 0;
        this.f9257m = true;
        this.f9258n = 2;
        this.f9259o = 0;
    }

    public static /* synthetic */ void E(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z10) {
        if (!z10) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.N()) {
            hideBottomViewOnScrollBehavior.T(view);
        }
    }

    private void K(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f9260p = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new b());
    }

    private void M(final View view) {
        if (this.f9255k == null) {
            this.f9255k = (AccessibilityManager) d0.a.k(view.getContext(), AccessibilityManager.class);
        }
        if (this.f9255k == null || this.f9256l != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: m5.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                HideBottomViewOnScrollBehavior.E(this.f15617a, view, z10);
            }
        };
        this.f9256l = touchExplorationStateChangeListener;
        this.f9255k.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        view.addOnAttachStateChangeListener(new a());
    }

    private void V(View view, int i10) {
        this.f9258n = i10;
        Iterator it = this.f9249a.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public void J(c cVar) {
        this.f9249a.add(cVar);
    }

    public void L() {
        this.f9249a.clear();
    }

    public boolean N() {
        return this.f9258n == 1;
    }

    public boolean O() {
        return this.f9258n == 2;
    }

    public void P(c cVar) {
        this.f9249a.remove(cVar);
    }

    public void Q(View view, int i10) {
        this.f9259o = i10;
        if (this.f9258n == 1) {
            view.setTranslationY(this.f9254j + i10);
        }
    }

    public void R(View view) {
        S(view, true);
    }

    public void S(View view, boolean z10) {
        AccessibilityManager accessibilityManager;
        if (N()) {
            return;
        }
        if (this.f9257m && (accessibilityManager = this.f9255k) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9260p;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        V(view, 1);
        int i10 = this.f9254j + this.f9259o;
        if (z10) {
            K(view, i10, this.f9251e, this.f9253i);
        } else {
            view.setTranslationY(i10);
        }
    }

    public void T(View view) {
        U(view, true);
    }

    public void U(View view, boolean z10) {
        if (O()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9260p;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        V(view, 2);
        if (z10) {
            K(view, 0, this.f9250c, this.f9252h);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f9254j = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f9250c = k.f(view.getContext(), f9246q, 225);
        this.f9251e = k.f(view.getContext(), f9247r, 175);
        Context context = view.getContext();
        int i11 = f9248s;
        this.f9252h = k.g(context, i11, l5.a.f15493d);
        this.f9253i = k.g(view.getContext(), i11, l5.a.f15492c);
        M(view);
        return super.l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            R(view);
        } else if (i11 < 0) {
            T(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9249a = new LinkedHashSet();
        this.f9254j = 0;
        this.f9257m = true;
        this.f9258n = 2;
        this.f9259o = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideBottomViewOnScrollBehavior.this.f9256l == null || HideBottomViewOnScrollBehavior.this.f9255k == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.f9255k.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.f9256l);
            HideBottomViewOnScrollBehavior.this.f9256l = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
