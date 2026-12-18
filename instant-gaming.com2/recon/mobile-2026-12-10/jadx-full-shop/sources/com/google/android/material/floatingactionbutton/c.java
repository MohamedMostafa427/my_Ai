package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import x5.o;
import x5.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f9802b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f9808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9813m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o f9815o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f9816p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9801a = p.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f9803c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f9804d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f9805e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f9806f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f9807g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9814n = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return c.this;
        }
    }

    c(o oVar) {
        this.f9815o = oVar;
        Paint paint = new Paint(1);
        this.f9802b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        Rect rect = this.f9804d;
        copyBounds(rect);
        float fHeight = this.f9808h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{g0.a.g(this.f9809i, this.f9813m), g0.a.g(this.f9810j, this.f9813m), g0.a.g(g0.a.k(this.f9810j, 0), this.f9813m), g0.a.g(g0.a.k(this.f9812l, 0), this.f9813m), g0.a.g(this.f9812l, this.f9813m), g0.a.g(this.f9811k, this.f9813m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f9806f.set(getBounds());
        return this.f9806f;
    }

    void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f9813m = colorStateList.getColorForState(getState(), this.f9813m);
        }
        this.f9816p = colorStateList;
        this.f9814n = true;
        invalidateSelf();
    }

    public void d(float f10) {
        if (this.f9808h != f10) {
            this.f9808h = f10;
            this.f9802b.setStrokeWidth(f10 * 1.3333f);
            this.f9814n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f9814n) {
            this.f9802b.setShader(a());
            this.f9814n = false;
        }
        float strokeWidth = this.f9802b.getStrokeWidth() / 2.0f;
        copyBounds(this.f9804d);
        this.f9805e.set(this.f9804d);
        float fMin = Math.min(this.f9815o.r().a(b()), this.f9805e.width() / 2.0f);
        if (this.f9815o.v(b())) {
            this.f9805e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f9805e, fMin, fMin, this.f9802b);
        }
    }

    void e(int i10, int i11, int i12, int i13) {
        this.f9809i = i10;
        this.f9810j = i11;
        this.f9811k = i12;
        this.f9812l = i13;
    }

    public void f(o oVar) {
        this.f9815o = oVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9807g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f9808h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f9815o.v(b())) {
            outline.setRoundRect(getBounds(), this.f9815o.r().a(b()));
        } else {
            copyBounds(this.f9804d);
            this.f9805e.set(this.f9804d);
            this.f9801a.d(this.f9815o, 1.0f, this.f9805e, this.f9803c);
            com.google.android.material.drawable.d.l(outline, this.f9803c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f9815o.v(b())) {
            return true;
        }
        int iRound = Math.round(this.f9808h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f9816p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f9814n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f9816p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f9813m)) != this.f9813m) {
            this.f9814n = true;
            this.f9813m = colorForState;
        }
        if (this.f9814n) {
            invalidateSelf();
        }
        return this.f9814n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9802b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9802b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
