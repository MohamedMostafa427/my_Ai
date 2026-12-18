package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.google.firebase.perf.util.Constants;
import k5.g;
import k5.m;
import t.c;
import t.d;
import t5.k;
import x5.e;
import x5.f;
import x5.i;
import x5.n;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final double f9417y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Drawable f9418z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialCardView f9419a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f9421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f9422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f9427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f9428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f9429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f9430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o f9431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f9432n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f9433o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayerDrawable f9434p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i f9435q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9437s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ValueAnimator f9438t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimeInterpolator f9439u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f9440v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f9441w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f9420b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9436r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f9442x = 0.0f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends InsetDrawable {
        a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f9418z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f9419a = materialCardView;
        i iVar = new i(materialCardView.getContext(), attributeSet, i10, i11);
        this.f9421c = iVar;
        iVar.Y(materialCardView.getContext());
        iVar.r0(-12303292);
        o.b bVarW = iVar.M().w();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, d.f17369a, i10, c.f17368a);
        int i12 = d.f17373e;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            bVarW.o(typedArrayObtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.f9422d = new i();
        W(bVarW.m());
        this.f9439u = k.g(materialCardView.getContext(), k5.c.f14355e0, l5.a.f15474a);
        this.f9440v = k.f(materialCardView.getContext(), k5.c.Y, 300);
        this.f9441w = k.f(materialCardView.getContext(), k5.c.X, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f9419a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean E() {
        return (this.f9425g & 80) == 80;
    }

    private boolean F() {
        return (this.f9425g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.f9428j.setAlpha((int) (255.0f * fFloatValue));
        bVar.f9442x = fFloatValue;
    }

    private boolean a0() {
        return this.f9419a.getPreventCornerOverlap() && !g();
    }

    private boolean b0() {
        return this.f9419a.getPreventCornerOverlap() && g() && this.f9419a.getUseCompatPadding();
    }

    private float c() {
        return Math.max(Math.max(d(this.f9431m.q(), this.f9421c.R()), d(this.f9431m.s(), this.f9421c.S())), Math.max(d(this.f9431m.k(), this.f9421c.A()), d(this.f9431m.i(), this.f9421c.z())));
    }

    private boolean c0() {
        if (this.f9419a.isClickable()) {
            return true;
        }
        View view = this.f9419a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float d(e eVar, float f10) {
        if (eVar instanceof n) {
            return (float) ((1.0d - f9417y) * ((double) f10));
        }
        if (eVar instanceof f) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private float e() {
        return this.f9419a.getMaxCardElevation() + (b0() ? c() : 0.0f);
    }

    private float f() {
        return (this.f9419a.getMaxCardElevation() * 1.5f) + (b0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.f9421c.b0();
    }

    private void g0(Drawable drawable) {
        if (this.f9419a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f9419a.getForeground()).setDrawable(drawable);
        } else {
            this.f9419a.setForeground(B(drawable));
        }
    }

    private Drawable h() {
        this.f9435q = new i(this.f9431m);
        return new RippleDrawable(this.f9429k, null, this.f9435q);
    }

    private void i0() {
        Drawable drawable = this.f9433o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.f9429k);
        }
    }

    private Drawable r() {
        if (this.f9433o == null) {
            this.f9433o = h();
        }
        if (this.f9434p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f9433o, this.f9422d, this.f9428j});
            this.f9434p = layerDrawable;
            layerDrawable.setId(2, g.B);
        }
        return this.f9434p;
    }

    private float t() {
        if (this.f9419a.getPreventCornerOverlap() && this.f9419a.getUseCompatPadding()) {
            return (float) ((1.0d - f9417y) * ((double) this.f9419a.getCardViewRadius()));
        }
        return 0.0f;
    }

    Rect A() {
        return this.f9420b;
    }

    boolean C() {
        return this.f9436r;
    }

    boolean D() {
        return this.f9437s;
    }

    void G(TypedArray typedArray) {
        ColorStateList colorStateListA = u5.c.a(this.f9419a.getContext(), typedArray, m.L5);
        this.f9432n = colorStateListA;
        if (colorStateListA == null) {
            this.f9432n = ColorStateList.valueOf(-1);
        }
        this.f9426h = typedArray.getDimensionPixelSize(m.M5, 0);
        boolean z10 = typedArray.getBoolean(m.D5, false);
        this.f9437s = z10;
        this.f9419a.setLongClickable(z10);
        this.f9430l = u5.c.a(this.f9419a.getContext(), typedArray, m.J5);
        O(u5.c.e(this.f9419a.getContext(), typedArray, m.F5));
        R(typedArray.getDimensionPixelSize(m.I5, 0));
        Q(typedArray.getDimensionPixelSize(m.H5, 0));
        this.f9425g = typedArray.getInteger(m.G5, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END);
        ColorStateList colorStateListA2 = u5.c.a(this.f9419a.getContext(), typedArray, m.K5);
        this.f9429k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f9429k = ColorStateList.valueOf(o5.a.d(this.f9419a, j.a.f13837w));
        }
        K(u5.c.a(this.f9419a.getContext(), typedArray, m.E5));
        i0();
        f0();
        j0();
        this.f9419a.setBackgroundInternal(B(this.f9421c));
        Drawable drawableR = c0() ? r() : this.f9422d;
        this.f9427i = drawableR;
        this.f9419a.setForeground(B(drawableR));
    }

    void H(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f9434p != null) {
            if (this.f9419a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = F() ? ((i10 - this.f9423e) - this.f9424f) - iCeil2 : this.f9423e;
            int i15 = E() ? this.f9423e : ((i11 - this.f9423e) - this.f9424f) - iCeil;
            int i16 = F() ? this.f9423e : ((i10 - this.f9423e) - this.f9424f) - iCeil2;
            int i17 = E() ? ((i11 - this.f9423e) - this.f9424f) - iCeil : this.f9423e;
            if (this.f9419a.getLayoutDirection() == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f9434p.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    void I(boolean z10) {
        this.f9436r = z10;
    }

    void J(ColorStateList colorStateList) {
        this.f9421c.k0(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        i iVar = this.f9422d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        iVar.k0(colorStateList);
    }

    void L(boolean z10) {
        this.f9437s = z10;
    }

    public void M(boolean z10) {
        N(z10, false);
    }

    public void N(boolean z10, boolean z11) {
        Drawable drawable = this.f9428j;
        if (drawable != null) {
            if (z11) {
                b(z10);
            } else {
                drawable.setAlpha(z10 ? Constants.MAX_HOST_LENGTH : 0);
                this.f9442x = z10 ? 1.0f : 0.0f;
            }
        }
    }

    void O(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = h0.a.r(drawable).mutate();
            this.f9428j = drawableMutate;
            drawableMutate.setTintList(this.f9430l);
            M(this.f9419a.isChecked());
        } else {
            this.f9428j = f9418z;
        }
        LayerDrawable layerDrawable = this.f9434p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(g.B, this.f9428j);
        }
    }

    void P(int i10) {
        this.f9425g = i10;
        H(this.f9419a.getMeasuredWidth(), this.f9419a.getMeasuredHeight());
    }

    void Q(int i10) {
        this.f9423e = i10;
    }

    void R(int i10) {
        this.f9424f = i10;
    }

    void S(ColorStateList colorStateList) {
        this.f9430l = colorStateList;
        Drawable drawable = this.f9428j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void T(float f10) {
        W(this.f9431m.x(f10));
        this.f9427i.invalidateSelf();
        if (b0() || a0()) {
            e0();
        }
        if (b0()) {
            h0();
        }
    }

    void U(float f10) {
        this.f9421c.l0(f10);
        i iVar = this.f9422d;
        if (iVar != null) {
            iVar.l0(f10);
        }
        i iVar2 = this.f9435q;
        if (iVar2 != null) {
            iVar2.l0(f10);
        }
    }

    void V(ColorStateList colorStateList) {
        this.f9429k = colorStateList;
        i0();
    }

    void W(o oVar) {
        this.f9431m = oVar;
        this.f9421c.setShapeAppearanceModel(oVar);
        i iVar = this.f9421c;
        iVar.q0(!iVar.b0());
        i iVar2 = this.f9422d;
        if (iVar2 != null) {
            iVar2.setShapeAppearanceModel(oVar);
        }
        i iVar3 = this.f9435q;
        if (iVar3 != null) {
            iVar3.setShapeAppearanceModel(oVar);
        }
    }

    void X(ColorStateList colorStateList) {
        if (this.f9432n == colorStateList) {
            return;
        }
        this.f9432n = colorStateList;
        j0();
    }

    void Y(int i10) {
        if (i10 == this.f9426h) {
            return;
        }
        this.f9426h = i10;
        j0();
    }

    void Z(int i10, int i11, int i12, int i13) {
        this.f9420b.set(i10, i11, i12, i13);
        e0();
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f9442x : this.f9442x;
        ValueAnimator valueAnimator = this.f9438t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f9438t = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f9442x, f10);
        this.f9438t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(this.f9416a, valueAnimator2);
            }
        });
        this.f9438t.setInterpolator(this.f9439u);
        this.f9438t.setDuration((long) ((z10 ? this.f9440v : this.f9441w) * f11));
        this.f9438t.start();
    }

    void d0() {
        Drawable drawable = this.f9427i;
        Drawable drawableR = c0() ? r() : this.f9422d;
        this.f9427i = drawableR;
        if (drawable != drawableR) {
            g0(drawableR);
        }
    }

    void e0() {
        int iC = (int) (((a0() || b0()) ? c() : 0.0f) - t());
        MaterialCardView materialCardView = this.f9419a;
        Rect rect = this.f9420b;
        materialCardView.setAncestorContentPadding(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    void f0() {
        this.f9421c.j0(this.f9419a.getCardElevation());
    }

    void h0() {
        if (!C()) {
            this.f9419a.setBackgroundInternal(B(this.f9421c));
        }
        this.f9419a.setForeground(B(this.f9427i));
    }

    void i() {
        Drawable drawable = this.f9433o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f9433o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f9433o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    i j() {
        return this.f9421c;
    }

    void j0() {
        this.f9422d.v0(this.f9426h, this.f9432n);
    }

    ColorStateList k() {
        return this.f9421c.F();
    }

    ColorStateList l() {
        return this.f9422d.F();
    }

    Drawable m() {
        return this.f9428j;
    }

    int n() {
        return this.f9425g;
    }

    int o() {
        return this.f9423e;
    }

    int p() {
        return this.f9424f;
    }

    ColorStateList q() {
        return this.f9430l;
    }

    float s() {
        return this.f9421c.R();
    }

    float u() {
        return this.f9421c.G();
    }

    ColorStateList v() {
        return this.f9429k;
    }

    o w() {
        return this.f9431m;
    }

    int x() {
        ColorStateList colorStateList = this.f9432n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.f9432n;
    }

    int z() {
        return this.f9426h;
    }
}
