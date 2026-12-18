package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class h extends x5.i {
    b M;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // x5.i
        protected void y(Canvas canvas) {
            if (this.M.f10491x.isEmpty()) {
                super.y(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.M.f10491x);
            super.y(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h F0(b bVar) {
        return new c(bVar);
    }

    static h G0(x5.o oVar) {
        if (oVar == null) {
            oVar = new x5.o();
        }
        return F0(new b(oVar, new RectF()));
    }

    boolean H0() {
        return !this.M.f10491x.isEmpty();
    }

    void I0() {
        J0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void J0(float f10, float f11, float f12, float f13) {
        if (f10 == this.M.f10491x.left && f11 == this.M.f10491x.top && f12 == this.M.f10491x.right && f13 == this.M.f10491x.bottom) {
            return;
        }
        this.M.f10491x.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void K0(RectF rectF) {
        J0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // x5.i, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.M = new b(this.M);
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends x5.i.c {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final RectF f10491x;

        @Override // x5.i.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVarF0 = h.F0(this);
            hVarF0.invalidateSelf();
            return hVarF0;
        }

        private b(x5.o oVar, RectF rectF) {
            super(oVar, null);
            this.f10491x = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f10491x = bVar.f10491x;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.M = bVar;
    }
}
