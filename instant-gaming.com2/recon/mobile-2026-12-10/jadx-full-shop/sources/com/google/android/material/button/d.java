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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f9406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f9407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w f9408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f9409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i.d f9410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f9417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f9418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f9419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f9420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f9421p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9425t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LayerDrawable f9427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9428w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9422q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f9423r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f9424s = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f9426u = true;

    d(MaterialButton materialButton, o oVar) {
        this.f9406a = materialButton;
        this.f9407b = oVar;
    }

    private void L(int i10, int i11) {
        int paddingStart = this.f9406a.getPaddingStart();
        int paddingTop = this.f9406a.getPaddingTop();
        int paddingEnd = this.f9406a.getPaddingEnd();
        int paddingBottom = this.f9406a.getPaddingBottom();
        int i12 = this.f9413h;
        int i13 = this.f9414i;
        this.f9414i = i11;
        this.f9413h = i10;
        if (!this.f9423r) {
            M();
        }
        this.f9406a.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    private void M() {
        this.f9406a.setInternalBackground(a());
        i iVarG = g();
        if (iVarG != null) {
            iVarG.j0(this.f9428w);
            iVarG.setState(this.f9406a.getDrawableState());
        }
    }

    private void N() {
        i iVarG = g();
        if (iVarG != null) {
            w wVar = this.f9408c;
            if (wVar != null) {
                iVarG.t0(wVar);
            } else {
                iVarG.setShapeAppearanceModel(this.f9407b);
            }
            l lVar = this.f9409d;
            if (lVar != null) {
                iVarG.i0(lVar);
            }
        }
        i iVarP = p();
        if (iVarP != null) {
            w wVar2 = this.f9408c;
            if (wVar2 != null) {
                iVarP.t0(wVar2);
            } else {
                iVarP.setShapeAppearanceModel(this.f9407b);
            }
            l lVar2 = this.f9409d;
            if (lVar2 != null) {
                iVarP.i0(lVar2);
            }
        }
        r rVarF = f();
        if (rVarF != null) {
            rVarF.setShapeAppearanceModel(this.f9407b);
            if (rVarF instanceof i) {
                i iVar = (i) rVarF;
                w wVar3 = this.f9408c;
                if (wVar3 != null) {
                    iVar.t0(wVar3);
                }
                l lVar3 = this.f9409d;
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
            iVarG.v0(this.f9416k, this.f9419n);
            if (iVarP != null) {
                iVarP.u0(this.f9416k, this.f9422q ? o5.a.d(this.f9406a, k5.c.f14391o) : 0);
            }
        }
    }

    private InsetDrawable P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f9411f, this.f9413h, this.f9412g, this.f9414i);
    }

    private Drawable a() {
        i iVar = new i(this.f9407b);
        w wVar = this.f9408c;
        if (wVar != null) {
            iVar.t0(wVar);
        }
        l lVar = this.f9409d;
        if (lVar != null) {
            iVar.i0(lVar);
        }
        i.d dVar = this.f9410e;
        if (dVar != null) {
            iVar.m0(dVar);
        }
        iVar.Y(this.f9406a.getContext());
        iVar.setTintList(this.f9418m);
        PorterDuff.Mode mode = this.f9417l;
        if (mode != null) {
            iVar.setTintMode(mode);
        }
        iVar.v0(this.f9416k, this.f9419n);
        i iVar2 = new i(this.f9407b);
        w wVar2 = this.f9408c;
        if (wVar2 != null) {
            iVar2.t0(wVar2);
        }
        l lVar2 = this.f9409d;
        if (lVar2 != null) {
            iVar2.i0(lVar2);
        }
        iVar2.setTint(0);
        iVar2.u0(this.f9416k, this.f9422q ? o5.a.d(this.f9406a, k5.c.f14391o) : 0);
        i iVar3 = new i(this.f9407b);
        this.f9421p = iVar3;
        w wVar3 = this.f9408c;
        if (wVar3 != null) {
            iVar3.t0(wVar3);
        }
        l lVar3 = this.f9409d;
        if (lVar3 != null) {
            ((i) this.f9421p).i0(lVar3);
        }
        this.f9421p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(v5.a.d(this.f9420o), P(new LayerDrawable(new Drawable[]{iVar2, iVar})), this.f9421p);
        this.f9427v = rippleDrawable;
        return rippleDrawable;
    }

    private i h(boolean z10) {
        LayerDrawable layerDrawable = this.f9427v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (i) ((LayerDrawable) ((InsetDrawable) this.f9427v.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    private i p() {
        return h(true);
    }

    public void A(int i10) {
        L(this.f9413h, i10);
    }

    public void B(int i10) {
        L(i10, this.f9414i);
    }

    void C(ColorStateList colorStateList) {
        if (this.f9420o != colorStateList) {
            this.f9420o = colorStateList;
            if (this.f9406a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f9406a.getBackground()).setColor(v5.a.d(colorStateList));
            }
        }
    }

    void D(o oVar) {
        this.f9407b = oVar;
        this.f9408c = null;
        N();
    }

    void E(boolean z10) {
        this.f9422q = z10;
        O();
    }

    void F(w wVar) {
        this.f9408c = wVar;
        N();
    }

    void G(ColorStateList colorStateList) {
        if (this.f9419n != colorStateList) {
            this.f9419n = colorStateList;
            O();
        }
    }

    void H(int i10) {
        if (this.f9416k != i10) {
            this.f9416k = i10;
            O();
        }
    }

    void I(ColorStateList colorStateList) {
        if (this.f9418m != colorStateList) {
            this.f9418m = colorStateList;
            if (g() != null) {
                g().setTintList(this.f9418m);
            }
        }
    }

    void J(PorterDuff.Mode mode) {
        if (this.f9417l != mode) {
            this.f9417l = mode;
            if (g() == null || this.f9417l == null) {
                return;
            }
            g().setTintMode(this.f9417l);
        }
    }

    void K(boolean z10) {
        this.f9426u = z10;
    }

    int b() {
        return this.f9415j;
    }

    l c() {
        return this.f9409d;
    }

    public int d() {
        return this.f9414i;
    }

    public int e() {
        return this.f9413h;
    }

    public r f() {
        LayerDrawable layerDrawable = this.f9427v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f9427v.getNumberOfLayers() > 2 ? (r) this.f9427v.getDrawable(2) : (r) this.f9427v.getDrawable(1);
    }

    i g() {
        return h(false);
    }

    ColorStateList i() {
        return this.f9420o;
    }

    o j() {
        return this.f9407b;
    }

    w k() {
        return this.f9408c;
    }

    ColorStateList l() {
        return this.f9419n;
    }

    int m() {
        return this.f9416k;
    }

    ColorStateList n() {
        return this.f9418m;
    }

    PorterDuff.Mode o() {
        return this.f9417l;
    }

    boolean q() {
        return this.f9423r;
    }

    boolean r() {
        return this.f9425t;
    }

    boolean s() {
        return this.f9426u;
    }

    void t(TypedArray typedArray) {
        this.f9411f = typedArray.getDimensionPixelOffset(m.A4, 0);
        this.f9412g = typedArray.getDimensionPixelOffset(m.B4, 0);
        this.f9413h = typedArray.getDimensionPixelOffset(m.C4, 0);
        this.f9414i = typedArray.getDimensionPixelOffset(m.D4, 0);
        int i10 = m.H4;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f9415j = dimensionPixelSize;
            D(this.f9407b.x(dimensionPixelSize));
            this.f9424s = true;
        }
        this.f9416k = typedArray.getDimensionPixelSize(m.T4, 0);
        this.f9417l = c0.o(typedArray.getInt(m.G4, -1), PorterDuff.Mode.SRC_IN);
        this.f9418m = u5.c.a(this.f9406a.getContext(), typedArray, m.F4);
        this.f9419n = u5.c.a(this.f9406a.getContext(), typedArray, m.S4);
        this.f9420o = u5.c.a(this.f9406a.getContext(), typedArray, m.Q4);
        this.f9425t = typedArray.getBoolean(m.E4, false);
        this.f9428w = typedArray.getDimensionPixelSize(m.I4, 0);
        this.f9426u = typedArray.getBoolean(m.U4, true);
        int paddingStart = this.f9406a.getPaddingStart();
        int paddingTop = this.f9406a.getPaddingTop();
        int paddingEnd = this.f9406a.getPaddingEnd();
        int paddingBottom = this.f9406a.getPaddingBottom();
        if (typedArray.hasValue(m.f14915y4)) {
            v();
        } else {
            M();
        }
        this.f9406a.setPaddingRelative(paddingStart + this.f9411f, paddingTop + this.f9413h, paddingEnd + this.f9412g, paddingBottom + this.f9414i);
    }

    void u(int i10) {
        if (g() != null) {
            g().setTint(i10);
        }
    }

    void v() {
        this.f9423r = true;
        this.f9406a.setSupportBackgroundTintList(this.f9418m);
        this.f9406a.setSupportBackgroundTintMode(this.f9417l);
    }

    void w(boolean z10) {
        this.f9425t = z10;
    }

    void x(int i10) {
        if (this.f9424s && this.f9415j == i10) {
            return;
        }
        this.f9415j = i10;
        this.f9424s = true;
        D(this.f9407b.x(i10));
    }

    void y(i.d dVar) {
        this.f9410e = dVar;
        i iVarG = g();
        if (iVarG != null) {
            iVarG.m0(dVar);
        }
    }

    void z(l lVar) {
        this.f9409d = lVar;
        if (this.f9408c != null) {
            N();
        }
    }
}
