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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f9788b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f9794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9799m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private o f9801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f9802p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9787a = p.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f9789c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f9790d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f9791e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f9792f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f9793g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9800n = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        this.f9801o = oVar;
        Paint paint = new Paint(1);
        this.f9788b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        Rect rect = this.f9790d;
        copyBounds(rect);
        float fHeight = this.f9794h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{g0.a.g(this.f9795i, this.f9799m), g0.a.g(this.f9796j, this.f9799m), g0.a.g(g0.a.k(this.f9796j, 0), this.f9799m), g0.a.g(g0.a.k(this.f9798l, 0), this.f9799m), g0.a.g(this.f9798l, this.f9799m), g0.a.g(this.f9797k, this.f9799m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f9792f.set(getBounds());
        return this.f9792f;
    }

    void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f9799m = colorStateList.getColorForState(getState(), this.f9799m);
        }
        this.f9802p = colorStateList;
        this.f9800n = true;
        invalidateSelf();
    }

    public void d(float f10) {
        if (this.f9794h != f10) {
            this.f9794h = f10;
            this.f9788b.setStrokeWidth(f10 * 1.3333f);
            this.f9800n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f9800n) {
            this.f9788b.setShader(a());
            this.f9800n = false;
        }
        float strokeWidth = this.f9788b.getStrokeWidth() / 2.0f;
        copyBounds(this.f9790d);
        this.f9791e.set(this.f9790d);
        float fMin = Math.min(this.f9801o.r().a(b()), this.f9791e.width() / 2.0f);
        if (this.f9801o.v(b())) {
            this.f9791e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f9791e, fMin, fMin, this.f9788b);
        }
    }

    void e(int i10, int i11, int i12, int i13) {
        this.f9795i = i10;
        this.f9796j = i11;
        this.f9797k = i12;
        this.f9798l = i13;
    }

    public void f(o oVar) {
        this.f9801o = oVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9793g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f9794h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f9801o.v(b())) {
            outline.setRoundRect(getBounds(), this.f9801o.r().a(b()));
        } else {
            copyBounds(this.f9790d);
            this.f9791e.set(this.f9790d);
            this.f9787a.d(this.f9801o, 1.0f, this.f9791e, this.f9789c);
            com.google.android.material.drawable.d.l(outline, this.f9789c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f9801o.v(b())) {
            return true;
        }
        int iRound = Math.round(this.f9794h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f9802p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f9800n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f9802p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f9799m)) != this.f9799m) {
            this.f9800n = true;
            this.f9799m = colorForState;
        }
        if (this.f9800n) {
            invalidateSelf();
        }
        return this.f9800n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9788b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9788b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
