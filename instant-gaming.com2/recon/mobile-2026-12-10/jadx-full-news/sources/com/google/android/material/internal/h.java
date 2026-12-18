package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f9953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f9954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f9955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9956d;

    public h(Drawable drawable, Drawable drawable2) {
        Drawable drawableMutate = drawable != null ? drawable.getConstantState().newDrawable().mutate() : new b();
        this.f9953a = drawableMutate;
        Drawable drawableMutate2 = drawable2 != null ? drawable2.getConstantState().newDrawable().mutate() : new b();
        this.f9954b = drawableMutate2;
        int iF = drawable != null ? h0.a.f(drawable) : 3;
        int iF2 = drawable2 != null ? h0.a.f(drawable2) : 3;
        h0.a.m(drawableMutate, iF);
        h0.a.m(drawableMutate2, iF2);
        drawableMutate2.setAlpha(0);
        this.f9955c = new float[2];
    }

    public void a(float f10) {
        if (this.f9956d != f10) {
            this.f9956d = f10;
            j.a(f10, this.f9955c);
            this.f9953a.setAlpha((int) (this.f9955c[0] * 255.0f));
            this.f9954b.setAlpha((int) (this.f9955c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f9953a.draw(canvas);
        this.f9954b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f9953a.getIntrinsicHeight(), this.f9954b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f9953a.getIntrinsicWidth(), this.f9954b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f9953a.getMinimumHeight(), this.f9954b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f9953a.getMinimumWidth(), this.f9954b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f9953a.isStateful() || this.f9954b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f9956d <= 0.5f) {
            this.f9953a.setAlpha(i10);
            this.f9954b.setAlpha(0);
        } else {
            this.f9953a.setAlpha(0);
            this.f9954b.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f9953a.setBounds(i10, i11, i12, i13);
        this.f9954b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9953a.setColorFilter(colorFilter);
        this.f9954b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f9953a.setState(iArr) || this.f9954b.setState(iArr);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b extends Drawable {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
