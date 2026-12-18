package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import k5.c;
import k5.k;
import k5.l;
import u5.d;
import x5.i;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements w.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f9231r = l.B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f9232s = c.f14365b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f9233a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f9234c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f9235e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f9236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BadgeState f9237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f9238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f9239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f9241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f9242n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f9243o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WeakReference f9244p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WeakReference f9245q;

    private a(Context context, int i10, int i11, int i12, BadgeState.State state) {
        this.f9233a = new WeakReference(context);
        z.c(context);
        this.f9236h = new Rect();
        w wVar = new w(this);
        this.f9235e = wVar;
        wVar.g().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i10, i11, i12, state);
        this.f9237i = badgeState;
        this.f9234c = new i(o.b(context, B() ? badgeState.m() : badgeState.i(), B() ? badgeState.l() : badgeState.h()).m());
        N();
    }

    private int A() {
        int iC = this.f9237i.C();
        if (B()) {
            iC = this.f9237i.B();
            Context context = (Context) this.f9233a.get();
            if (context != null) {
                iC = l5.a.c(iC, iC - this.f9237i.t(), l5.a.b(0.0f, 1.0f, 0.3f, 1.0f, u5.c.f(context) - 1.0f));
            }
        }
        if (this.f9237i.f9207k == 0) {
            iC -= Math.round(this.f9243o);
        }
        return iC + this.f9237i.c();
    }

    private boolean B() {
        return D() || C();
    }

    private void E() {
        this.f9235e.g().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void F() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f9237i.e());
        if (this.f9234c.F() != colorStateListValueOf) {
            this.f9234c.k0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void G() {
        this.f9235e.l(true);
        I();
        R();
        invalidateSelf();
    }

    private void H() {
        WeakReference weakReference = this.f9244p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f9244p.get();
        WeakReference weakReference2 = this.f9245q;
        Q(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
    }

    private void I() {
        Context context = (Context) this.f9233a.get();
        if (context == null) {
            return;
        }
        this.f9234c.setShapeAppearanceModel(o.b(context, B() ? this.f9237i.m() : this.f9237i.i(), B() ? this.f9237i.l() : this.f9237i.h()).m());
        invalidateSelf();
    }

    private void J() {
        d dVar;
        Context context = (Context) this.f9233a.get();
        if (context == null || this.f9235e.e() == (dVar = new d(context, this.f9237i.A()))) {
            return;
        }
        this.f9235e.k(dVar, context);
        K();
        R();
        invalidateSelf();
    }

    private void K() {
        this.f9235e.g().setColor(this.f9237i.j());
        invalidateSelf();
    }

    private void L() {
        S();
        this.f9235e.l(true);
        R();
        invalidateSelf();
    }

    private void M() {
        setVisible(this.f9237i.G(), false);
    }

    private void N() {
        I();
        J();
        L();
        G();
        E();
        F();
        K();
        H();
        R();
        M();
    }

    private static void P(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void R() {
        Context context = (Context) this.f9233a.get();
        WeakReference weakReference = this.f9244p;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f9236h);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.f9245q;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        d(rect2, view);
        b.g(this.f9236h, this.f9238j, this.f9239k, this.f9242n, this.f9243o);
        float f10 = this.f9241m;
        if (f10 != -1.0f) {
            this.f9234c.g0(f10);
        }
        if (rect.equals(this.f9236h)) {
            return;
        }
        this.f9234c.setBounds(this.f9236h);
    }

    private void S() {
        if (o() != -2) {
            this.f9240l = ((int) Math.pow(10.0d, ((double) o()) - 1.0d)) - 1;
        } else {
            this.f9240l = p();
        }
    }

    private void b(View view) {
        ViewParent viewParentK = k();
        if (viewParentK == null) {
            viewParentK = view.getParent();
        }
        if ((viewParentK instanceof View) && (viewParentK.getParent() instanceof View)) {
            c(view, (View) viewParentK.getParent());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(View view, View view2) {
        float y10;
        float x10;
        ViewParent parent;
        boolean z10;
        FrameLayout frameLayoutK = k();
        if (frameLayoutK == null) {
            float y11 = view.getY();
            x10 = view.getX();
            parent = view.getParent();
            y10 = y11;
        } else {
            y10 = 0.0f;
            x10 = 0.0f;
            parent = frameLayoutK;
        }
        while (true) {
            z10 = parent instanceof View;
            if (!z10 || parent == view2) {
                break;
            }
            ViewParent parent2 = parent.getParent();
            if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getClipChildren()) {
                break;
            }
            View view3 = (View) parent;
            y10 += view3.getY();
            x10 += view3.getX();
            parent = parent.getParent();
        }
        if (z10) {
            float fY = y(y10);
            float fN = n(x10);
            View view4 = (View) parent;
            float fI = i(view4.getHeight(), y10);
            float fT = t(view4.getWidth(), x10);
            if (fY < 0.0f) {
                this.f9239k += Math.abs(fY);
            }
            if (fN < 0.0f) {
                this.f9238j += Math.abs(fN);
            }
            if (fI > 0.0f) {
                this.f9239k -= Math.abs(fI);
            }
            if (fT > 0.0f) {
                this.f9238j -= Math.abs(fT);
            }
        }
    }

    private void d(Rect rect, View view) {
        float f10;
        float f11;
        float f12 = B() ? this.f9237i.f9200d : this.f9237i.f9199c;
        this.f9241m = f12;
        if (f12 != -1.0f) {
            this.f9242n = f12;
            this.f9243o = f12;
        } else {
            this.f9242n = Math.round((B() ? this.f9237i.f9203g : this.f9237i.f9201e) / 2.0f);
            this.f9243o = Math.round((B() ? this.f9237i.f9204h : this.f9237i.f9202f) / 2.0f);
        }
        if (B()) {
            String strH = h();
            this.f9242n = Math.max(this.f9242n, (this.f9235e.h(strH) / 2.0f) + this.f9237i.g());
            float fMax = Math.max(this.f9243o, (this.f9235e.f(strH) / 2.0f) + this.f9237i.k());
            this.f9243o = fMax;
            this.f9242n = Math.max(this.f9242n, fMax);
        }
        int iA = A();
        int iF = this.f9237i.f();
        if (iF == 8388691 || iF == 8388693) {
            this.f9239k = rect.bottom - iA;
        } else {
            this.f9239k = rect.top + iA;
        }
        int iZ = z();
        int iF2 = this.f9237i.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            if (this.f9237i.f9208l == 0) {
                f10 = view.getLayoutDirection() == 0 ? (rect.left + this.f9242n) - ((this.f9243o * 2.0f) - iZ) : (rect.right - this.f9242n) + ((this.f9243o * 2.0f) - iZ);
            } else {
                f10 = view.getLayoutDirection() == 0 ? (rect.left - this.f9242n) + iZ : (rect.right + this.f9242n) - iZ;
            }
            this.f9238j = f10;
        } else {
            if (this.f9237i.f9208l == 0) {
                f11 = view.getLayoutDirection() == 0 ? (rect.right + this.f9242n) - iZ : (rect.left - this.f9242n) + iZ;
            } else {
                f11 = view.getLayoutDirection() == 0 ? (rect.right - this.f9242n) + ((this.f9243o * 2.0f) - iZ) : (rect.left + this.f9242n) - ((this.f9243o * 2.0f) - iZ);
            }
            this.f9238j = f11;
        }
        if (this.f9237i.F()) {
            b(view);
        } else {
            c(view, null);
        }
    }

    public static a e(Context context) {
        return new a(context, 0, f9232s, f9231r, null);
    }

    static a f(Context context, BadgeState.State state) {
        return new a(context, 0, f9232s, f9231r, state);
    }

    private void g(Canvas canvas) {
        String strH = h();
        if (strH != null) {
            Rect rect = new Rect();
            this.f9235e.g().getTextBounds(strH, 0, strH.length(), rect);
            float fExactCenterY = this.f9239k - rect.exactCenterY();
            canvas.drawText(strH, this.f9238j, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.f9235e.g());
        }
    }

    private String h() {
        if (D()) {
            return w();
        }
        if (C()) {
            return r();
        }
        return null;
    }

    private float i(float f10, float f11) {
        return ((this.f9239k + this.f9243o) - f10) + f11;
    }

    private CharSequence l() {
        return this.f9237i.p();
    }

    private float n(float f10) {
        return (this.f9238j - this.f9242n) + f10;
    }

    private String r() {
        if (this.f9240l == -2 || q() <= this.f9240l) {
            return NumberFormat.getInstance(this.f9237i.x()).format(q());
        }
        Context context = (Context) this.f9233a.get();
        return context == null ? "" : String.format(this.f9237i.x(), context.getString(k.f14610w), Integer.valueOf(this.f9240l), "+");
    }

    private String s() {
        Context context;
        if (this.f9237i.q() == 0 || (context = (Context) this.f9233a.get()) == null) {
            return null;
        }
        return (this.f9240l == -2 || q() <= this.f9240l) ? context.getResources().getQuantityString(this.f9237i.q(), q(), Integer.valueOf(q())) : context.getString(this.f9237i.n(), Integer.valueOf(this.f9240l));
    }

    private float t(float f10, float f11) {
        return ((this.f9238j + this.f9242n) - f10) + f11;
    }

    private String w() {
        String strV = v();
        int iO = o();
        if (iO == -2 || strV == null || strV.length() <= iO) {
            return strV;
        }
        Context context = (Context) this.f9233a.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(k.f14598k), strV.substring(0, iO - 1), "…");
    }

    private CharSequence x() {
        CharSequence charSequenceO = this.f9237i.o();
        return charSequenceO != null ? charSequenceO : v();
    }

    private float y(float f10) {
        return (this.f9239k - this.f9243o) + f10;
    }

    private int z() {
        int iR = B() ? this.f9237i.r() : this.f9237i.s();
        if (this.f9237i.f9207k == 1) {
            iR += B() ? this.f9237i.f9206j : this.f9237i.f9205i;
        }
        return iR + this.f9237i.b();
    }

    public boolean C() {
        return !this.f9237i.E() && this.f9237i.D();
    }

    public boolean D() {
        return this.f9237i.E();
    }

    public void O(int i10) {
        BadgeState badgeState = this.f9237i;
        if (badgeState.f9208l != i10) {
            badgeState.f9208l = i10;
            R();
        }
    }

    public void Q(View view, FrameLayout frameLayout) {
        this.f9244p = new WeakReference(view);
        this.f9245q = new WeakReference(frameLayout);
        P(view);
        R();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.w.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f9234c.draw(canvas);
        if (B()) {
            g(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9237i.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9236h.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9236h.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public CharSequence j() {
        if (!isVisible()) {
            return null;
        }
        if (D()) {
            return x();
        }
        return C() ? s() : l();
    }

    public FrameLayout k() {
        WeakReference weakReference = this.f9245q;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public int m() {
        return this.f9237i.s();
    }

    public int o() {
        return this.f9237i.u();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.w.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public int p() {
        return this.f9237i.v();
    }

    public int q() {
        if (this.f9237i.D()) {
            return this.f9237i.w();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9237i.I(i10);
        E();
    }

    BadgeState.State u() {
        return this.f9237i.y();
    }

    public String v() {
        return this.f9237i.z();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
