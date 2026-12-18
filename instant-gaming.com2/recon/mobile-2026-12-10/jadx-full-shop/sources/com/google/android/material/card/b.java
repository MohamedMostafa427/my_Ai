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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final double f9431y = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Drawable f9432z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialCardView f9433a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f9435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f9436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f9441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f9442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f9443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f9444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o f9445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f9446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f9447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayerDrawable f9448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i f9449q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ValueAnimator f9452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TimeInterpolator f9453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f9454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f9455w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f9434b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9450r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f9456x = 0.0f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        f9432z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f9433a = materialCardView;
        i iVar = new i(materialCardView.getContext(), attributeSet, i10, i11);
        this.f9435c = iVar;
        iVar.Y(materialCardView.getContext());
        iVar.r0(-12303292);
        o.b bVarW = iVar.M().w();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, d.f17384a, i10, c.f17383a);
        int i12 = d.f17388e;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            bVarW.o(typedArrayObtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.f9436d = new i();
        W(bVarW.m());
        this.f9453u = k.g(materialCardView.getContext(), k5.c.f14372e0, l5.a.f15490a);
        this.f9454v = k.f(materialCardView.getContext(), k5.c.Y, 300);
        this.f9455w = k.f(materialCardView.getContext(), k5.c.X, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f9433a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean E() {
        return (this.f9439g & 80) == 80;
    }

    private boolean F() {
        return (this.f9439g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.f9442j.setAlpha((int) (255.0f * fFloatValue));
        bVar.f9456x = fFloatValue;
    }

    private boolean a0() {
        return this.f9433a.getPreventCornerOverlap() && !g();
    }

    private boolean b0() {
        return this.f9433a.getPreventCornerOverlap() && g() && this.f9433a.getUseCompatPadding();
    }

    private float c() {
        return Math.max(Math.max(d(this.f9445m.q(), this.f9435c.R()), d(this.f9445m.s(), this.f9435c.S())), Math.max(d(this.f9445m.k(), this.f9435c.A()), d(this.f9445m.i(), this.f9435c.z())));
    }

    private boolean c0() {
        if (this.f9433a.isClickable()) {
            return true;
        }
        View view = this.f9433a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    private float d(e eVar, float f10) {
        if (eVar instanceof n) {
            return (float) ((1.0d - f9431y) * ((double) f10));
        }
        if (eVar instanceof f) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private float e() {
        return this.f9433a.getMaxCardElevation() + (b0() ? c() : 0.0f);
    }

    private float f() {
        return (this.f9433a.getMaxCardElevation() * 1.5f) + (b0() ? c() : 0.0f);
    }

    private boolean g() {
        return this.f9435c.b0();
    }

    private void g0(Drawable drawable) {
        if (this.f9433a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f9433a.getForeground()).setDrawable(drawable);
        } else {
            this.f9433a.setForeground(B(drawable));
        }
    }

    private Drawable h() {
        this.f9449q = new i(this.f9445m);
        return new RippleDrawable(this.f9443k, null, this.f9449q);
    }

    private void i0() {
        Drawable drawable = this.f9447o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.f9443k);
        }
    }

    private Drawable r() {
        if (this.f9447o == null) {
            this.f9447o = h();
        }
        if (this.f9448p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f9447o, this.f9436d, this.f9442j});
            this.f9448p = layerDrawable;
            layerDrawable.setId(2, g.B);
        }
        return this.f9448p;
    }

    private float t() {
        if (this.f9433a.getPreventCornerOverlap() && this.f9433a.getUseCompatPadding()) {
            return (float) ((1.0d - f9431y) * ((double) this.f9433a.getCardViewRadius()));
        }
        return 0.0f;
    }

    Rect A() {
        return this.f9434b;
    }

    boolean C() {
        return this.f9450r;
    }

    boolean D() {
        return this.f9451s;
    }

    void G(TypedArray typedArray) {
        ColorStateList colorStateListA = u5.c.a(this.f9433a.getContext(), typedArray, m.L5);
        this.f9446n = colorStateListA;
        if (colorStateListA == null) {
            this.f9446n = ColorStateList.valueOf(-1);
        }
        this.f9440h = typedArray.getDimensionPixelSize(m.M5, 0);
        boolean z10 = typedArray.getBoolean(m.D5, false);
        this.f9451s = z10;
        this.f9433a.setLongClickable(z10);
        this.f9444l = u5.c.a(this.f9433a.getContext(), typedArray, m.J5);
        O(u5.c.e(this.f9433a.getContext(), typedArray, m.F5));
        R(typedArray.getDimensionPixelSize(m.I5, 0));
        Q(typedArray.getDimensionPixelSize(m.H5, 0));
        this.f9439g = typedArray.getInteger(m.G5, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END);
        ColorStateList colorStateListA2 = u5.c.a(this.f9433a.getContext(), typedArray, m.K5);
        this.f9443k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f9443k = ColorStateList.valueOf(o5.a.d(this.f9433a, j.a.f13854w));
        }
        K(u5.c.a(this.f9433a.getContext(), typedArray, m.E5));
        i0();
        f0();
        j0();
        this.f9433a.setBackgroundInternal(B(this.f9435c));
        Drawable drawableR = c0() ? r() : this.f9436d;
        this.f9441i = drawableR;
        this.f9433a.setForeground(B(drawableR));
    }

    void H(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f9448p != null) {
            if (this.f9433a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = F() ? ((i10 - this.f9437e) - this.f9438f) - iCeil2 : this.f9437e;
            int i15 = E() ? this.f9437e : ((i11 - this.f9437e) - this.f9438f) - iCeil;
            int i16 = F() ? this.f9437e : ((i10 - this.f9437e) - this.f9438f) - iCeil2;
            int i17 = E() ? ((i11 - this.f9437e) - this.f9438f) - iCeil : this.f9437e;
            if (this.f9433a.getLayoutDirection() == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f9448p.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    void I(boolean z10) {
        this.f9450r = z10;
    }

    void J(ColorStateList colorStateList) {
        this.f9435c.k0(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        i iVar = this.f9436d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        iVar.k0(colorStateList);
    }

    void L(boolean z10) {
        this.f9451s = z10;
    }

    public void M(boolean z10) {
        N(z10, false);
    }

    public void N(boolean z10, boolean z11) {
        Drawable drawable = this.f9442j;
        if (drawable != null) {
            if (z11) {
                b(z10);
            } else {
                drawable.setAlpha(z10 ? Constants.MAX_HOST_LENGTH : 0);
                this.f9456x = z10 ? 1.0f : 0.0f;
            }
        }
    }

    void O(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = h0.a.r(drawable).mutate();
            this.f9442j = drawableMutate;
            drawableMutate.setTintList(this.f9444l);
            M(this.f9433a.isChecked());
        } else {
            this.f9442j = f9432z;
        }
        LayerDrawable layerDrawable = this.f9448p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(g.B, this.f9442j);
        }
    }

    void P(int i10) {
        this.f9439g = i10;
        H(this.f9433a.getMeasuredWidth(), this.f9433a.getMeasuredHeight());
    }

    void Q(int i10) {
        this.f9437e = i10;
    }

    void R(int i10) {
        this.f9438f = i10;
    }

    void S(ColorStateList colorStateList) {
        this.f9444l = colorStateList;
        Drawable drawable = this.f9442j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void T(float f10) {
        W(this.f9445m.x(f10));
        this.f9441i.invalidateSelf();
        if (b0() || a0()) {
            e0();
        }
        if (b0()) {
            h0();
        }
    }

    void U(float f10) {
        this.f9435c.l0(f10);
        i iVar = this.f9436d;
        if (iVar != null) {
            iVar.l0(f10);
        }
        i iVar2 = this.f9449q;
        if (iVar2 != null) {
            iVar2.l0(f10);
        }
    }

    void V(ColorStateList colorStateList) {
        this.f9443k = colorStateList;
        i0();
    }

    void W(o oVar) {
        this.f9445m = oVar;
        this.f9435c.setShapeAppearanceModel(oVar);
        i iVar = this.f9435c;
        iVar.q0(!iVar.b0());
        i iVar2 = this.f9436d;
        if (iVar2 != null) {
            iVar2.setShapeAppearanceModel(oVar);
        }
        i iVar3 = this.f9449q;
        if (iVar3 != null) {
            iVar3.setShapeAppearanceModel(oVar);
        }
    }

    void X(ColorStateList colorStateList) {
        if (this.f9446n == colorStateList) {
            return;
        }
        this.f9446n = colorStateList;
        j0();
    }

    void Y(int i10) {
        if (i10 == this.f9440h) {
            return;
        }
        this.f9440h = i10;
        j0();
    }

    void Z(int i10, int i11, int i12, int i13) {
        this.f9434b.set(i10, i11, i12, i13);
        e0();
    }

    public void b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f9456x : this.f9456x;
        ValueAnimator valueAnimator = this.f9452t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f9452t = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f9456x, f10);
        this.f9452t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(this.f9430a, valueAnimator2);
            }
        });
        this.f9452t.setInterpolator(this.f9453u);
        this.f9452t.setDuration((long) ((z10 ? this.f9454v : this.f9455w) * f11));
        this.f9452t.start();
    }

    void d0() {
        Drawable drawable = this.f9441i;
        Drawable drawableR = c0() ? r() : this.f9436d;
        this.f9441i = drawableR;
        if (drawable != drawableR) {
            g0(drawableR);
        }
    }

    void e0() {
        int iC = (int) (((a0() || b0()) ? c() : 0.0f) - t());
        MaterialCardView materialCardView = this.f9433a;
        Rect rect = this.f9434b;
        materialCardView.setAncestorContentPadding(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    void f0() {
        this.f9435c.j0(this.f9433a.getCardElevation());
    }

    void h0() {
        if (!C()) {
            this.f9433a.setBackgroundInternal(B(this.f9435c));
        }
        this.f9433a.setForeground(B(this.f9441i));
    }

    void i() {
        Drawable drawable = this.f9447o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f9447o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f9447o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    i j() {
        return this.f9435c;
    }

    void j0() {
        this.f9436d.v0(this.f9440h, this.f9446n);
    }

    ColorStateList k() {
        return this.f9435c.F();
    }

    ColorStateList l() {
        return this.f9436d.F();
    }

    Drawable m() {
        return this.f9442j;
    }

    int n() {
        return this.f9439g;
    }

    int o() {
        return this.f9437e;
    }

    int p() {
        return this.f9438f;
    }

    ColorStateList q() {
        return this.f9444l;
    }

    float s() {
        return this.f9435c.R();
    }

    float u() {
        return this.f9435c.G();
    }

    ColorStateList v() {
        return this.f9443k;
    }

    o w() {
        return this.f9445m;
    }

    int x() {
        ColorStateList colorStateList = this.f9446n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.f9446n;
    }

    int z() {
        return this.f9440h;
    }
}
