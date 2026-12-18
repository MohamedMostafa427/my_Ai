package a6;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import k5.c;
import k5.e;
import k5.l;
import k5.m;
import u5.d;
import x5.g;
import x5.h;
import x5.i;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a extends i implements w.b {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final int f303e0 = l.W;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final int f304f0 = c.E0;
    private CharSequence M;
    private final Context N;
    private final Paint.FontMetrics O;
    private final w P;
    private final View.OnLayoutChangeListener Q;
    private final Rect R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private int X;
    private int Y;
    private float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f305a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f306b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f307c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f308d0;

    /* JADX INFO: renamed from: a6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class ViewOnLayoutChangeListenerC0013a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0013a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            a.this.T0(view);
        }
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.O = new Paint.FontMetrics();
        w wVar = new w(this);
        this.P = wVar;
        this.Q = new ViewOnLayoutChangeListenerC0013a();
        this.R = new Rect();
        this.Z = 1.0f;
        this.f305a0 = 1.0f;
        this.f306b0 = 0.5f;
        this.f307c0 = 0.5f;
        this.f308d0 = 1.0f;
        this.N = context;
        wVar.g().density = context.getResources().getDisplayMetrics().density;
        wVar.g().setTextAlign(Paint.Align.CENTER);
    }

    private float F0() {
        int i10;
        if (((this.R.right - getBounds().right) - this.Y) - this.V < 0) {
            i10 = ((this.R.right - getBounds().right) - this.Y) - this.V;
        } else {
            if (((this.R.left - getBounds().left) - this.Y) + this.V <= 0) {
                return 0.0f;
            }
            i10 = ((this.R.left - getBounds().left) - this.Y) + this.V;
        }
        return i10;
    }

    private float G0() {
        this.P.g().getFontMetrics(this.O);
        Paint.FontMetrics fontMetrics = this.O;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float H0(Rect rect) {
        return rect.centerY() - G0();
    }

    public static a I0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.N0(attributeSet, i10, i11);
        return aVar;
    }

    private g J0() {
        float f10 = -F0();
        float fWidth = (float) ((((double) getBounds().width()) - (((double) this.X) * Math.sqrt(2.0d))) / 2.0d);
        return new x5.l(new h(this.X), Math.min(Math.max(f10, -fWidth), fWidth));
    }

    private void L0(Canvas canvas) {
        if (this.M == null) {
            return;
        }
        Rect bounds = getBounds();
        int iH0 = (int) H0(bounds);
        if (this.P.e() != null) {
            this.P.g().drawableState = getState();
            this.P.n(this.N);
            this.P.g().setAlpha((int) (this.f308d0 * 255.0f));
        }
        CharSequence charSequence = this.M;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iH0, this.P.g());
    }

    private float M0() {
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.P.h(charSequence.toString());
    }

    private void N0(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = z.i(this.N, attributeSet, m.bd, i10, i11, new int[0]);
        this.X = this.N.getResources().getDimensionPixelSize(e.f14456i1);
        boolean z10 = typedArrayI.getBoolean(m.kd, true);
        this.W = z10;
        if (z10) {
            setShapeAppearanceModel(M().w().s(J0()).m());
        } else {
            this.X = 0;
        }
        R0(typedArrayI.getText(m.id));
        d dVarH = u5.c.h(this.N, typedArrayI, m.cd);
        if (dVarH != null) {
            int i12 = m.dd;
            if (typedArrayI.hasValue(i12)) {
                dVarH.n(u5.c.a(this.N, typedArrayI, i12));
            }
        }
        S0(dVarH);
        k0(ColorStateList.valueOf(typedArrayI.getColor(m.jd, o5.a.i(g0.a.k(o5.a.c(this.N, R.attr.colorBackground, a.class.getCanonicalName()), 229), g0.a.k(o5.a.c(this.N, c.f14383k, a.class.getCanonicalName()), 153)))));
        w0(ColorStateList.valueOf(o5.a.c(this.N, c.f14391o, a.class.getCanonicalName())));
        this.S = typedArrayI.getDimensionPixelSize(m.ed, 0);
        this.T = typedArrayI.getDimensionPixelSize(m.gd, 0);
        this.U = typedArrayI.getDimensionPixelSize(m.hd, 0);
        this.V = typedArrayI.getDimensionPixelSize(m.fd, 0);
        typedArrayI.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.Y = iArr[0];
        view.getWindowVisibleDisplayFrame(this.R);
    }

    public void K0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.Q);
    }

    public void O0(float f10, float f11) {
        this.f306b0 = f10;
        this.f307c0 = f11;
        invalidateSelf();
    }

    public void P0(View view) {
        if (view == null) {
            return;
        }
        T0(view);
        view.addOnLayoutChangeListener(this.Q);
    }

    public void Q0(float f10) {
        this.Z = f10;
        this.f305a0 = f10;
        this.f308d0 = l5.a.b(0.0f, 1.0f, 0.19f, 1.0f, f10);
        invalidateSelf();
    }

    public void R0(CharSequence charSequence) {
        if (TextUtils.equals(this.M, charSequence)) {
            return;
        }
        this.M = charSequence;
        this.P.m(true);
        invalidateSelf();
    }

    public void S0(d dVar) {
        this.P.k(dVar, this.N);
    }

    @Override // com.google.android.material.internal.w.b
    public void a() {
        invalidateSelf();
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fF0 = F0();
        float f10 = (float) (-((((double) this.X) * Math.sqrt(2.0d)) - ((double) this.X)));
        canvas.scale(this.Z, this.f305a0, getBounds().left + (getBounds().width() * this.f306b0), getBounds().top + (getBounds().height() * this.f307c0));
        canvas.translate(fF0, f10);
        super.draw(canvas);
        L0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.P.g().getTextSize(), this.U);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.S * 2) + M0(), this.T);
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.W) {
            setShapeAppearanceModel(M().w().s(J0()).m());
        }
    }

    @Override // x5.i, android.graphics.drawable.Drawable, com.google.android.material.internal.w.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
