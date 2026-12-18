package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.z;
import java.util.List;
import q0.h0;
import q0.x1;
import q0.y0;
import r0.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f10396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f10398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f10399g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f10400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final SnackbarBaseLayout f10401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.material.snackbar.a f10402j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10403k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10404l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10408p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10409q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10410r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10411s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10412t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f10413u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f10414v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Behavior f10415w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AccessibilityManager f10416x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final TimeInterpolator f10392z = l5.a.f15491b;
    private static final TimeInterpolator A = l5.a.f15490a;
    private static final TimeInterpolator B = l5.a.f15493d;
    private static final int[] D = {k5.c.f14394p0};
    private static final String E = BaseTransientBottomBar.class.getSimpleName();
    static final Handler C = new Handler(Looper.getMainLooper(), new h());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10405m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f10406n = new i();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.google.android.material.snackbar.c.b f10417y = new l();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final r f10418p = new r(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void Q(BaseTransientBottomBar baseTransientBottomBar) {
            this.f10418p.c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f10418p.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f10418p.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class SnackbarBaseLayout extends FrameLayout {
        private static final View.OnTouchListener consumeAllTouchListener = new a();
        private final float actionTextColorAlpha;
        private boolean addingToTargetParent;
        private int animationMode;
        private final float backgroundOverlayColorAlpha;
        private ColorStateList backgroundTint;
        private PorterDuff.Mode backgroundTintMode;
        private BaseTransientBottomBar baseTransientBottomBar;
        private final int maxInlineActionWidth;
        private final int maxWidth;
        private Rect originalMargins;
        x5.o shapeAppearanceModel;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        private Drawable createThemedBackground() {
            int iK = o5.a.k(this, k5.c.f14391o, k5.c.f14385l, getBackgroundOverlayColorAlpha());
            x5.o oVar = this.shapeAppearanceModel;
            Drawable drawableV = oVar != null ? BaseTransientBottomBar.v(iK, oVar) : BaseTransientBottomBar.u(iK, getResources());
            if (this.backgroundTint == null) {
                return h0.a.r(drawableV);
            }
            Drawable drawableR = h0.a.r(drawableV);
            drawableR.setTintList(this.backgroundTint);
            return drawableR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
            this.baseTransientBottomBar = baseTransientBottomBar;
        }

        private void updateOriginalMargins(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.originalMargins = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        void addToTargetParent(ViewGroup viewGroup) {
            this.addingToTargetParent = true;
            viewGroup.addView(this);
            this.addingToTargetParent = false;
        }

        float getActionTextColorAlpha() {
            return this.actionTextColorAlpha;
        }

        int getAnimationMode() {
            return this.animationMode;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.backgroundOverlayColorAlpha;
        }

        int getMaxInlineActionWidth() {
            return this.maxInlineActionWidth;
        }

        int getMaxWidth() {
            return this.maxWidth;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.baseTransientBottomBar;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.L();
            }
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.baseTransientBottomBar;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.M();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar baseTransientBottomBar = this.baseTransientBottomBar;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.N();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.maxWidth > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.maxWidth;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.animationMode = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.backgroundTint != null) {
                drawable = h0.a.r(drawable.mutate());
                drawable.setTintList(this.backgroundTint);
                drawable.setTintMode(this.backgroundTintMode);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.backgroundTint = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = h0.a.r(getBackground().mutate());
                drawableR.setTintList(colorStateList);
                drawableR.setTintMode(this.backgroundTintMode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.backgroundTintMode = mode;
            if (getBackground() != null) {
                Drawable drawableR = h0.a.r(getBackground().mutate());
                drawableR.setTintMode(mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.addingToTargetParent || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            updateOriginalMargins((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar baseTransientBottomBar = this.baseTransientBottomBar;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.c0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : consumeAllTouchListener);
            super.setOnClickListener(onClickListener);
        }

        protected SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(z5.a.d(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, k5.m.Ea);
            int i10 = k5.m.La;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, 0));
            }
            this.animationMode = typedArrayObtainStyledAttributes.getInt(k5.m.Ha, 0);
            if (typedArrayObtainStyledAttributes.hasValue(k5.m.Na) || typedArrayObtainStyledAttributes.hasValue(k5.m.Oa)) {
                this.shapeAppearanceModel = x5.o.e(context2, attributeSet, 0, 0).m();
            }
            this.backgroundOverlayColorAlpha = typedArrayObtainStyledAttributes.getFloat(k5.m.Ia, 1.0f);
            setBackgroundTintList(u5.c.a(context2, typedArrayObtainStyledAttributes, k5.m.Ja));
            setBackgroundTintMode(c0.o(typedArrayObtainStyledAttributes.getInt(k5.m.Ka, -1), PorterDuff.Mode.SRC_IN));
            this.actionTextColorAlpha = typedArrayObtainStyledAttributes.getFloat(k5.m.Ga, 1.0f);
            this.maxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(k5.m.Fa, -1);
            this.maxInlineActionWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(k5.m.Ma, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(consumeAllTouchListener);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(createThemedBackground());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10419a;

        a(int i10) {
            this.f10419a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.O(this.f10419a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f10401i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f10401i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f10401i.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.P();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f10402j.animateContentIn(BaseTransientBottomBar.this.f10395c - BaseTransientBottomBar.this.f10393a, BaseTransientBottomBar.this.f10393a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f10401i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10425a;

        f(int i10) {
            this.f10425a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.O(this.f10425a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f10402j.animateContentOut(0, BaseTransientBottomBar.this.f10394b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f10401i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h implements Handler.Callback {
        h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).W();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).I(message.arg1);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f10401i == null || baseTransientBottomBar.f10400h == null) {
                return;
            }
            int iHeight = (d0.a(BaseTransientBottomBar.this.f10400h).height() - BaseTransientBottomBar.this.G()) + ((int) BaseTransientBottomBar.this.f10401i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f10411s) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f10412t = baseTransientBottomBar2.f10411s;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f10401i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                String unused = BaseTransientBottomBar.E;
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f10412t = baseTransientBottomBar3.f10411s;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f10411s - iHeight;
            BaseTransientBottomBar.this.f10401i.requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class j implements h0 {
        j() {
        }

        @Override // q0.h0
        public x1 a(View view, x1 x1Var) {
            BaseTransientBottomBar.this.f10407o = x1Var.i();
            BaseTransientBottomBar.this.f10408p = x1Var.j();
            BaseTransientBottomBar.this.f10409q = x1Var.k();
            BaseTransientBottomBar.this.c0();
            return x1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class k extends q0.a {
        k() {
        }

        @Override // q0.a
        public void g(View view, s sVar) {
            super.g(view, sVar);
            sVar.a(1048576);
            sVar.n0(true);
        }

        @Override // q0.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.j(view, i10, bundle);
            }
            BaseTransientBottomBar.this.w();
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class l implements com.google.android.material.snackbar.c.b {
        l() {
        }

        @Override // com.google.android.material.snackbar.c.b
        public void a(int i10) {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.c.b
        public void b() {
            Handler handler = BaseTransientBottomBar.C;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.O(3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class n implements SwipeDismissBehavior.c {
        n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.x(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void b(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.c.c().k(BaseTransientBottomBar.this.f10417y);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.c.c().j(BaseTransientBottomBar.this.f10417y);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f10401i;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f10401i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f10401i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.Y();
            } else {
                BaseTransientBottomBar.this.a0();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.P();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class q {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.material.snackbar.c.b f10436a;

        public r(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.M(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.N(0);
        }

        public boolean a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.c.c().j(this.f10436a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.c.c().k(this.f10436a);
            }
        }

        public void c(BaseTransientBottomBar baseTransientBottomBar) {
            this.f10436a = baseTransientBottomBar.f10417y;
        }
    }

    protected BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f10399g = viewGroup;
        this.f10402j = aVar;
        this.f10400h = context;
        z.a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(D(), viewGroup, false);
        this.f10401i = snackbarBaseLayout;
        snackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.updateActionTextColorAlphaIfNeeded(snackbarBaseLayout.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
        }
        snackbarBaseLayout.addView(view);
        snackbarBaseLayout.setAccessibilityLiveRegion(1);
        snackbarBaseLayout.setImportantForAccessibility(1);
        snackbarBaseLayout.setFitsSystemWindows(true);
        y0.u0(snackbarBaseLayout, new j());
        y0.j0(snackbarBaseLayout, new k());
        this.f10416x = (AccessibilityManager) context.getSystemService("accessibility");
        int i10 = k5.c.T;
        this.f10395c = t5.k.f(context, i10, 250);
        this.f10393a = t5.k.f(context, i10, 150);
        this.f10394b = t5.k.f(context, k5.c.U, 75);
        int i11 = k5.c.f14370d0;
        this.f10396d = t5.k.g(context, i11, A);
        this.f10398f = t5.k.g(context, i11, B);
        this.f10397e = t5.k.g(context, i11, f10392z);
    }

    private ValueAnimator C(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10398f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    private int E() {
        int height = this.f10401i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f10401i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G() {
        int[] iArr = new int[2];
        this.f10401i.getLocationInWindow(iArr);
        return iArr[1] + this.f10401i.getHeight();
    }

    private boolean K() {
        ViewGroup.LayoutParams layoutParams = this.f10401i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams).f() instanceof SwipeDismissBehavior);
    }

    private void Q() {
        this.f10410r = t();
        c0();
    }

    private void S(CoordinatorLayout.f fVar) {
        SwipeDismissBehavior swipeDismissBehaviorB = this.f10415w;
        if (swipeDismissBehaviorB == null) {
            swipeDismissBehaviorB = B();
        }
        if (swipeDismissBehaviorB instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorB).Q(this);
        }
        swipeDismissBehaviorB.L(new n());
        fVar.o(swipeDismissBehaviorB);
        if (z() == null) {
            fVar.f2684g = 80;
        }
    }

    private boolean U() {
        return this.f10411s > 0 && !this.f10404l && K();
    }

    private void X() {
        if (T()) {
            r();
            return;
        }
        if (this.f10401i.getParent() != null) {
            this.f10401i.setVisibility(0);
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        ValueAnimator valueAnimatorY = y(0.0f, 1.0f);
        ValueAnimator valueAnimatorC = C(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorY, valueAnimatorC);
        animatorSet.setDuration(this.f10393a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void Z(int i10) {
        ValueAnimator valueAnimatorY = y(1.0f, 0.0f);
        valueAnimatorY.setDuration(this.f10394b);
        valueAnimatorY.addListener(new a(i10));
        valueAnimatorY.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        int iE = E();
        this.f10401i.setTranslationY(iE);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iE, 0);
        valueAnimator.setInterpolator(this.f10397e);
        valueAnimator.setDuration(this.f10395c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e());
        valueAnimator.start();
    }

    private void b0(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, E());
        valueAnimator.setInterpolator(this.f10397e);
        valueAnimator.setDuration(this.f10395c);
        valueAnimator.addListener(new f(i10));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        ViewGroup.LayoutParams layoutParams = this.f10401i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f10401i.originalMargins == null || this.f10401i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.f10401i.originalMargins.bottom + (z() != null ? this.f10410r : this.f10407o);
        int i11 = this.f10401i.originalMargins.left + this.f10408p;
        int i12 = this.f10401i.originalMargins.right + this.f10409q;
        int i13 = this.f10401i.originalMargins.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.f10401i.requestLayout();
        }
        if ((z10 || this.f10412t != this.f10411s) && Build.VERSION.SDK_INT >= 29 && U()) {
            this.f10401i.removeCallbacks(this.f10406n);
            this.f10401i.post(this.f10406n);
        }
    }

    private void s(int i10) {
        if (this.f10401i.getAnimationMode() == 1) {
            Z(i10);
        } else {
            b0(i10);
        }
    }

    private int t() {
        if (z() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        z().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.f10399g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f10399g.getHeight()) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable u(int i10, Resources resources) {
        float dimension = resources.getDimension(k5.e.f14438c1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x5.i v(int i10, x5.o oVar) {
        x5.i iVar = new x5.i(oVar);
        iVar.k0(ColorStateList.valueOf(i10));
        return iVar;
    }

    private ValueAnimator y(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10396d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    public int A() {
        return this.f10403k;
    }

    protected SwipeDismissBehavior B() {
        return new Behavior();
    }

    protected int D() {
        return H() ? k5.i.C : k5.i.f14558b;
    }

    public View F() {
        return this.f10401i;
    }

    protected boolean H() {
        TypedArray typedArrayObtainStyledAttributes = this.f10400h.obtainStyledAttributes(D);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    final void I(int i10) {
        if (T() && this.f10401i.getVisibility() == 0) {
            s(i10);
        } else {
            O(i10);
        }
    }

    public boolean J() {
        return com.google.android.material.snackbar.c.c().e(this.f10417y);
    }

    void L() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f10401i.getRootWindowInsets()) == null) {
            return;
        }
        this.f10411s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        c0();
    }

    void M() {
        if (J()) {
            C.post(new m());
        }
    }

    void N() {
        if (this.f10413u) {
            X();
            this.f10413u = false;
        }
    }

    void O(int i10) {
        int size;
        com.google.android.material.snackbar.c.c().h(this.f10417y);
        List list = this.f10414v;
        if (list != null && (size = list.size() - 1) >= 0) {
            android.support.v4.media.a.a(this.f10414v.get(size));
            throw null;
        }
        ViewParent parent = this.f10401i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f10401i);
        }
    }

    void P() {
        int size;
        com.google.android.material.snackbar.c.c().i(this.f10417y);
        List list = this.f10414v;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        android.support.v4.media.a.a(this.f10414v.get(size));
        throw null;
    }

    public BaseTransientBottomBar R(int i10) {
        this.f10403k = i10;
        return this;
    }

    boolean T() {
        AccessibilityManager accessibilityManager = this.f10416x;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public void V() {
        com.google.android.material.snackbar.c.c().m(A(), this.f10417y);
    }

    final void W() {
        if (this.f10401i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f10401i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                S((CoordinatorLayout.f) layoutParams);
            }
            this.f10401i.addToTargetParent(this.f10399g);
            Q();
            this.f10401i.setVisibility(4);
        }
        if (this.f10401i.isLaidOut()) {
            X();
        } else {
            this.f10413u = true;
        }
    }

    void r() {
        this.f10401i.post(new o());
    }

    public void w() {
        x(3);
    }

    protected void x(int i10) {
        com.google.android.material.snackbar.c.c().b(this.f10417y, i10);
    }

    public View z() {
        return null;
    }
}
