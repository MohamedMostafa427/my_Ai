package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SearchView f10251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f10252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClippableRoundedCornerLayout f10253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FrameLayout f10254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f10255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Toolbar f10256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Toolbar f10257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinearLayout f10258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f10259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final EditText f10260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ImageButton f10261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final View f10262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final TouchObserverFrameLayout f10263m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final t5.i f10264n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AnimatorSet f10265o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SearchBar f10266p;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!e0.this.f10251a.isAdjustNothingSoftInputMode()) {
                e0.this.f10251a.requestFocusAndShowKeyboardIfNeeded();
            }
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e0.this.f10253c.setVisibility(0);
            e0.this.f10266p.stopOnLoadAnimation();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e0.this.f10253c.setVisibility(8);
            if (!e0.this.f10251a.isAdjustNothingSoftInputMode()) {
                e0.this.f10251a.clearFocusAndHideKeyboard();
            }
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!e0.this.f10251a.isAdjustNothingSoftInputMode()) {
                e0.this.f10251a.requestFocusAndShowKeyboardIfNeeded();
            }
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e0.this.f10253c.setVisibility(0);
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.SHOWING);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e0.this.f10253c.setVisibility(8);
            if (!e0.this.f10251a.isAdjustNothingSoftInputMode()) {
                e0.this.f10251a.clearFocusAndHideKeyboard();
            }
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e0.this.f10251a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10271a;

        e(boolean z10) {
            this.f10271a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e0.this.d0(this.f10271a ? 1.0f : 0.0f);
            e0.this.f10260j.setAlpha(1.0f);
            if (e0.this.f10266p != null) {
                e0.this.f10266p.getTextView().setAlpha(1.0f);
            }
            e0.this.f10260j.setClipBounds(null);
            e0.this.f10253c.resetClipBoundsAndCornerRadii();
            if (this.f10271a) {
                return;
            }
            e0.this.f10264n.j();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e0.this.d0(this.f10271a ? 0.0f : 1.0f);
        }
    }

    e0(SearchView searchView) {
        this.f10251a = searchView;
        this.f10252b = searchView.scrim;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.rootView;
        this.f10253c = clippableRoundedCornerLayout;
        this.f10254d = searchView.headerContainer;
        this.f10255e = searchView.toolbarContainer;
        this.f10256f = searchView.toolbar;
        this.f10257g = searchView.dummyToolbar;
        this.f10259i = searchView.searchPrefix;
        this.f10260j = searchView.editText;
        this.f10261k = searchView.clearButton;
        this.f10262l = searchView.divider;
        this.f10263m = searchView.contentContainer;
        this.f10258h = searchView.textContainer;
        this.f10264n = new t5.i(clippableRoundedCornerLayout);
    }

    private AnimatorSet A(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        q(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        return animatorSet;
    }

    private AnimatorSet B(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        r(animatorSet);
        o(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        return animatorSet;
    }

    private Animator C(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15474a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(this.f10261k));
        return valueAnimatorOfFloat;
    }

    private Animator D(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15474a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(this.f10262l, this.f10263m));
        return valueAnimatorOfFloat;
    }

    private Animator E(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(D(z10), G(z10), F(z10));
        return animatorSet;
    }

    private Animator F(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.g(this.f10263m));
        return valueAnimatorOfFloat;
    }

    private Animator G(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f10263m.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.n(this.f10262l));
        return valueAnimatorOfFloat;
    }

    private Animator H(boolean z10) {
        Toolbar toolbar = this.f10257g;
        return S(z10, toolbar, K(toolbar), L());
    }

    private Animator I(boolean z10) {
        return T(z10, this.f10260j);
    }

    private AnimatorSet J(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f10265o == null) {
            animatorSet.playTogether(A(z10), B(z10));
        }
        animatorSet.playTogether(O(z10), N(z10), C(z10), E(z10), M(z10), H(z10), y(z10), I(z10), P(z10), Q(z10));
        animatorSet.addListener(new e(z10));
        return animatorSet;
    }

    private int K(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int iW = W(this.f10266p);
        return com.google.android.material.internal.c0.n(this.f10266p) ? iW - marginEnd : ((iW + this.f10266p.getWidth()) + marginEnd) - this.f10251a.getWidth();
    }

    private int L() {
        return (X(this.f10266p) + (this.f10266p.getHeight() / 2)) - (this.f10255e.getTop() + (this.f10255e.getHeight() / 2));
    }

    private Animator M(boolean z10) {
        FrameLayout frameLayout = this.f10254d;
        return S(z10, frameLayout, K(frameLayout), L());
    }

    private Animator N(boolean z10) {
        Rect rectP = this.f10264n.p();
        Rect rectO = this.f10264n.o();
        if (rectP == null) {
            rectP = com.google.android.material.internal.c0.c(this.f10251a);
        }
        if (rectO == null) {
            rectO = com.google.android.material.internal.c0.b(this.f10253c, this.f10266p);
        }
        final Rect rect = new Rect(rectO);
        final float cornerSize = this.f10266p.getCornerSize();
        final float[] fArrA0 = a0(this.f10253c.getCornerRadii(), this.f10264n.n());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new com.google.android.material.internal.t(rect), rectO, rectP);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e0.g(this.f10308a, cornerSize, fArrA0, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        return valueAnimatorOfObject;
    }

    private Animator O(boolean z10) {
        TimeInterpolator timeInterpolator = z10 ? l5.a.f15474a : l5.a.f15475b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.f(this.f10252b));
        return valueAnimatorOfFloat;
    }

    private Animator P(boolean z10) {
        return T(z10, this.f10259i);
    }

    private AnimatorSet Q(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        v(animatorSet);
        t(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15474a));
        return animatorSet;
    }

    private AnimatorSet R(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(V());
        q(animatorSet);
        animatorSet.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    private Animator S(boolean z10, View view, int i10, int i11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.m(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i11, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.p.n(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        return animatorSet;
    }

    private Animator T(boolean z10, View view) {
        TextView placeholderTextView = this.f10266p.getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z10) {
            placeholderTextView = this.f10266p.getTextView();
        }
        return S(z10, view, W(placeholderTextView) - (view.getLeft() + this.f10258h.getLeft()), L());
    }

    private int U(View view, View view2) {
        if (view != null) {
            return W(view) - W(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.f10266p.getPaddingStart();
        int iW = W(this.f10266p);
        return com.google.android.material.internal.c0.n(this.f10266p) ? (((iW + this.f10266p.getWidth()) + marginStart) - paddingStart) - this.f10251a.getRight() : (iW - marginStart) + paddingStart;
    }

    private Animator V() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f10253c.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.n(this.f10253c));
        return valueAnimatorOfFloat;
    }

    private int W(View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f10251a.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    private int X(View view) {
        int top = view.getTop();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.f10251a.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return top;
    }

    private static float[] Z(float f10, float[] fArr, float f11) {
        return new float[]{l5.a.a(f10, fArr[0], f11), l5.a.a(f10, fArr[1], f11), l5.a.a(f10, fArr[2], f11), l5.a.a(f10, fArr[3], f11), l5.a.a(f10, fArr[4], f11), l5.a.a(f10, fArr[5], f11), l5.a.a(f10, fArr[6], f11), l5.a.a(f10, fArr[7], f11)};
    }

    public static /* synthetic */ void a(e0 e0Var) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = e0Var.f10253c;
        clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
        AnimatorSet animatorSetR = e0Var.R(true);
        animatorSetR.addListener(e0Var.new c());
        animatorSetR.start();
    }

    private static float[] a0(float[] fArr, float[] fArr2) {
        return new float[]{Math.max(fArr[0], fArr2[0]), Math.max(fArr[1], fArr2[1]), Math.max(fArr[2], fArr2[2]), Math.max(fArr[3], fArr2[3]), Math.max(fArr[4], fArr2[4]), Math.max(fArr[5], fArr2[5]), Math.max(fArr[6], fArr2[6]), Math.max(fArr[7], fArr2[7])};
    }

    public static /* synthetic */ void b(e0 e0Var, ValueAnimator valueAnimator) {
        e0Var.f10260j.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        e0Var.f10266p.getTextView().setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void c(e0 e0Var, Rect rect, ValueAnimator valueAnimator) {
        e0Var.getClass();
        rect.right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        e0Var.f10260j.setClipBounds(rect);
    }

    private void c0(float f10) {
        ActionMenuView actionMenuViewA;
        if (!this.f10251a.isMenuItemsAnimated() || (actionMenuViewA = com.google.android.material.internal.a0.a(this.f10256f)) == null) {
            return;
        }
        actionMenuViewA.setAlpha(f10);
    }

    public static /* synthetic */ void d(e0 e0Var) {
        AnimatorSet animatorSetJ = e0Var.J(true);
        animatorSetJ.addListener(e0Var.new a());
        animatorSetJ.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(float f10) {
        this.f10261k.setAlpha(f10);
        this.f10262l.setAlpha(f10);
        this.f10263m.setAlpha(f10);
        c0(f10);
    }

    private void e0(Drawable drawable) {
        if (drawable instanceof l.b) {
            ((l.b) drawable).setProgress(1.0f);
        }
        if (drawable instanceof com.google.android.material.internal.h) {
            ((com.google.android.material.internal.h) drawable).a(1.0f);
        }
    }

    private void f0(Toolbar toolbar) {
        ActionMenuView actionMenuViewA = com.google.android.material.internal.a0.a(toolbar);
        if (actionMenuViewA != null) {
            for (int i10 = 0; i10 < actionMenuViewA.getChildCount(); i10++) {
                View childAt = actionMenuViewA.getChildAt(i10);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public static /* synthetic */ void g(e0 e0Var, float f10, float[] fArr, Rect rect, ValueAnimator valueAnimator) {
        e0Var.getClass();
        e0Var.f10253c.updateClipBoundsAndCornerRadii(rect, Z(f10, fArr, valueAnimator.getAnimatedFraction()));
    }

    private void h0() {
        Menu menu = this.f10257g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f10266p.getMenuResId() == -1 || !this.f10251a.isMenuItemsAnimated()) {
            this.f10257g.setVisibility(8);
            return;
        }
        this.f10257g.inflateMenu(this.f10266p.getMenuResId());
        f0(this.f10257g);
        this.f10257g.setVisibility(0);
    }

    private AnimatorSet k0() {
        if (this.f10251a.isAdjustNothingSoftInputMode()) {
            this.f10251a.clearFocusAndHideKeyboard();
        }
        AnimatorSet animatorSetJ = J(false);
        animatorSetJ.addListener(new b());
        animatorSetJ.start();
        return animatorSetJ;
    }

    private AnimatorSet l0() {
        if (this.f10251a.isAdjustNothingSoftInputMode()) {
            this.f10251a.clearFocusAndHideKeyboard();
        }
        AnimatorSet animatorSetR = R(false);
        animatorSetR.addListener(new d());
        animatorSetR.start();
        return animatorSetR;
    }

    private void m0() {
        if (this.f10251a.isAdjustNothingSoftInputMode()) {
            this.f10251a.requestFocusAndShowKeyboardIfNeeded();
        }
        this.f10251a.setTransitionState(SearchView.TransitionState.SHOWING);
        h0();
        this.f10260j.setText(this.f10266p.getText());
        EditText editText = this.f10260j;
        editText.setSelection(editText.getText().length());
        this.f10253c.setVisibility(4);
        this.f10253c.post(new Runnable() { // from class: com.google.android.material.search.y
            @Override // java.lang.Runnable
            public final void run() {
                e0.d(this.f10313a);
            }
        });
    }

    private void n0() {
        if (this.f10251a.isAdjustNothingSoftInputMode()) {
            final SearchView searchView = this.f10251a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.b0
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.requestFocusAndShowKeyboardIfNeeded();
                }
            }, 150L);
        }
        this.f10253c.setVisibility(4);
        this.f10253c.post(new Runnable() { // from class: com.google.android.material.search.c0
            @Override // java.lang.Runnable
            public final void run() {
                e0.a(this.f10242a);
            }
        });
    }

    private void o(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewA = com.google.android.material.internal.a0.a(this.f10256f);
        if (actionMenuViewA == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(U(com.google.android.material.internal.a0.a(this.f10266p), actionMenuViewA), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.m(actionMenuViewA));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.p.n(actionMenuViewA));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    private void p(AnimatorSet animatorSet, final ImageButton imageButton) {
        SearchBar searchBar = this.f10266p;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                imageButton.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
    }

    private void q(AnimatorSet animatorSet) {
        ImageButton imageButtonD = com.google.android.material.internal.a0.d(this.f10256f);
        if (imageButtonD == null) {
            return;
        }
        Drawable drawableQ = h0.a.q(imageButtonD.getDrawable());
        if (!this.f10251a.isAnimatedNavigationIcon()) {
            e0(drawableQ);
            return;
        }
        s(animatorSet, drawableQ);
        u(animatorSet, drawableQ);
        p(animatorSet, imageButtonD);
    }

    private void r(AnimatorSet animatorSet) {
        ImageButton imageButtonD = com.google.android.material.internal.a0.d(this.f10256f);
        if (imageButtonD == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(U(com.google.android.material.internal.a0.d(this.f10266p), imageButtonD), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.p.m(imageButtonD));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(L(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.p.n(imageButtonD));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    private void s(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof l.b) {
            final l.b bVar = (l.b) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.x
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    bVar.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private void t(AnimatorSet animatorSet) {
        if (this.f10266p == null || !TextUtils.equals(this.f10260j.getText(), this.f10266p.getText())) {
            return;
        }
        final Rect rect = new Rect(0, 0, this.f10260j.getWidth(), this.f10260j.getHeight());
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f10266p.getTextView().getWidth(), this.f10260j.getWidth());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e0.c(this.f10306a, rect, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfInt);
    }

    private void u(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof com.google.android.material.internal.h) {
            final com.google.android.material.internal.h hVar = (com.google.android.material.internal.h) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.z
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    hVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    private void v(AnimatorSet animatorSet) {
        if (this.f10266p == null || TextUtils.equals(this.f10260j.getText(), this.f10266p.getText())) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e0.b(this.f10239a, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat);
    }

    private Animator y(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.u.a(z10, l5.a.f15475b));
        if (this.f10251a.isMenuItemsAnimated()) {
            valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.i(com.google.android.material.internal.a0.a(this.f10257g), com.google.android.material.internal.a0.a(this.f10256f)));
        }
        return valueAnimatorOfFloat;
    }

    AnimatorSet Y() {
        return this.f10266p != null ? k0() : l0();
    }

    public androidx.activity.b b0() {
        return this.f10264n.c();
    }

    void g0(SearchBar searchBar) {
        this.f10266p = searchBar;
    }

    void i0() {
        if (this.f10266p != null) {
            m0();
        } else {
            n0();
        }
    }

    void j0(androidx.activity.b bVar) {
        this.f10264n.v(bVar, this.f10266p);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void o0(androidx.activity.b bVar) {
        if (bVar.a() <= 0.0f) {
            return;
        }
        t5.i iVar = this.f10264n;
        SearchBar searchBar = this.f10266p;
        iVar.x(bVar, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.f10265o;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (bVar.a() * this.f10265o.getDuration()));
            return;
        }
        if (this.f10251a.isAdjustNothingSoftInputMode()) {
            this.f10251a.clearFocusAndHideKeyboard();
        }
        if (this.f10251a.isAnimatedNavigationIcon()) {
            AnimatorSet animatorSetA = A(false);
            this.f10265o = animatorSetA;
            animatorSetA.start();
            this.f10265o.pause();
        }
    }

    public void w() {
        this.f10264n.i(this.f10266p);
        AnimatorSet animatorSet = this.f10265o;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f10265o = null;
    }

    public void x() {
        this.f10264n.m(Y().getTotalDuration(), this.f10266p);
        if (this.f10265o != null) {
            B(false).start();
            this.f10265o.resume();
        }
        this.f10265o = null;
    }

    t5.i z() {
        return this.f10264n;
    }
}
