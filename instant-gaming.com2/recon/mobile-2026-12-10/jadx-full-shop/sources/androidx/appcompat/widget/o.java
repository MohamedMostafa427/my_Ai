package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class o extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1262i;

    o(SeekBar seekBar) {
        super(seekBar);
        this.f1259f = null;
        this.f1260g = null;
        this.f1261h = false;
        this.f1262i = false;
        this.f1257d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1258e;
        if (drawable != null) {
            if (this.f1261h || this.f1262i) {
                Drawable drawableR = h0.a.r(drawable.mutate());
                this.f1258e = drawableR;
                if (this.f1261h) {
                    h0.a.o(drawableR, this.f1259f);
                }
                if (this.f1262i) {
                    h0.a.p(this.f1258e, this.f1260g);
                }
                if (this.f1258e.isStateful()) {
                    this.f1258e.setState(this.f1257d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.m
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1257d.getContext();
        int[] iArr = j.j.V;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1257d;
        y0.h0(seekBar, seekBar.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        Drawable drawableH = o0VarV.h(j.j.W);
        if (drawableH != null) {
            this.f1257d.setThumb(drawableH);
        }
        j(o0VarV.g(j.j.X));
        int i11 = j.j.Z;
        if (o0VarV.s(i11)) {
            this.f1260g = a0.e(o0VarV.k(i11, -1), this.f1260g);
            this.f1262i = true;
        }
        int i12 = j.j.Y;
        if (o0VarV.s(i12)) {
            this.f1259f = o0VarV.c(i12);
            this.f1261h = true;
        }
        o0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1258e != null) {
            int max = this.f1257d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1258e.getIntrinsicWidth();
                int intrinsicHeight = this.f1258e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1258e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1257d.getWidth() - this.f1257d.getPaddingLeft()) - this.f1257d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1257d.getPaddingLeft(), this.f1257d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1258e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1258e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1257d.getDrawableState())) {
            this.f1257d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1258e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1258e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1258e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1257d);
            h0.a.m(drawable, this.f1257d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1257d.getDrawableState());
            }
            f();
        }
        this.f1257d.invalidate();
    }
}
