package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.gms.common.api.Api;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import com.google.firebase.perf.util.Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k5.m;
import l5.h;
import u5.c;
import u5.d;
import x5.i;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b extends i implements Drawable.Callback, w.b {
    private static final int[] W0 = {R.attr.state_enabled};
    private static final ShapeDrawable X0 = new ShapeDrawable(new OvalShape());
    private final w A0;
    private int B0;
    private int C0;
    private int D0;
    private int E0;
    private int F0;
    private int G0;
    private boolean H0;
    private int I0;
    private int J0;
    private ColorFilter K0;
    private PorterDuffColorFilter L0;
    private ColorStateList M;
    private ColorStateList M0;
    private ColorStateList N;
    private PorterDuff.Mode N0;
    private float O;
    private int[] O0;
    private float P;
    private boolean P0;
    private ColorStateList Q;
    private ColorStateList Q0;
    private float R;
    private WeakReference R0;
    private ColorStateList S;
    private TextUtils.TruncateAt S0;
    private CharSequence T;
    private boolean T0;
    private boolean U;
    private int U0;
    private Drawable V;
    private boolean V0;
    private ColorStateList W;
    private float X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Drawable f9538a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Drawable f9539b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f9540c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f9541d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private CharSequence f9542e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f9543f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f9544g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Drawable f9545h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ColorStateList f9546i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private h f9547j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private h f9548k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f9549l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f9550m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f9551n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f9552o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f9553p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f9554q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f9555r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f9556s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final Context f9557t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Paint f9558u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final Paint f9559v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Paint.FontMetrics f9560w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final RectF f9561x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final PointF f9562y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Path f9563z0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void onChipDrawableSizeChange();
    }

    private b(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.P = -1.0f;
        this.f9558u0 = new Paint(1);
        this.f9560w0 = new Paint.FontMetrics();
        this.f9561x0 = new RectF();
        this.f9562y0 = new PointF();
        this.f9563z0 = new Path();
        this.J0 = Constants.MAX_HOST_LENGTH;
        this.N0 = PorterDuff.Mode.SRC_IN;
        this.R0 = new WeakReference(null);
        Y(context);
        this.f9557t0 = context;
        w wVar = new w(this);
        this.A0 = wVar;
        this.T = "";
        wVar.g().density = context.getResources().getDisplayMetrics().density;
        this.f9559v0 = null;
        int[] iArr = W0;
        setState(iArr);
        I2(iArr);
        this.T0 = true;
        X0.setTint(-1);
    }

    private void E0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        h0.a.m(drawable, h0.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f9538a0) {
            if (drawable.isStateful()) {
                drawable.setState(q1());
            }
            drawable.setTintList(this.f9540c0);
            return;
        }
        Drawable drawable2 = this.V;
        if (drawable == drawable2 && this.Y) {
            drawable2.setTintList(this.W);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void F0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (l3() || k3()) {
            float f10 = this.f9549l0 + this.f9550m0;
            float fU1 = u1();
            if (h0.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fU1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fU1;
            }
            float fT1 = t1();
            float fExactCenterY = rect.exactCenterY() - (fT1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fT1;
        }
    }

    private ColorFilter F1() {
        ColorFilter colorFilter = this.K0;
        return colorFilter != null ? colorFilter : this.L0;
    }

    private void H0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m3()) {
            float f10 = this.f9556s0 + this.f9555r0 + this.f9541d0 + this.f9554q0 + this.f9553p0;
            if (h0.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean H1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void I0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m3()) {
            float f10 = this.f9556s0 + this.f9555r0;
            if (h0.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f9541d0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f9541d0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f9541d0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void J0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m3()) {
            float f10 = this.f9556s0 + this.f9555r0 + this.f9541d0 + this.f9554q0 + this.f9553p0;
            if (h0.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void L0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.T != null) {
            float fG0 = this.f9549l0 + G0() + this.f9552o0;
            float fK0 = this.f9556s0 + K0() + this.f9553p0;
            if (h0.a.f(this) == 0) {
                rectF.left = rect.left + fG0;
                rectF.right = rect.right - fK0;
            } else {
                rectF.left = rect.left + fK0;
                rectF.right = rect.right - fG0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private float M0() {
        this.A0.g().getFontMetrics(this.f9560w0);
        Paint.FontMetrics fontMetrics = this.f9560w0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean N1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private boolean O0() {
        return this.f9544g0 && this.f9545h0 != null && this.f9543f0;
    }

    private static boolean O1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static b P0(Context context, AttributeSet attributeSet, int i10, int i11) {
        b bVar = new b(context, attributeSet, i10, i11);
        bVar.Q1(attributeSet, i10, i11);
        return bVar;
    }

    private static boolean P1(d dVar) {
        return (dVar == null || dVar.j() == null || !dVar.j().isStateful()) ? false : true;
    }

    private void Q0(Canvas canvas, Rect rect) {
        if (k3()) {
            F0(rect, this.f9561x0);
            RectF rectF = this.f9561x0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f9545h0.setBounds(0, 0, (int) this.f9561x0.width(), (int) this.f9561x0.height());
            this.f9545h0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void Q1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = z.i(this.f9557t0, attributeSet, m.f14690e1, i10, i11, new int[0]);
        this.V0 = typedArrayI.hasValue(m.P1);
        y2(c.a(this.f9557t0, typedArrayI, m.C1));
        c2(c.a(this.f9557t0, typedArrayI, m.f14813p1));
        q2(typedArrayI.getDimension(m.f14901x1, 0.0f));
        int i12 = m.f14824q1;
        if (typedArrayI.hasValue(i12)) {
            e2(typedArrayI.getDimension(i12, 0.0f));
        }
        u2(c.a(this.f9557t0, typedArrayI, m.A1));
        w2(typedArrayI.getDimension(m.B1, 0.0f));
        V2(c.a(this.f9557t0, typedArrayI, m.O1));
        a3(typedArrayI.getText(m.f14747j1));
        d dVarH = c.h(this.f9557t0, typedArrayI, m.f14702f1);
        dVarH.o(typedArrayI.getDimension(m.f14714g1, dVarH.k()));
        b3(dVarH);
        int i13 = typedArrayI.getInt(m.f14725h1, 0);
        if (i13 == 1) {
            N2(TextUtils.TruncateAt.START);
        } else if (i13 == 2) {
            N2(TextUtils.TruncateAt.MIDDLE);
        } else if (i13 == 3) {
            N2(TextUtils.TruncateAt.END);
        }
        p2(typedArrayI.getBoolean(m.f14890w1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            p2(typedArrayI.getBoolean(m.f14857t1, false));
        }
        i2(c.e(this.f9557t0, typedArrayI, m.f14846s1));
        int i14 = m.f14879v1;
        if (typedArrayI.hasValue(i14)) {
            m2(c.a(this.f9557t0, typedArrayI, i14));
        }
        k2(typedArrayI.getDimension(m.f14868u1, -1.0f));
        L2(typedArrayI.getBoolean(m.J1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            L2(typedArrayI.getBoolean(m.E1, false));
        }
        z2(c.e(this.f9557t0, typedArrayI, m.D1));
        J2(c.a(this.f9557t0, typedArrayI, m.I1));
        E2(typedArrayI.getDimension(m.G1, 0.0f));
        U1(typedArrayI.getBoolean(m.f14758k1, false));
        b2(typedArrayI.getBoolean(m.f14802o1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            b2(typedArrayI.getBoolean(m.f14780m1, false));
        }
        W1(c.e(this.f9557t0, typedArrayI, m.f14769l1));
        int i15 = m.f14791n1;
        if (typedArrayI.hasValue(i15)) {
            Y1(c.a(this.f9557t0, typedArrayI, i15));
        }
        Y2(h.c(this.f9557t0, typedArrayI, m.Q1));
        O2(h.c(this.f9557t0, typedArrayI, m.L1));
        s2(typedArrayI.getDimension(m.f14923z1, 0.0f));
        S2(typedArrayI.getDimension(m.N1, 0.0f));
        Q2(typedArrayI.getDimension(m.M1, 0.0f));
        g3(typedArrayI.getDimension(m.S1, 0.0f));
        d3(typedArrayI.getDimension(m.R1, 0.0f));
        G2(typedArrayI.getDimension(m.H1, 0.0f));
        B2(typedArrayI.getDimension(m.F1, 0.0f));
        g2(typedArrayI.getDimension(m.f14835r1, 0.0f));
        U2(typedArrayI.getDimensionPixelSize(m.f14736i1, Api.BaseClientBuilder.API_PRIORITY_OTHER));
        typedArrayI.recycle();
    }

    private void R0(Canvas canvas, Rect rect) {
        if (this.V0) {
            return;
        }
        this.f9558u0.setColor(this.C0);
        this.f9558u0.setStyle(Paint.Style.FILL);
        this.f9558u0.setColorFilter(F1());
        this.f9561x0.set(rect);
        canvas.drawRoundRect(this.f9561x0, c1(), c1(), this.f9558u0);
    }

    private void S0(Canvas canvas, Rect rect) {
        if (l3()) {
            F0(rect, this.f9561x0);
            RectF rectF = this.f9561x0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.V.setBounds(0, 0, (int) this.f9561x0.width(), (int) this.f9561x0.height());
            this.V.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean S1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.M;
        int iQ = q(colorStateList != null ? colorStateList.getColorForState(iArr, this.B0) : 0);
        boolean state = true;
        if (this.B0 != iQ) {
            this.B0 = iQ;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.N;
        int iQ2 = q(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.C0) : 0);
        if (this.C0 != iQ2) {
            this.C0 = iQ2;
            zOnStateChange = true;
        }
        int i10 = o5.a.i(iQ, iQ2);
        if ((this.D0 != i10) | (F() == null)) {
            this.D0 = i10;
            k0(ColorStateList.valueOf(i10));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.Q;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.E0) : 0;
        if (this.E0 != colorForState) {
            this.E0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.Q0 == null || !v5.a.e(iArr)) ? 0 : this.Q0.getColorForState(iArr, this.F0);
        if (this.F0 != colorForState2) {
            this.F0 = colorForState2;
            if (this.P0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.A0.e() == null || this.A0.e().j() == null) ? 0 : this.A0.e().j().getColorForState(iArr, this.G0);
        if (this.G0 != colorForState3) {
            this.G0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = H1(getState(), R.attr.state_checked) && this.f9543f0;
        if (this.H0 == z11 || this.f9545h0 == null) {
            z10 = false;
        } else {
            float fG0 = G0();
            this.H0 = z11;
            if (fG0 != G0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.M0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.I0) : 0;
        if (this.I0 != colorForState4) {
            this.I0 = colorForState4;
            this.L0 = com.google.android.material.drawable.d.o(this, this.M0, this.N0);
        } else {
            state = zOnStateChange;
        }
        if (O1(this.V)) {
            state |= this.V.setState(iArr);
        }
        if (O1(this.f9545h0)) {
            state |= this.f9545h0.setState(iArr);
        }
        if (O1(this.f9538a0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f9538a0.setState(iArr3);
        }
        if (O1(this.f9539b0)) {
            state |= this.f9539b0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            R1();
        }
        return state;
    }

    private void T0(Canvas canvas, Rect rect) {
        if (this.R <= 0.0f || this.V0) {
            return;
        }
        this.f9558u0.setColor(this.E0);
        this.f9558u0.setStyle(Paint.Style.STROKE);
        if (!this.V0) {
            this.f9558u0.setColorFilter(F1());
        }
        RectF rectF = this.f9561x0;
        float f10 = rect.left;
        float f11 = this.R;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.P - (this.R / 2.0f);
        canvas.drawRoundRect(this.f9561x0, f12, f12, this.f9558u0);
    }

    private void U0(Canvas canvas, Rect rect) {
        if (this.V0) {
            return;
        }
        this.f9558u0.setColor(this.B0);
        this.f9558u0.setStyle(Paint.Style.FILL);
        this.f9561x0.set(rect);
        canvas.drawRoundRect(this.f9561x0, c1(), c1(), this.f9558u0);
    }

    private void V0(Canvas canvas, Rect rect) {
        if (m3()) {
            I0(rect, this.f9561x0);
            RectF rectF = this.f9561x0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f9538a0.setBounds(0, 0, (int) this.f9561x0.width(), (int) this.f9561x0.height());
            this.f9539b0.setBounds(this.f9538a0.getBounds());
            this.f9539b0.jumpToCurrentState();
            this.f9539b0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void W0(Canvas canvas, Rect rect) {
        this.f9558u0.setColor(this.F0);
        this.f9558u0.setStyle(Paint.Style.FILL);
        this.f9561x0.set(rect);
        if (!this.V0) {
            canvas.drawRoundRect(this.f9561x0, c1(), c1(), this.f9558u0);
        } else {
            l(new RectF(rect), this.f9563z0);
            super.w(canvas, this.f9558u0, this.f9563z0, B());
        }
    }

    private void X0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f9559v0;
        if (paint != null) {
            paint.setColor(g0.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f9559v0);
            if (l3() || k3()) {
                F0(rect, this.f9561x0);
                canvas.drawRect(this.f9561x0, this.f9559v0);
            }
            if (this.T != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f9559v0);
            } else {
                canvas2 = canvas;
            }
            if (m3()) {
                I0(rect, this.f9561x0);
                canvas2.drawRect(this.f9561x0, this.f9559v0);
            }
            this.f9559v0.setColor(g0.a.k(-65536, 127));
            H0(rect, this.f9561x0);
            canvas2.drawRect(this.f9561x0, this.f9559v0);
            this.f9559v0.setColor(g0.a.k(-16711936, 127));
            J0(rect, this.f9561x0);
            canvas2.drawRect(this.f9561x0, this.f9559v0);
        }
    }

    private void Y0(Canvas canvas, Rect rect) {
        if (this.T != null) {
            Paint.Align alignN0 = N0(rect, this.f9562y0);
            L0(rect, this.f9561x0);
            if (this.A0.e() != null) {
                this.A0.g().drawableState = getState();
                this.A0.n(this.f9557t0);
            }
            this.A0.g().setTextAlign(alignN0);
            int iSave = 0;
            boolean z10 = Math.round(this.A0.h(B1().toString())) > Math.round(this.f9561x0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f9561x0);
            }
            CharSequence charSequenceEllipsize = this.T;
            if (z10 && this.S0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.A0.g(), this.f9561x0.width(), this.S0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f9562y0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.A0.g());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean k3() {
        return this.f9544g0 && this.f9545h0 != null && this.H0;
    }

    private boolean l3() {
        return this.U && this.V != null;
    }

    private boolean m3() {
        return this.Z && this.f9538a0 != null;
    }

    private void n3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void o3() {
        this.Q0 = this.P0 ? v5.a.d(this.S) : null;
    }

    private void p3() {
        this.f9539b0 = new RippleDrawable(v5.a.d(z1()), this.f9538a0, X0);
    }

    private float t1() {
        Drawable drawable = this.H0 ? this.f9545h0 : this.V;
        float fCeil = this.X;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(c0.g(this.f9557t0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float u1() {
        Drawable drawable = this.H0 ? this.f9545h0 : this.V;
        float f10 = this.X;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void y2(ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            onStateChange(getState());
        }
    }

    public h A1() {
        return this.f9547j0;
    }

    public void A2(CharSequence charSequence) {
        if (this.f9542e0 != charSequence) {
            this.f9542e0 = o0.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public CharSequence B1() {
        return this.T;
    }

    public void B2(float f10) {
        if (this.f9555r0 != f10) {
            this.f9555r0 = f10;
            invalidateSelf();
            if (m3()) {
                R1();
            }
        }
    }

    public d C1() {
        return this.A0.e();
    }

    public void C2(int i10) {
        B2(this.f9557t0.getResources().getDimension(i10));
    }

    public float D1() {
        return this.f9553p0;
    }

    public void D2(int i10) {
        z2(k.a.b(this.f9557t0, i10));
    }

    public float E1() {
        return this.f9552o0;
    }

    public void E2(float f10) {
        if (this.f9541d0 != f10) {
            this.f9541d0 = f10;
            invalidateSelf();
            if (m3()) {
                R1();
            }
        }
    }

    public void F2(int i10) {
        E2(this.f9557t0.getResources().getDimension(i10));
    }

    float G0() {
        if (l3() || k3()) {
            return this.f9550m0 + u1() + this.f9551n0;
        }
        return 0.0f;
    }

    public boolean G1() {
        return this.P0;
    }

    public void G2(float f10) {
        if (this.f9554q0 != f10) {
            this.f9554q0 = f10;
            invalidateSelf();
            if (m3()) {
                R1();
            }
        }
    }

    public void H2(int i10) {
        G2(this.f9557t0.getResources().getDimension(i10));
    }

    public boolean I1() {
        return this.f9543f0;
    }

    public boolean I2(int[] iArr) {
        if (Arrays.equals(this.O0, iArr)) {
            return false;
        }
        this.O0 = iArr;
        if (m3()) {
            return S1(getState(), iArr);
        }
        return false;
    }

    public boolean J1() {
        return this.f9544g0;
    }

    public void J2(ColorStateList colorStateList) {
        if (this.f9540c0 != colorStateList) {
            this.f9540c0 = colorStateList;
            if (m3()) {
                this.f9538a0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    float K0() {
        if (m3()) {
            return this.f9554q0 + this.f9541d0 + this.f9555r0;
        }
        return 0.0f;
    }

    public boolean K1() {
        return this.U;
    }

    public void K2(int i10) {
        J2(k.a.a(this.f9557t0, i10));
    }

    public boolean L1() {
        return O1(this.f9538a0);
    }

    public void L2(boolean z10) {
        if (this.Z != z10) {
            boolean zM3 = m3();
            this.Z = z10;
            boolean zM4 = m3();
            if (zM3 != zM4) {
                if (zM4) {
                    E0(this.f9538a0);
                } else {
                    n3(this.f9538a0);
                }
                invalidateSelf();
                R1();
            }
        }
    }

    public boolean M1() {
        return this.Z;
    }

    public void M2(a aVar) {
        this.R0 = new WeakReference(aVar);
    }

    Paint.Align N0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.T != null) {
            float fG0 = this.f9549l0 + G0() + this.f9552o0;
            if (h0.a.f(this) == 0) {
                pointF.x = rect.left + fG0;
            } else {
                pointF.x = rect.right - fG0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - M0();
        }
        return align;
    }

    public void N2(TextUtils.TruncateAt truncateAt) {
        this.S0 = truncateAt;
    }

    public void O2(h hVar) {
        this.f9548k0 = hVar;
    }

    public void P2(int i10) {
        O2(h.d(this.f9557t0, i10));
    }

    public void Q2(float f10) {
        if (this.f9551n0 != f10) {
            float fG0 = G0();
            this.f9551n0 = f10;
            float fG1 = G0();
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    protected void R1() {
        a aVar = (a) this.R0.get();
        if (aVar != null) {
            aVar.onChipDrawableSizeChange();
        }
    }

    public void R2(int i10) {
        Q2(this.f9557t0.getResources().getDimension(i10));
    }

    public void S2(float f10) {
        if (this.f9550m0 != f10) {
            float fG0 = G0();
            this.f9550m0 = f10;
            float fG1 = G0();
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    boolean T1(boolean z10) {
        if (this.f9538a0 != null) {
            return I2(z10 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : W0);
        }
        return false;
    }

    public void T2(int i10) {
        S2(this.f9557t0.getResources().getDimension(i10));
    }

    public void U1(boolean z10) {
        if (this.f9543f0 != z10) {
            this.f9543f0 = z10;
            float fG0 = G0();
            if (!z10 && this.H0) {
                this.H0 = false;
            }
            float fG1 = G0();
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    public void U2(int i10) {
        this.U0 = i10;
    }

    public void V1(int i10) {
        U1(this.f9557t0.getResources().getBoolean(i10));
    }

    public void V2(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            o3();
            onStateChange(getState());
        }
    }

    public void W1(Drawable drawable) {
        if (this.f9545h0 != drawable) {
            float fG0 = G0();
            this.f9545h0 = drawable;
            float fG1 = G0();
            n3(this.f9545h0);
            E0(this.f9545h0);
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    public void W2(int i10) {
        V2(k.a.a(this.f9557t0, i10));
    }

    public void X1(int i10) {
        W1(k.a.b(this.f9557t0, i10));
    }

    void X2(boolean z10) {
        this.T0 = z10;
    }

    public void Y1(ColorStateList colorStateList) {
        if (this.f9546i0 != colorStateList) {
            this.f9546i0 = colorStateList;
            if (O0()) {
                this.f9545h0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y2(h hVar) {
        this.f9547j0 = hVar;
    }

    public Drawable Z0() {
        return this.f9545h0;
    }

    public void Z1(int i10) {
        Y1(k.a.a(this.f9557t0, i10));
    }

    public void Z2(int i10) {
        Y2(h.d(this.f9557t0, i10));
    }

    @Override // com.google.android.material.internal.w.b
    public void a() {
        R1();
        invalidateSelf();
    }

    public ColorStateList a1() {
        return this.f9546i0;
    }

    public void a2(int i10) {
        b2(this.f9557t0.getResources().getBoolean(i10));
    }

    public void a3(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.T, charSequence)) {
            return;
        }
        this.T = charSequence;
        this.A0.m(true);
        invalidateSelf();
        R1();
    }

    public ColorStateList b1() {
        return this.N;
    }

    public void b2(boolean z10) {
        if (this.f9544g0 != z10) {
            boolean zK3 = k3();
            this.f9544g0 = z10;
            boolean zK4 = k3();
            if (zK3 != zK4) {
                if (zK4) {
                    E0(this.f9545h0);
                } else {
                    n3(this.f9545h0);
                }
                invalidateSelf();
                R1();
            }
        }
    }

    public void b3(d dVar) {
        this.A0.k(dVar, this.f9557t0);
    }

    public float c1() {
        return this.V0 ? R() : this.P;
    }

    public void c2(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            onStateChange(getState());
        }
    }

    public void c3(int i10) {
        b3(new d(this.f9557t0, i10));
    }

    public float d1() {
        return this.f9556s0;
    }

    public void d2(int i10) {
        c2(k.a.a(this.f9557t0, i10));
    }

    public void d3(float f10) {
        if (this.f9553p0 != f10) {
            this.f9553p0 = f10;
            invalidateSelf();
            R1();
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.J0;
        if (i10 < 255) {
            canvas2 = canvas;
            iA = n5.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        U0(canvas2, bounds);
        R0(canvas2, bounds);
        if (this.V0) {
            super.draw(canvas2);
        }
        T0(canvas2, bounds);
        W0(canvas2, bounds);
        S0(canvas2, bounds);
        Q0(canvas2, bounds);
        if (this.T0) {
            Y0(canvas2, bounds);
        }
        V0(canvas2, bounds);
        X0(canvas2, bounds);
        if (this.J0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public Drawable e1() {
        Drawable drawable = this.V;
        if (drawable != null) {
            return h0.a.q(drawable);
        }
        return null;
    }

    public void e2(float f10) {
        if (this.P != f10) {
            this.P = f10;
            setShapeAppearanceModel(M().x(f10));
        }
    }

    public void e3(int i10) {
        d3(this.f9557t0.getResources().getDimension(i10));
    }

    public float f1() {
        return this.X;
    }

    public void f2(int i10) {
        e2(this.f9557t0.getResources().getDimension(i10));
    }

    public void f3(float f10) {
        d dVarC1 = C1();
        if (dVarC1 != null) {
            dVarC1.o(f10);
            this.A0.g().setTextSize(f10);
            a();
        }
    }

    public ColorStateList g1() {
        return this.W;
    }

    public void g2(float f10) {
        if (this.f9556s0 != f10) {
            this.f9556s0 = f10;
            invalidateSelf();
            R1();
        }
    }

    public void g3(float f10) {
        if (this.f9552o0 != f10) {
            this.f9552o0 = f10;
            invalidateSelf();
            R1();
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.J0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.K0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.O;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f9549l0 + G0() + this.f9552o0 + this.A0.h(B1().toString()) + this.f9553p0 + K0() + this.f9556s0), this.U0);
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.V0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.P);
        } else {
            outline.setRoundRect(bounds, this.P);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public float h1() {
        return this.O;
    }

    public void h2(int i10) {
        g2(this.f9557t0.getResources().getDimension(i10));
    }

    public void h3(int i10) {
        g3(this.f9557t0.getResources().getDimension(i10));
    }

    public float i1() {
        return this.f9549l0;
    }

    public void i2(Drawable drawable) {
        Drawable drawableE1 = e1();
        if (drawableE1 != drawable) {
            float fG0 = G0();
            this.V = drawable != null ? h0.a.r(drawable).mutate() : null;
            float fG1 = G0();
            n3(drawableE1);
            if (l3()) {
                E0(this.V);
            }
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    public void i3(boolean z10) {
        if (this.P0 != z10) {
            this.P0 = z10;
            o3();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (N1(this.M) || N1(this.N) || N1(this.Q)) {
            return true;
        }
        return (this.P0 && N1(this.Q0)) || P1(this.A0.e()) || O0() || O1(this.V) || O1(this.f9545h0) || N1(this.M0);
    }

    public ColorStateList j1() {
        return this.Q;
    }

    public void j2(int i10) {
        i2(k.a.b(this.f9557t0, i10));
    }

    boolean j3() {
        return this.T0;
    }

    public float k1() {
        return this.R;
    }

    public void k2(float f10) {
        if (this.X != f10) {
            float fG0 = G0();
            this.X = f10;
            float fG1 = G0();
            invalidateSelf();
            if (fG0 != fG1) {
                R1();
            }
        }
    }

    public Drawable l1() {
        Drawable drawable = this.f9538a0;
        if (drawable != null) {
            return h0.a.q(drawable);
        }
        return null;
    }

    public void l2(int i10) {
        k2(this.f9557t0.getResources().getDimension(i10));
    }

    public CharSequence m1() {
        return this.f9542e0;
    }

    public void m2(ColorStateList colorStateList) {
        this.Y = true;
        if (this.W != colorStateList) {
            this.W = colorStateList;
            if (l3()) {
                this.V.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float n1() {
        return this.f9555r0;
    }

    public void n2(int i10) {
        m2(k.a.a(this.f9557t0, i10));
    }

    public float o1() {
        return this.f9541d0;
    }

    public void o2(int i10) {
        p2(this.f9557t0.getResources().getBoolean(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (l3()) {
            zOnLayoutDirectionChanged |= h0.a.m(this.V, i10);
        }
        if (k3()) {
            zOnLayoutDirectionChanged |= h0.a.m(this.f9545h0, i10);
        }
        if (m3()) {
            zOnLayoutDirectionChanged |= h0.a.m(this.f9538a0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (l3()) {
            zOnLevelChange |= this.V.setLevel(i10);
        }
        if (k3()) {
            zOnLevelChange |= this.f9545h0.setLevel(i10);
        }
        if (m3()) {
            zOnLevelChange |= this.f9538a0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // x5.i, android.graphics.drawable.Drawable, com.google.android.material.internal.w.b
    public boolean onStateChange(int[] iArr) {
        if (this.V0) {
            super.onStateChange(iArr);
        }
        return S1(iArr, q1());
    }

    public float p1() {
        return this.f9554q0;
    }

    public void p2(boolean z10) {
        if (this.U != z10) {
            boolean zL3 = l3();
            this.U = z10;
            boolean zL4 = l3();
            if (zL3 != zL4) {
                if (zL4) {
                    E0(this.V);
                } else {
                    n3(this.V);
                }
                invalidateSelf();
                R1();
            }
        }
    }

    public int[] q1() {
        return this.O0;
    }

    public void q2(float f10) {
        if (this.O != f10) {
            this.O = f10;
            invalidateSelf();
            R1();
        }
    }

    public ColorStateList r1() {
        return this.f9540c0;
    }

    public void r2(int i10) {
        q2(this.f9557t0.getResources().getDimension(i10));
    }

    public void s1(RectF rectF) {
        J0(getBounds(), rectF);
    }

    public void s2(float f10) {
        if (this.f9549l0 != f10) {
            this.f9549l0 = f10;
            invalidateSelf();
            R1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.J0 != i10) {
            this.J0 = i10;
            invalidateSelf();
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.K0 != colorFilter) {
            this.K0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.M0 != colorStateList) {
            this.M0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.N0 != mode) {
            this.N0 = mode;
            this.L0 = com.google.android.material.drawable.d.o(this, this.M0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (l3()) {
            visible |= this.V.setVisible(z10, z11);
        }
        if (k3()) {
            visible |= this.f9545h0.setVisible(z10, z11);
        }
        if (m3()) {
            visible |= this.f9538a0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(int i10) {
        s2(this.f9557t0.getResources().getDimension(i10));
    }

    public void u2(ColorStateList colorStateList) {
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            if (this.V0) {
                w0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public TextUtils.TruncateAt v1() {
        return this.S0;
    }

    public void v2(int i10) {
        u2(k.a.a(this.f9557t0, i10));
    }

    public h w1() {
        return this.f9548k0;
    }

    public void w2(float f10) {
        if (this.R != f10) {
            this.R = f10;
            this.f9558u0.setStrokeWidth(f10);
            if (this.V0) {
                super.x0(f10);
            }
            invalidateSelf();
        }
    }

    public float x1() {
        return this.f9551n0;
    }

    public void x2(int i10) {
        w2(this.f9557t0.getResources().getDimension(i10));
    }

    public float y1() {
        return this.f9550m0;
    }

    public ColorStateList z1() {
        return this.S;
    }

    public void z2(Drawable drawable) {
        Drawable drawableL1 = l1();
        if (drawableL1 != drawable) {
            float fK0 = K0();
            this.f9538a0 = drawable != null ? h0.a.r(drawable).mutate() : null;
            p3();
            float fK1 = K0();
            n3(drawableL1);
            if (m3()) {
                E0(this.f9538a0);
            }
            invalidateSelf();
            if (fK0 != fK1) {
                R1();
            }
        }
    }
}
