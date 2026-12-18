package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import l5.g;
import l5.h;
import t5.k;
import x5.i;
import x5.j;
import x5.o;
import x5.r;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class e {
    static final TimeInterpolator C = l5.a.f15476c;
    private static final int D = k5.c.T;
    private static final int E = k5.c.f14353d0;
    private static final int F = k5.c.U;
    private static final int G = k5.c.f14349b0;
    static final int[] H = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] I = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] J = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] K = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] L = {R.attr.state_enabled};
    static final int[] M = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o f9813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    i f9814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f9815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.material.floatingactionbutton.c f9816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f9817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f9818f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f9820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f9821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f9822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f9823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private StateListAnimator f9824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Animator f9825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private h f9826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h f9827o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9829q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f9831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f9832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList f9833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final FloatingActionButton f9834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final w5.b f9835w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f9819g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f9828p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9830r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f9836x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f9837y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f9838z = new RectF();
    private final Matrix A = new Matrix();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f9841c;

        a(boolean z10, f fVar) {
            this.f9840b = z10;
            this.f9841c = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9839a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f9830r = 0;
            e.this.f9825m = null;
            if (this.f9839a) {
                return;
            }
            FloatingActionButton floatingActionButton = e.this.f9834v;
            boolean z10 = this.f9840b;
            floatingActionButton.internalSetVisibility(z10 ? 8 : 4, z10);
            f fVar = this.f9841c;
            if (fVar != null) {
                fVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f9834v.internalSetVisibility(0, this.f9840b);
            e.this.f9830r = 1;
            e.this.f9825m = animator;
            this.f9839a = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f9844b;

        b(boolean z10, f fVar) {
            this.f9843a = z10;
            this.f9844b = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.f9830r = 0;
            e.this.f9825m = null;
            f fVar = this.f9844b;
            if (fVar != null) {
                fVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.f9834v.internalSetVisibility(0, this.f9843a);
            e.this.f9830r = 2;
            e.this.f9825m = animator;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            e.this.f9828p = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class d extends i {
        d(o oVar) {
            super(oVar);
        }

        @Override // x5.i, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface InterfaceC0128e {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface f {
        void a();

        void b();
    }

    e(FloatingActionButton floatingActionButton, w5.b bVar) {
        this.f9834v = floatingActionButton;
        this.f9835w = bVar;
    }

    public static /* synthetic */ void a(e eVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix, ValueAnimator valueAnimator) {
        eVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eVar.f9834v.setAlpha(l5.a.b(f10, f11, 0.0f, 0.2f, fFloatValue));
        eVar.f9834v.setScaleX(l5.a.a(f12, f13, fFloatValue));
        eVar.f9834v.setScaleY(l5.a.a(f14, f13, fFloatValue));
        eVar.f9828p = l5.a.a(f15, f16, fFloatValue);
        eVar.h(l5.a.a(f15, f16, fFloatValue), matrix);
        eVar.f9834v.setImageMatrix(matrix);
    }

    private boolean c0() {
        return this.f9834v.isLaidOut() && !this.f9834v.isInEditMode();
    }

    private void h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f9834v.getDrawable();
        if (drawable == null || this.f9829q == 0) {
            return;
        }
        RectF rectF = this.f9837y;
        RectF rectF2 = this.f9838z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f9829q;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f9829q;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    private AnimatorSet i(h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f9834v, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        hVar.h("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f9834v, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.h("scale").a(objectAnimatorOfFloat2);
        h0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f9834v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.h("scale").a(objectAnimatorOfFloat3);
        h0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f12, this.A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f9834v, new l5.f(), new c(), new Matrix(this.A));
        hVar.h("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        l5.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet k(final float f10, final float f11, final float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.f9834v.getAlpha();
        final float scaleX = this.f9834v.getScaleX();
        final float scaleY = this.f9834v.getScaleY();
        final float f13 = this.f9828p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(this.f9804a, alpha, f10, scaleX, f11, scaleY, f13, f12, matrix, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        l5.b.a(animatorSet, arrayList);
        animatorSet.setDuration(k.f(this.f9834v.getContext(), i10, this.f9834v.getContext().getResources().getInteger(k5.h.f14538b)));
        animatorSet.setInterpolator(k.g(this.f9834v.getContext(), i11, l5.a.f15475b));
        return animatorSet;
    }

    private StateListAnimator l(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(H, m(f10, f12));
        stateListAnimator.addState(I, m(f10, f11));
        stateListAnimator.addState(J, m(f10, f11));
        stateListAnimator.addState(K, m(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f9834v, "elevation", f10).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f9834v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(L, animatorSet);
        stateListAnimator.addState(M, m(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator m(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f9834v, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f9834v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        i iVarN = n();
        this.f9814b = iVarN;
        iVarN.setTintList(colorStateList);
        if (mode != null) {
            this.f9814b.setTintMode(mode);
        }
        this.f9814b.Y(this.f9834v.getContext());
        if (i10 > 0) {
            this.f9816d = j(i10, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) p0.g.g(this.f9816d), (Drawable) p0.g.g(this.f9814b)});
        } else {
            this.f9816d = null;
            layerDrawable = this.f9814b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(v5.a.d(colorStateList2), layerDrawable, null);
        this.f9815c = rippleDrawable;
        this.f9817e = rippleDrawable;
    }

    boolean B() {
        if (this.f9834v.getVisibility() == 0) {
            return this.f9830r == 1;
        }
        return this.f9830r != 2;
    }

    boolean C() {
        if (this.f9834v.getVisibility() != 0) {
            return this.f9830r == 2;
        }
        return this.f9830r != 1;
    }

    void D() {
        i iVar = this.f9814b;
        if (iVar != null) {
            j.f(this.f9834v, iVar);
        }
    }

    void E() {
        f0();
    }

    void F() {
        ViewTreeObserver viewTreeObserver = this.f9834v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void G(float f10, float f11, float f12) {
        if (this.f9834v.getStateListAnimator() == this.f9824l) {
            StateListAnimator stateListAnimatorL = l(f10, f11, f12);
            this.f9824l = stateListAnimatorL;
            this.f9834v.setStateListAnimator(stateListAnimatorL);
        }
        if (b0()) {
            f0();
        }
    }

    void H(Rect rect) {
        p0.g.h(this.f9817e, "Didn't initialize content background");
        if (!b0()) {
            this.f9835w.c(this.f9817e);
        } else {
            this.f9835w.c(new InsetDrawable(this.f9817e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void I() {
        ArrayList arrayList = this.f9833u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((InterfaceC0128e) obj).b();
            }
        }
    }

    void J() {
        ArrayList arrayList = this.f9833u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((InterfaceC0128e) obj).a();
            }
        }
    }

    public void K(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = this.f9832t;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    void L(Animator.AnimatorListener animatorListener) {
        ArrayList arrayList = this.f9831s;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(animatorListener);
    }

    void M(InterfaceC0128e interfaceC0128e) {
        ArrayList arrayList = this.f9833u;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC0128e);
    }

    void N(ColorStateList colorStateList) {
        i iVar = this.f9814b;
        if (iVar != null) {
            iVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f9816d;
        if (cVar != null) {
            cVar.c(colorStateList);
        }
    }

    void O(PorterDuff.Mode mode) {
        i iVar = this.f9814b;
        if (iVar != null) {
            iVar.setTintMode(mode);
        }
    }

    final void P(float f10) {
        if (this.f9820h != f10) {
            this.f9820h = f10;
            G(f10, this.f9821i, this.f9822j);
        }
    }

    void Q(boolean z10) {
        this.f9818f = z10;
    }

    final void R(h hVar) {
        this.f9827o = hVar;
    }

    final void S(float f10) {
        if (this.f9821i != f10) {
            this.f9821i = f10;
            G(this.f9820h, f10, this.f9822j);
        }
    }

    final void T(float f10) {
        this.f9828p = f10;
        Matrix matrix = this.A;
        h(f10, matrix);
        this.f9834v.setImageMatrix(matrix);
    }

    final void U(int i10) {
        if (this.f9829q != i10) {
            this.f9829q = i10;
            e0();
        }
    }

    void V(int i10) {
        this.f9823k = i10;
    }

    final void W(float f10) {
        if (this.f9822j != f10) {
            this.f9822j = f10;
            G(this.f9820h, this.f9821i, f10);
        }
    }

    void X(ColorStateList colorStateList) {
        Drawable drawable = this.f9815c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(v5.a.d(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(v5.a.d(colorStateList));
        }
    }

    void Y(boolean z10) {
        this.f9819g = z10;
        f0();
    }

    final void Z(o oVar) {
        this.f9813a = oVar;
        i iVar = this.f9814b;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(oVar);
        }
        Object obj = this.f9815c;
        if (obj instanceof r) {
            ((r) obj).setShapeAppearanceModel(oVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.f9816d;
        if (cVar != null) {
            cVar.f(oVar);
        }
    }

    final void a0(h hVar) {
        this.f9826n = hVar;
    }

    boolean b0() {
        return this.f9835w.b() || z();
    }

    void d0(f fVar, boolean z10) {
        e eVar;
        AnimatorSet animatorSetK;
        if (C()) {
            return;
        }
        Animator animator = this.f9825m;
        if (animator != null) {
            animator.cancel();
        }
        int i10 = 0;
        boolean z11 = this.f9826n == null;
        if (!c0()) {
            this.f9834v.internalSetVisibility(0, z10);
            this.f9834v.setAlpha(1.0f);
            this.f9834v.setScaleY(1.0f);
            this.f9834v.setScaleX(1.0f);
            T(1.0f);
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        if (this.f9834v.getVisibility() != 0) {
            this.f9834v.setAlpha(0.0f);
            this.f9834v.setScaleY(z11 ? 0.4f : 0.0f);
            this.f9834v.setScaleX(z11 ? 0.4f : 0.0f);
            T(z11 ? 0.4f : 0.0f);
        }
        h hVar = this.f9826n;
        if (hVar != null) {
            animatorSetK = i(hVar, 1.0f, 1.0f, 1.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(1.0f, 1.0f, 1.0f, D, E);
        }
        animatorSetK.addListener(new b(z10, fVar));
        ArrayList arrayList = eVar.f9831s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                animatorSetK.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetK.start();
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f9832t == null) {
            this.f9832t = new ArrayList();
        }
        this.f9832t.add(animatorListener);
    }

    final void e0() {
        T(this.f9828p);
    }

    void f(Animator.AnimatorListener animatorListener) {
        if (this.f9831s == null) {
            this.f9831s = new ArrayList();
        }
        this.f9831s.add(animatorListener);
    }

    final void f0() {
        Rect rect = this.f9836x;
        t(rect);
        H(rect);
        this.f9835w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void g(InterfaceC0128e interfaceC0128e) {
        if (this.f9833u == null) {
            this.f9833u = new ArrayList();
        }
        this.f9833u.add(interfaceC0128e);
    }

    void g0(float f10) {
        i iVar = this.f9814b;
        if (iVar != null) {
            iVar.j0(f10);
        }
    }

    com.google.android.material.floatingactionbutton.c j(int i10, ColorStateList colorStateList) {
        Context context = this.f9834v.getContext();
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c((o) p0.g.g(this.f9813a));
        cVar.e(d0.a.d(context, k5.d.f14402e), d0.a.d(context, k5.d.f14401d), d0.a.d(context, k5.d.f14399b), d0.a.d(context, k5.d.f14400c));
        cVar.d(i10);
        cVar.c(colorStateList);
        return cVar;
    }

    i n() {
        return new d((o) p0.g.g(this.f9813a));
    }

    final Drawable o() {
        return this.f9817e;
    }

    float p() {
        return this.f9834v.getElevation();
    }

    boolean q() {
        return this.f9818f;
    }

    final h r() {
        return this.f9827o;
    }

    float s() {
        return this.f9821i;
    }

    void t(Rect rect) {
        if (this.f9835w.b()) {
            int iX = x();
            float fP = this.f9819g ? p() + this.f9822j : 0.0f;
            int iMax = Math.max(iX, (int) Math.ceil(fP));
            int iMax2 = Math.max(iX, (int) Math.ceil(fP * 1.5f));
            rect.set(iMax, iMax2, iMax, iMax2);
            return;
        }
        if (!z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f9823k - this.f9834v.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    float u() {
        return this.f9822j;
    }

    final o v() {
        return this.f9813a;
    }

    final h w() {
        return this.f9826n;
    }

    int x() {
        if (this.f9818f) {
            return Math.max((this.f9823k - this.f9834v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    void y(f fVar, boolean z10) {
        e eVar;
        AnimatorSet animatorSetK;
        if (B()) {
            return;
        }
        Animator animator = this.f9825m;
        if (animator != null) {
            animator.cancel();
        }
        if (!c0()) {
            this.f9834v.internalSetVisibility(z10 ? 8 : 4, z10);
            if (fVar != null) {
                fVar.b();
                return;
            }
            return;
        }
        h hVar = this.f9827o;
        if (hVar != null) {
            animatorSetK = i(hVar, 0.0f, 0.0f, 0.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(0.0f, 0.4f, 0.4f, F, G);
        }
        animatorSetK.addListener(new a(z10, fVar));
        ArrayList arrayList = eVar.f9832t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                animatorSetK.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetK.start();
    }

    final boolean z() {
        return this.f9818f && this.f9834v.getSizeDimension() < this.f9823k;
    }

    private void h0(ObjectAnimator objectAnimator) {
    }
}
