package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private Typeface D;
    private u5.a E;
    private u5.a F;
    private CharSequence H;
    private CharSequence I;
    private boolean J;
    private float L;
    private float M;
    private float N;
    private float O;
    private float P;
    private int Q;
    private int R;
    private int[] S;
    private boolean T;
    private final TextPaint U;
    private final TextPaint V;
    private TimeInterpolator W;
    private TimeInterpolator X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9876a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f9877a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9878b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private ColorStateList f9879b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9880c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f9881c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9882d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f9883d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f9884e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f9885e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9886f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ColorStateList f9887f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f9888g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f9889g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f9890h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f9891h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f9892i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f9893i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f9894j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private StaticLayout f9895j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f9897k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f9899l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f9901m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f9903n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f9904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f9906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9910r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f9912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f9914t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private v f9915t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f9916u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f9918v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f9920w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f9921w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f9922x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f9923y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f9924z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9896k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9898l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f9900m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f9902n = 15.0f;
    private TextUtils.TruncateAt G = TextUtils.TruncateAt.END;
    private boolean K = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f9905o0 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f9907p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f9909q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f9911r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f9913s0 = StaticLayoutBuilderCompat.f9854o;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f9917u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f9919v0 = -1;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements u5.a.InterfaceC0252a {
        a() {
        }

        @Override // u5.a.InterfaceC0252a
        public void a(Typeface typeface) {
            b.this.p0(typeface);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0130b implements u5.a.InterfaceC0252a {
        C0130b() {
        }

        @Override // u5.a.InterfaceC0252a
        public void a(Typeface typeface) {
            b.this.C0(typeface);
        }
    }

    public b(View view) {
        this.f9876a = view;
        TextPaint textPaint = new TextPaint(129);
        this.U = textPaint;
        this.V = new TextPaint(textPaint);
        this.f9890h = new Rect();
        this.f9888g = new Rect();
        this.f9894j = new RectF();
        this.f9884e = e();
        a0(view.getContext().getResources().getConfiguration());
    }

    private boolean D0(Typeface typeface) {
        u5.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.C == typeface) {
            return false;
        }
        this.C = typeface;
        Typeface typefaceB = u5.j.b(this.f9876a.getContext().getResources().getConfiguration(), typeface);
        this.B = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.C;
        }
        this.A = typefaceB;
        return true;
    }

    private void I0(float f10) {
        h(f10);
        this.f9876a.postInvalidateOnAnimation();
    }

    private Layout.Alignment N() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f9896k, this.J ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void Q(TextPaint textPaint) {
        textPaint.setTextSize(this.f9902n);
        textPaint.setTypeface(this.f9922x);
        textPaint.setLetterSpacing(this.f9889g0);
    }

    private void R(TextPaint textPaint) {
        textPaint.setTextSize(this.f9900m);
        textPaint.setTypeface(this.A);
        textPaint.setLetterSpacing(this.f9891h0);
    }

    private void T(float f10) {
        if (this.f9880c) {
            this.f9894j.set(f10 < this.f9884e ? this.f9888g : this.f9890h);
            return;
        }
        this.f9894j.left = Z(this.f9888g.left, this.f9890h.left, f10, this.W);
        this.f9894j.top = Z(this.f9910r, this.f9912s, f10, this.W);
        this.f9894j.right = Z(this.f9888g.right, this.f9890h.right, f10, this.W);
        this.f9894j.bottom = Z(this.f9888g.bottom, this.f9890h.bottom, f10, this.W);
    }

    private boolean T0() {
        if (this.f9905o0 > 1 || this.f9907p0 > 1) {
            return !this.J || this.f9880c;
        }
        return false;
    }

    private static boolean U(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean U0() {
        return this.f9907p0 == 1;
    }

    private boolean V() {
        return this.f9876a.getLayoutDirection() == 1;
    }

    private boolean Y(CharSequence charSequence, boolean z10) {
        return (z10 ? o0.m.f15909d : o0.m.f15908c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float Z(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return l5.a.a(f10, f11, f12);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        float fB0;
        i(1.0f, z10);
        if (this.I != null && this.f9895j0 != null) {
            this.f9903n0 = U0() ? TextUtils.ellipsize(this.I, this.U, this.f9895j0.getWidth(), this.G) : this.I;
        }
        CharSequence charSequence = this.f9903n0;
        if (charSequence != null) {
            this.f9897k0 = b0(this.U, charSequence);
        } else {
            this.f9897k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f9898l, this.J ? 1 : 0);
        Rect rect = this.f9892i;
        if (rect == null) {
            rect = this.f9890h;
        }
        int i10 = absoluteGravity & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i10 == 48) {
            this.f9912s = rect.top;
        } else if (i10 != 80) {
            this.f9912s = rect.centerY() - ((this.U.descent() - this.U.ascent()) / 2.0f);
        } else {
            this.f9912s = rect.bottom + this.U.ascent();
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f9916u = rect.centerX() - (this.f9897k0 / 2.0f);
        } else if (i11 != 5) {
            this.f9916u = rect.left;
        } else {
            this.f9916u = rect.right - this.f9897k0;
        }
        if (this.f9897k0 <= this.f9890h.width()) {
            float f10 = this.f9916u;
            float fMax = f10 + Math.max(0.0f, this.f9890h.left - f10);
            this.f9916u = fMax;
            this.f9916u = fMax + Math.min(0.0f, this.f9890h.right - (this.f9897k0 + fMax));
        }
        if (m() <= this.f9890h.height()) {
            float f11 = this.f9912s;
            float fMax2 = f11 + Math.max(0.0f, this.f9890h.top - f11);
            this.f9912s = fMax2;
            this.f9912s = fMax2 + Math.min(0.0f, this.f9890h.bottom - (r() + fMax2));
        }
        i(0.0f, z10);
        StaticLayout staticLayout = this.f9895j0;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f9895j0;
        if (staticLayout2 == null || this.f9905o0 <= 1) {
            CharSequence charSequence2 = this.I;
            fB0 = charSequence2 != null ? b0(this.U, charSequence2) : 0.0f;
        } else {
            fB0 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f9895j0;
        this.f9908q = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f9896k, this.J ? 1 : 0);
        int i12 = absoluteGravity2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i12 == 48) {
            this.f9910r = this.f9888g.top;
        } else if (i12 != 80) {
            this.f9910r = this.f9888g.centerY() - (height / 2.0f);
        } else {
            this.f9910r = (this.f9888g.bottom - height) + (this.f9921w0 ? this.U.descent() : 0.0f);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f9914t = this.f9888g.centerX() - (fB0 / 2.0f);
        } else if (i13 != 5) {
            this.f9914t = this.f9888g.left;
        } else {
            this.f9914t = this.f9888g.right - fB0;
        }
        I0(this.f9878b);
    }

    private float b0(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private void c() {
        g(this.f9878b);
    }

    private float d(float f10) {
        float f11 = this.f9884e;
        return f10 <= f11 ? l5.a.b(1.0f, 0.0f, this.f9882d, f11, f10) : l5.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private float e() {
        float f10 = this.f9882d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private static boolean e0(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private boolean f(CharSequence charSequence) {
        boolean zV = V();
        return this.K ? Y(charSequence, zV) : zV;
    }

    private void g(float f10) {
        float f11;
        T(f10);
        if (!this.f9880c) {
            this.f9918v = Z(this.f9914t, this.f9916u, f10, this.W);
            this.f9920w = Z(this.f9910r, this.f9912s, f10, this.W);
            I0(f10);
            f11 = f10;
        } else if (f10 < this.f9884e) {
            this.f9918v = this.f9914t;
            this.f9920w = this.f9910r;
            I0(0.0f);
            f11 = 0.0f;
        } else {
            this.f9918v = this.f9916u;
            this.f9920w = this.f9912s - Math.max(0, this.f9886f);
            I0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = l5.a.f15475b;
        l0(1.0f - Z(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        y0(Z(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f9906p != this.f9904o) {
            this.U.setColor(a(y(), w(), f11));
        } else {
            this.U.setColor(w());
        }
        float f12 = this.f9889g0;
        float f13 = this.f9891h0;
        if (f12 != f13) {
            this.U.setLetterSpacing(Z(f13, f12, f10, timeInterpolator));
        } else {
            this.U.setLetterSpacing(f12);
        }
        this.N = Z(this.f9881c0, this.Y, f10, null);
        this.O = Z(this.f9883d0, this.Z, f10, null);
        this.P = Z(this.f9885e0, this.f9877a0, f10, null);
        int iA = a(x(this.f9887f0), x(this.f9879b0), f10);
        this.Q = iA;
        this.U.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.f9880c) {
            this.U.setAlpha((int) (d(f10) * this.U.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, o5.a.a(this.Q, textPaint.getAlpha()));
            }
        }
        this.f9876a.postInvalidateOnAnimation();
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        Typeface typeface;
        float f11;
        float f12;
        if (this.H == null) {
            return;
        }
        float fWidth = this.f9890h.width();
        float fWidth2 = this.f9888g.width();
        if (U(f10, 1.0f)) {
            f11 = U0() ? this.f9902n : this.f9900m;
            f12 = U0() ? this.f9889g0 : this.f9891h0;
            this.L = U0() ? 1.0f : Z(this.f9900m, this.f9902n, f10, this.X) / this.f9900m;
            if (!U0()) {
                fWidth = fWidth2;
            }
            typeface = this.f9922x;
            fWidth2 = fWidth;
        } else {
            float f13 = this.f9900m;
            float f14 = this.f9891h0;
            typeface = this.A;
            if (U(f10, 0.0f)) {
                this.L = 1.0f;
            } else {
                this.L = Z(this.f9900m, this.f9902n, f10, this.X) / this.f9900m;
            }
            float f15 = this.f9902n / this.f9900m;
            float f16 = fWidth2 * f15;
            if (!z10 && !this.f9880c && f16 > fWidth && U0()) {
                fWidth2 = Math.min(fWidth / f15, fWidth2);
            }
            f11 = f13;
            f12 = f14;
        }
        int i10 = f10 < 0.5f ? this.f9905o0 : this.f9907p0;
        boolean z11 = false;
        if (fWidth2 > 0.0f) {
            boolean z12 = this.M != f11;
            boolean z13 = this.f9893i0 != f12;
            boolean z14 = this.D != typeface;
            StaticLayout staticLayout = this.f9895j0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || (this.R != i10) || this.T;
            this.M = f11;
            this.f9893i0 = f12;
            this.D = typeface;
            this.T = false;
            this.R = i10;
            this.U.setLinearText(this.L != 1.0f);
            z11 = z15;
        }
        if (this.I == null || z11) {
            this.U.setTextSize(this.M);
            this.U.setTypeface(this.D);
            this.U.setLetterSpacing(this.f9893i0);
            this.J = f(this.H);
            StaticLayout staticLayoutJ = j(T0() ? i10 : 1, this.U, this.H, fWidth2 * (U0() ? 1.0f : this.L), this.J);
            this.f9895j0 = staticLayoutJ;
            this.I = staticLayoutJ.getText();
        }
    }

    private StaticLayout j(int i10, TextPaint textPaint, CharSequence charSequence, float f10, boolean z10) {
        StaticLayout staticLayoutA;
        try {
            staticLayoutA = StaticLayoutBuilderCompat.b(charSequence, textPaint, (int) f10).d(this.G).g(z10).c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : N()).f(false).i(i10).h(this.f9909q0, this.f9911r0).e(this.f9913s0).j(this.f9915t0).a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e10) {
            e10.getCause().getMessage();
            staticLayoutA = null;
        }
        return (StaticLayout) p0.g.g(staticLayoutA);
    }

    private void l(Canvas canvas, float f10, float f11) {
        int alpha = this.U.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f9880c) {
            this.U.setAlpha((int) (this.f9901m0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, o5.a.a(this.Q, textPaint.getAlpha()));
            }
            this.f9895j0.draw(canvas);
        }
        if (!this.f9880c) {
            this.U.setAlpha((int) (this.f9899l0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.U;
            textPaint2.setShadowLayer(this.N, this.O, this.P, o5.a.a(this.Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f9895j0.getLineBaseline(0);
        CharSequence charSequence = this.f9903n0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.U);
        if (i10 >= 31) {
            this.U.setShadowLayer(this.N, this.O, this.P, this.Q);
        }
        if (this.f9880c) {
            return;
        }
        String strTrim = this.f9903n0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.U.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f9895j0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.U);
    }

    private void l0(float f10) {
        this.f9899l0 = f10;
        this.f9876a.postInvalidateOnAnimation();
    }

    private boolean q0(Typeface typeface) {
        u5.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f9924z == typeface) {
            return false;
        }
        this.f9924z = typeface;
        Typeface typefaceB = u5.j.b(this.f9876a.getContext().getResources().getConfiguration(), typeface);
        this.f9923y = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f9924z;
        }
        this.f9922x = typefaceB;
        return true;
    }

    private float s(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f9897k0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.J ? this.f9890h.left : this.f9890h.right - this.f9897k0;
        }
        return this.J ? this.f9890h.right - this.f9897k0 : this.f9890h.left;
    }

    private float t(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f9897k0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.J ? rectF.left + this.f9897k0 : this.f9890h.right;
        }
        return this.J ? this.f9890h.right : rectF.left + this.f9897k0;
    }

    private int x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int y() {
        return x(this.f9904o);
    }

    private void y0(float f10) {
        this.f9901m0 = f10;
        this.f9876a.postInvalidateOnAnimation();
    }

    public int A() {
        return this.f9905o0;
    }

    public void A0(int i10) {
        if (this.f9896k != i10) {
            this.f9896k = i10;
            c0();
        }
    }

    public float B() {
        R(this.V);
        return (-this.V.ascent()) + this.V.descent();
    }

    public void B0(float f10) {
        if (this.f9900m != f10) {
            this.f9900m = f10;
            c0();
        }
    }

    public int C() {
        return this.f9896k;
    }

    public void C0(Typeface typeface) {
        if (D0(typeface)) {
            c0();
        }
    }

    public float D() {
        int i10 = this.f9919v0;
        return i10 != -1 ? i10 : E();
    }

    public float E() {
        R(this.V);
        return -this.V.ascent();
    }

    public void E0(float f10) {
        float fA = j0.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f9878b) {
            this.f9878b = fA;
            c();
        }
    }

    public float F() {
        return this.f9900m;
    }

    public void F0(boolean z10) {
        this.f9880c = z10;
    }

    public Typeface G() {
        Typeface typeface = this.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void G0(float f10) {
        this.f9882d = f10;
        this.f9884e = e();
    }

    public float H() {
        return this.f9878b;
    }

    public void H0(int i10) {
        this.f9913s0 = i10;
    }

    public float I() {
        return this.f9884e;
    }

    public int J() {
        return this.f9913s0;
    }

    public void J0(float f10) {
        this.f9909q0 = f10;
    }

    public int K() {
        StaticLayout staticLayout = this.f9895j0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public void K0(float f10) {
        this.f9911r0 = f10;
    }

    public float L() {
        return this.f9895j0.getSpacingAdd();
    }

    public void L0(TimeInterpolator timeInterpolator) {
        this.W = timeInterpolator;
        c0();
    }

    public float M() {
        return this.f9895j0.getSpacingMultiplier();
    }

    public void M0(boolean z10) {
        this.K = z10;
    }

    public final boolean N0(int[] iArr) {
        this.S = iArr;
        if (!X()) {
            return false;
        }
        c0();
        return true;
    }

    public TimeInterpolator O() {
        return this.W;
    }

    public void O0(v vVar) {
        if (this.f9915t0 != vVar) {
            this.f9915t0 = vVar;
            d0(true);
        }
    }

    public CharSequence P() {
        return this.H;
    }

    public void P0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.H, charSequence)) {
            this.H = charSequence;
            this.I = null;
            c0();
        }
    }

    public void Q0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        c0();
    }

    public void R0(TextUtils.TruncateAt truncateAt) {
        this.G = truncateAt;
        c0();
    }

    public TextUtils.TruncateAt S() {
        return this.G;
    }

    public void S0(Typeface typeface) {
        boolean zQ0 = q0(typeface);
        boolean zD0 = D0(typeface);
        if (zQ0 || zD0) {
            c0();
        }
    }

    public void V0(int i10) {
        Q(this.V);
        float f10 = i10;
        this.f9917u0 = j(this.f9907p0, this.V, this.H, f10 * (this.f9902n / this.f9900m), this.J).getHeight();
        R(this.V);
        this.f9919v0 = j(this.f9905o0, this.V, this.H, f10, this.J).getHeight();
    }

    public boolean W() {
        return this.K;
    }

    public final boolean X() {
        ColorStateList colorStateList = this.f9906p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f9904o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void a0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f9924z;
            if (typeface != null) {
                this.f9923y = u5.j.b(configuration, typeface);
            }
            Typeface typeface2 = this.C;
            if (typeface2 != null) {
                this.B = u5.j.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f9923y;
            if (typeface3 == null) {
                typeface3 = this.f9924z;
            }
            this.f9922x = typeface3;
            Typeface typeface4 = this.B;
            if (typeface4 == null) {
                typeface4 = this.C;
            }
            this.A = typeface4;
            d0(true);
        }
    }

    public void c0() {
        d0(false);
    }

    public void d0(boolean z10) {
        if ((this.f9876a.getHeight() <= 0 || this.f9876a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void f0(ColorStateList colorStateList) {
        if (this.f9906p == colorStateList && this.f9904o == colorStateList) {
            return;
        }
        this.f9906p = colorStateList;
        this.f9904o = colorStateList;
        c0();
    }

    public void g0(int i10, int i11, int i12, int i13) {
        if (e0(this.f9890h, i10, i11, i12, i13)) {
            return;
        }
        this.f9890h.set(i10, i11, i12, i13);
        this.T = true;
    }

    public void h0(Rect rect) {
        g0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void i0(int i10, int i11, int i12, int i13) {
        if (this.f9892i == null) {
            this.f9892i = new Rect(i10, i11, i12, i13);
            this.T = true;
        }
        if (e0(this.f9892i, i10, i11, i12, i13)) {
            return;
        }
        this.f9892i.set(i10, i11, i12, i13);
        this.T = true;
    }

    public void j0(int i10) {
        if (i10 != this.f9907p0) {
            this.f9907p0 = i10;
            c0();
        }
    }

    public void k(Canvas canvas) {
        int iSave = canvas.save();
        if (this.I == null || this.f9894j.width() <= 0.0f || this.f9894j.height() <= 0.0f) {
            return;
        }
        this.U.setTextSize(this.M);
        float f10 = this.f9918v;
        float f11 = this.f9920w;
        float f12 = this.L;
        if (f12 != 1.0f && !this.f9880c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (T0() && U0() && (!this.f9880c || this.f9878b > this.f9884e)) {
            l(canvas, this.f9918v - this.f9895j0.getLineStart(0), f11);
        } else {
            canvas.translate(f10, f11);
            this.f9895j0.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void k0(int i10) {
        u5.d dVar = new u5.d(this.f9876a.getContext(), i10);
        if (dVar.j() != null) {
            this.f9906p = dVar.j();
        }
        if (dVar.k() != 0.0f) {
            this.f9902n = dVar.k();
        }
        ColorStateList colorStateList = dVar.f17618c;
        if (colorStateList != null) {
            this.f9879b0 = colorStateList;
        }
        this.Z = dVar.f17624i;
        this.f9877a0 = dVar.f17625j;
        this.Y = dVar.f17626k;
        this.f9889g0 = dVar.f17628m;
        u5.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        this.F = new u5.a(new a(), dVar.e());
        dVar.h(this.f9876a.getContext(), this.F);
        c0();
    }

    public float m() {
        Q(this.V);
        return (-this.V.ascent()) + this.V.descent();
    }

    public void m0(ColorStateList colorStateList) {
        if (this.f9906p != colorStateList) {
            this.f9906p = colorStateList;
            c0();
        }
    }

    public float n() {
        Q(this.V);
        return -this.V.ascent();
    }

    public void n0(int i10) {
        if (this.f9898l != i10) {
            this.f9898l = i10;
            c0();
        }
    }

    public void o(RectF rectF, int i10, int i11) {
        this.J = f(this.H);
        rectF.left = Math.max(s(i10, i11), this.f9890h.left);
        rectF.top = this.f9890h.top;
        rectF.right = Math.min(t(rectF, i10, i11), this.f9890h.right);
        rectF.bottom = this.f9890h.top + r();
        if (this.f9895j0 == null || U0()) {
            return;
        }
        StaticLayout staticLayout = this.f9895j0;
        float lineWidth = staticLayout.getLineWidth(staticLayout.getLineCount() - 1) * (this.f9902n / this.f9900m);
        if (this.J) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    public void o0(float f10) {
        if (this.f9902n != f10) {
            this.f9902n = f10;
            c0();
        }
    }

    public ColorStateList p() {
        return this.f9906p;
    }

    public void p0(Typeface typeface) {
        if (q0(typeface)) {
            c0();
        }
    }

    public int q() {
        return this.f9898l;
    }

    public float r() {
        int i10 = this.f9917u0;
        return i10 != -1 ? i10 : n();
    }

    public void r0(int i10) {
        this.f9886f = i10;
    }

    public void s0(int i10, int i11, int i12, int i13) {
        t0(i10, i11, i12, i13, true);
    }

    public void t0(int i10, int i11, int i12, int i13, boolean z10) {
        if (e0(this.f9888g, i10, i11, i12, i13) && z10 == this.f9921w0) {
            return;
        }
        this.f9888g.set(i10, i11, i12, i13);
        this.T = true;
        this.f9921w0 = z10;
    }

    public float u() {
        return this.f9902n;
    }

    public void u0(Rect rect) {
        s0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public Typeface v() {
        Typeface typeface = this.f9922x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void v0(float f10) {
        if (this.f9891h0 != f10) {
            this.f9891h0 = f10;
            c0();
        }
    }

    public int w() {
        return x(this.f9906p);
    }

    public void w0(int i10) {
        if (i10 != this.f9905o0) {
            this.f9905o0 = i10;
            c0();
        }
    }

    public void x0(int i10) {
        u5.d dVar = new u5.d(this.f9876a.getContext(), i10);
        if (dVar.j() != null) {
            this.f9904o = dVar.j();
        }
        if (dVar.k() != 0.0f) {
            this.f9900m = dVar.k();
        }
        ColorStateList colorStateList = dVar.f17618c;
        if (colorStateList != null) {
            this.f9887f0 = colorStateList;
        }
        this.f9883d0 = dVar.f17624i;
        this.f9885e0 = dVar.f17625j;
        this.f9881c0 = dVar.f17626k;
        this.f9891h0 = dVar.f17628m;
        u5.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new u5.a(new C0130b(), dVar.e());
        dVar.h(this.f9876a.getContext(), this.E);
        c0();
    }

    public int z() {
        return this.f9908q;
    }

    public void z0(ColorStateList colorStateList) {
        if (this.f9904o != colorStateList) {
            this.f9904o = colorStateList;
            c0();
        }
    }
}
