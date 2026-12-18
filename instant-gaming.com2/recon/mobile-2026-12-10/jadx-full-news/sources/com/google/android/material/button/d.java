package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.internal.c0;
import f1.l;
import k5.m;
import x5.i;
import x5.o;
import x5.r;
import x5.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f9392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f9393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w f9394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f9395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i.d f9396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f9403l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f9404m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f9405n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f9406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f9407p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9411t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LayerDrawable f9413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9414w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9408q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9409r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9410s = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f9412u = true;

    d(MaterialButton materialButton, o oVar) {
        this.f9392a = materialButton;
        this.f9393b = oVar;
    }

    private void L(int i10, int i11) {
        int paddingStart = this.f9392a.getPaddingStart();
        int paddingTop = this.f9392a.getPaddingTop();
        int paddingEnd = this.f9392a.getPaddingEnd();
        int paddingBottom = this.f9392a.getPaddingBottom();
        int i12 = this.f9399h;
        int i13 = this.f9400i;
        this.f9400i = i11;
        this.f9399h = i10;
        if (!this.f9409r) {
            M();
        }
        this.f9392a.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    private void M() {
        this.f9392a.setInternalBackground(a());
        i iVarG = g();
        if (iVarG != null) {
            iVarG.j0(this.f9414w);
            iVarG.setState(this.f9392a.getDrawableState());
        }
    }

    private void N() {
        i iVarG = g();
        if (iVarG != null) {
            w wVar = this.f9394c;
            if (wVar != null) {
                iVarG.t0(wVar);
            } else {
                iVarG.setShapeAppearanceModel(this.f9393b);
            }
            l lVar = this.f9395d;
            if (lVar != null) {
                iVarG.i0(lVar);
            }
        }
        i iVarP = p();
        if (iVarP != null) {
            w wVar2 = this.f9394c;
            if (wVar2 != null) {
                iVarP.t0(wVar2);
            } else {
                iVarP.setShapeAppearanceModel(this.f9393b);
            }
            l lVar2 = this.f9395d;
            if (lVar2 != null) {
                iVarP.i0(lVar2);
            }
        }
        r rVarF = f();
        if (rVarF != null) {
            rVarF.setShapeAppearanceModel(this.f9393b);
            if (rVarF instanceof i) {
                i iVar = (i) rVarF;
                w wVar3 = this.f9394c;
                if (wVar3 != null) {
                    iVar.t0(wVar3);
                }
                l lVar3 = this.f9395d;
                if (lVar3 != null) {
                    iVar.i0(lVar3);
                }
            }
        }
    }

    private void O() {
        i iVarG = g();
        i iVarP = p();
        if (iVarG != null) {
            iVarG.v0(this.f9402k, this.f9405n);
            if (iVarP != null) {
                iVarP.u0(this.f9402k, this.f9408q ? o5.a.d(this.f9392a, k5.c.f14374o) : 0);
            }
        }
    }

    private InsetDrawable P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f9397f, this.f9399h, this.f9398g, this.f9400i);
    }

    private Drawable a() {
        i iVar = new i(this.f9393b);
        w wVar = this.f9394c;
        if (wVar != null) {
            iVar.t0(wVar);
        }
        l lVar = this.f9395d;
        if (lVar != null) {
            iVar.i0(lVar);
        }
        i.d dVar = this.f9396e;
        if (dVar != null) {
            iVar.m0(dVar);
        }
        iVar.Y(this.f9392a.getContext());
        iVar.setTintList(this.f9404m);
        PorterDuff.Mode mode = this.f9403l;
        if (mode != null) {
            iVar.setTintMode(mode);
        }
        iVar.v0(this.f9402k, this.f9405n);
        i iVar2 = new i(this.f9393b);
        w wVar2 = this.f9394c;
        if (wVar2 != null) {
            iVar2.t0(wVar2);
        }
        l lVar2 = this.f9395d;
        if (lVar2 != null) {
            iVar2.i0(lVar2);
        }
        iVar2.setTint(0);
        iVar2.u0(this.f9402k, this.f9408q ? o5.a.d(this.f9392a, k5.c.f14374o) : 0);
        i iVar3 = new i(this.f9393b);
        this.f9407p = iVar3;
        w wVar3 = this.f9394c;
        if (wVar3 != null) {
            iVar3.t0(wVar3);
        }
        l lVar3 = this.f9395d;
        if (lVar3 != null) {
            ((i) this.f9407p).i0(lVar3);
        }
        this.f9407p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(v5.a.d(this.f9406o), P(new LayerDrawable(new Drawable[]{iVar2, iVar})), this.f9407p);
        this.f9413v = rippleDrawable;
        return rippleDrawable;
    }

    private i h(boolean z10) {
        LayerDrawable layerDrawable = this.f9413v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (i) ((LayerDrawable) ((InsetDrawable) this.f9413v.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    private i p() {
        return h(true);
    }

    public void A(int i10) {
        L(this.f9399h, i10);
    }

    public void B(int i10) {
        L(i10, this.f9400i);
    }

    void C(ColorStateList colorStateList) {
        if (this.f9406o != colorStateList) {
            this.f9406o = colorStateList;
            if (this.f9392a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f9392a.getBackground()).setColor(v5.a.d(colorStateList));
            }
        }
    }

    void D(o oVar) {
        this.f9393b = oVar;
        this.f9394c = null;
        N();
    }

    void E(boolean z10) {
        this.f9408q = z10;
        O();
    }

    void F(w wVar) {
        this.f9394c = wVar;
        N();
    }

    void G(ColorStateList colorStateList) {
        if (this.f9405n != colorStateList) {
            this.f9405n = colorStateList;
            O();
        }
    }

    void H(int i10) {
        if (this.f9402k != i10) {
            this.f9402k = i10;
            O();
        }
    }

    void I(ColorStateList colorStateList) {
        if (this.f9404m != colorStateList) {
            this.f9404m = colorStateList;
            if (g() != null) {
                g().setTintList(this.f9404m);
            }
        }
    }

    void J(PorterDuff.Mode mode) {
        if (this.f9403l != mode) {
            this.f9403l = mode;
            if (g() == null || this.f9403l == null) {
                return;
            }
            g().setTintMode(this.f9403l);
        }
    }

    void K(boolean z10) {
        this.f9412u = z10;
    }

    int b() {
        return this.f9401j;
    }

    l c() {
        return this.f9395d;
    }

    public int d() {
        return this.f9400i;
    }

    public int e() {
        return this.f9399h;
    }

    public r f() {
        LayerDrawable layerDrawable = this.f9413v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f9413v.getNumberOfLayers() > 2 ? (r) this.f9413v.getDrawable(2) : (r) this.f9413v.getDrawable(1);
    }

    i g() {
        return h(false);
    }

    ColorStateList i() {
        return this.f9406o;
    }

    o j() {
        return this.f9393b;
    }

    w k() {
        return this.f9394c;
    }

    ColorStateList l() {
        return this.f9405n;
    }

    int m() {
        return this.f9402k;
    }

    ColorStateList n() {
        return this.f9404m;
    }

    PorterDuff.Mode o() {
        return this.f9403l;
    }

    boolean q() {
        return this.f9409r;
    }

    boolean r() {
        return this.f9411t;
    }

    boolean s() {
        return this.f9412u;
    }

    void t(TypedArray typedArray) {
        this.f9397f = typedArray.getDimensionPixelOffset(m.A4, 0);
        this.f9398g = typedArray.getDimensionPixelOffset(m.B4, 0);
        this.f9399h = typedArray.getDimensionPixelOffset(m.C4, 0);
        this.f9400i = typedArray.getDimensionPixelOffset(m.D4, 0);
        int i10 = m.H4;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f9401j = dimensionPixelSize;
            D(this.f9393b.x(dimensionPixelSize));
            this.f9410s = true;
        }
        this.f9402k = typedArray.getDimensionPixelSize(m.T4, 0);
        this.f9403l = c0.o(typedArray.getInt(m.G4, -1), PorterDuff.Mode.SRC_IN);
        this.f9404m = u5.c.a(this.f9392a.getContext(), typedArray, m.F4);
        this.f9405n = u5.c.a(this.f9392a.getContext(), typedArray, m.S4);
        this.f9406o = u5.c.a(this.f9392a.getContext(), typedArray, m.Q4);
        this.f9411t = typedArray.getBoolean(m.E4, false);
        this.f9414w = typedArray.getDimensionPixelSize(m.I4, 0);
        this.f9412u = typedArray.getBoolean(m.U4, true);
        int paddingStart = this.f9392a.getPaddingStart();
        int paddingTop = this.f9392a.getPaddingTop();
        int paddingEnd = this.f9392a.getPaddingEnd();
        int paddingBottom = this.f9392a.getPaddingBottom();
        if (typedArray.hasValue(m.f14898y4)) {
            v();
        } else {
            M();
        }
        this.f9392a.setPaddingRelative(paddingStart + this.f9397f, paddingTop + this.f9399h, paddingEnd + this.f9398g, paddingBottom + this.f9400i);
    }

    void u(int i10) {
        if (g() != null) {
            g().setTint(i10);
        }
    }

    void v() {
        this.f9409r = true;
        this.f9392a.setSupportBackgroundTintList(this.f9404m);
        this.f9392a.setSupportBackgroundTintMode(this.f9403l);
    }

    void w(boolean z10) {
        this.f9411t = z10;
    }

    void x(int i10) {
        if (this.f9410s && this.f9401j == i10) {
            return;
        }
        this.f9401j = i10;
        this.f9410s = true;
        D(this.f9393b.x(i10));
    }

    void y(i.d dVar) {
        this.f9396e = dVar;
        i iVarG = g();
        if (iVarG != null) {
            iVarG.m0(dVar);
        }
    }

    void z(l lVar) {
        this.f9395d = lVar;
        if (this.f9394c != null) {
            N();
        }
    }
}
