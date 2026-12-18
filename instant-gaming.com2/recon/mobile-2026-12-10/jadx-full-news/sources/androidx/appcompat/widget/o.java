package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class o extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1267i;

    o(SeekBar seekBar) {
        super(seekBar);
        this.f1264f = null;
        this.f1265g = null;
        this.f1266h = false;
        this.f1267i = false;
        this.f1262d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1263e;
        if (drawable != null) {
            if (this.f1266h || this.f1267i) {
                Drawable drawableR = h0.a.r(drawable.mutate());
                this.f1263e = drawableR;
                if (this.f1266h) {
                    h0.a.o(drawableR, this.f1264f);
                }
                if (this.f1267i) {
                    h0.a.p(this.f1263e, this.f1265g);
                }
                if (this.f1263e.isStateful()) {
                    this.f1263e.setState(this.f1262d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.m
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1262d.getContext();
        int[] iArr = j.j.V;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1262d;
        y0.h0(seekBar, seekBar.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        Drawable drawableH = o0VarV.h(j.j.W);
        if (drawableH != null) {
            this.f1262d.setThumb(drawableH);
        }
        j(o0VarV.g(j.j.X));
        int i11 = j.j.Z;
        if (o0VarV.s(i11)) {
            this.f1265g = a0.e(o0VarV.k(i11, -1), this.f1265g);
            this.f1267i = true;
        }
        int i12 = j.j.Y;
        if (o0VarV.s(i12)) {
            this.f1264f = o0VarV.c(i12);
            this.f1266h = true;
        }
        o0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1263e != null) {
            int max = this.f1262d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1263e.getIntrinsicWidth();
                int intrinsicHeight = this.f1263e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1263e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1262d.getWidth() - this.f1262d.getPaddingLeft()) - this.f1262d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1262d.getPaddingLeft(), this.f1262d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1263e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1263e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1262d.getDrawableState())) {
            this.f1262d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1263e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1263e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1263e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1262d);
            h0.a.m(drawable, this.f1262d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1262d.getDrawableState());
            }
            f();
        }
        this.f1262d.invalidate();
    }
}
