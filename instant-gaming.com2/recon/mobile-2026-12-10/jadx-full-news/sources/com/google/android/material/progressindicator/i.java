package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends j {
    private static final f1.i G = new a("indicatorLevel");
    private boolean A;
    private final ValueAnimator B;
    private ValueAnimator C;
    private TimeInterpolator D;
    private TimeInterpolator E;
    private TimeInterpolator F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private k f10142v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final f1.l f10143w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f1.k f10144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final k.a f10145y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f10146z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends f1.i {
        a(String str) {
            super(str);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(i iVar) {
            return iVar.E() * 10000.0f;
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(i iVar, float f10) {
            iVar.K(f10 / 10000.0f);
            iVar.G((int) f10);
        }
    }

    i(Context context, final b bVar, k kVar) {
        super(context, bVar);
        this.A = false;
        I(kVar);
        k.a aVar = new k.a();
        this.f10145y = aVar;
        aVar.f10178h = true;
        f1.l lVar = new f1.l();
        this.f10143w = lVar;
        lVar.f(1.0f);
        lVar.h(50.0f);
        f1.k kVar2 = new f1.k(this, G);
        this.f10144x = kVar2;
        kVar2.s(lVar);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.B = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.progressindicator.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                i.v(this.f10139a, bVar, valueAnimator2);
            }
        });
        if (bVar.b(true) && bVar.f10090m != 0) {
            valueAnimator.start();
        }
        p(1.0f);
    }

    static i A(Context context, f fVar, c cVar) {
        return new i(context, fVar, cVar);
    }

    static i B(Context context, q qVar, n nVar) {
        return new i(context, qVar, nVar);
    }

    private float C(int i10) {
        float f10 = i10;
        return (f10 < 1000.0f || f10 > 9000.0f) ? 0.0f : 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float E() {
        return this.f10145y.f10172b;
    }

    private void F() {
        if (this.C != null) {
            return;
        }
        Context context = this.f10148a;
        int i10 = k5.c.f14359g0;
        TimeInterpolator timeInterpolator = l5.a.f15474a;
        this.E = t5.k.g(context, i10, timeInterpolator);
        this.F = t5.k.g(this.f10148a, k5.c.f14349b0, timeInterpolator);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.C = valueAnimator;
        valueAnimator.setDuration(500L);
        this.C.setFloatValues(0.0f, 1.0f);
        this.C.setInterpolator(null);
        this.C.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.progressindicator.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                i iVar = this.f10141a;
                iVar.f10145y.f10175e = iVar.D.getInterpolation(iVar.C.getAnimatedFraction());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i10) {
        if (this.f10149c.b(true)) {
            F();
            float fC = C(i10);
            if (fC == this.f10146z) {
                if (this.C.isRunning()) {
                    return;
                }
                H(fC);
                return;
            }
            if (this.C.isRunning()) {
                this.C.cancel();
            }
            this.f10146z = fC;
            if (fC == 1.0f) {
                this.D = this.E;
                this.C.start();
            } else {
                this.D = this.F;
                this.C.reverse();
            }
        }
    }

    private void H(float f10) {
        this.f10145y.f10175e = f10;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f10) {
        this.f10145y.f10172b = f10;
        invalidateSelf();
    }

    public static /* synthetic */ void v(i iVar, b bVar, ValueAnimator valueAnimator) {
        iVar.getClass();
        if (bVar.b(true) && bVar.f10090m != 0 && iVar.isVisible()) {
            iVar.invalidateSelf();
        }
    }

    k D() {
        return this.f10142v;
    }

    void I(k kVar) {
        this.f10142v = kVar;
    }

    void J(boolean z10) {
        if (z10 && !this.B.isRunning()) {
            this.B.start();
        } else {
            if (z10 || !this.B.isRunning()) {
                return;
            }
            this.B.cancel();
        }
    }

    void L(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f10163t)) {
            canvas.save();
            this.f10142v.h(canvas, getBounds(), h(), m(), l());
            this.f10145y.f10176f = i();
            this.f10161r.setStyle(Paint.Style.FILL);
            this.f10161r.setAntiAlias(true);
            k.a aVar = this.f10145y;
            b bVar = this.f10149c;
            aVar.f10173c = bVar.f10082e[0];
            int iA = bVar.f10086i;
            if (iA > 0) {
                if (!(this.f10142v instanceof n)) {
                    iA = (int) ((iA * j0.a.a(E(), 0.0f, 0.01f)) / 0.01f);
                }
                this.f10142v.d(canvas, this.f10161r, E(), 1.0f, this.f10149c.f10083f, getAlpha(), iA);
            } else {
                this.f10142v.d(canvas, this.f10161r, 0.0f, 1.0f, bVar.f10083f, getAlpha(), 0);
            }
            this.f10142v.c(canvas, this.f10161r, this.f10145y, getAlpha());
            this.f10142v.b(canvas, this.f10161r, this.f10149c.f10082e[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10142v.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10142v.f();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f10144x.t();
        K(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ void o(androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        float fC = C(i10);
        if (!this.A) {
            this.f10144x.j(E() * 10000.0f);
            this.f10144x.o(i10);
            return true;
        }
        this.f10144x.t();
        K(i10 / 10000.0f);
        H(fC);
        return true;
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean s(boolean z10, boolean z11, boolean z12) {
        return super.s(z10, z11, z12);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.j
    boolean t(boolean z10, boolean z11, boolean z12) {
        boolean zT = super.t(z10, z11, z12);
        float fA = this.f10150e.a(this.f10148a.getContentResolver());
        if (fA == 0.0f) {
            this.A = true;
            return zT;
        }
        this.A = false;
        this.f10143w.h(50.0f / fA);
        return zT;
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean u(androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }
}
