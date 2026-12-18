package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f10104k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10105l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f10106m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property f10107n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f10108o = new C0132d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l1.b f10111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10116j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            d dVar = d.this;
            dVar.f10113g = (dVar.f10113g + 4) % d.this.f10112f.f10082e.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            d.this.a();
            d dVar = d.this;
            androidx.vectordrawable.graphics.drawable.b bVar = dVar.f10116j;
            if (bVar != null) {
                bVar.b(dVar.f10183a);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.o());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f10) {
            dVar.t(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0132d extends Property {
        C0132d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(d dVar) {
            return Float.valueOf(dVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(d dVar, Float f10) {
            dVar.u(f10.floatValue());
        }
    }

    public d(f fVar) {
        super(1);
        this.f10113g = 0;
        this.f10116j = null;
        this.f10112f = fVar;
        this.f10111e = new l1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float o() {
        return this.f10114h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f10115i;
    }

    private void q() {
        if (this.f10109c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<d, Float>) f10107n, 0.0f, 1.0f);
            this.f10109c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10112f.f10091n * 5400.0f));
            this.f10109c.setInterpolator(null);
            this.f10109c.setRepeatCount(-1);
            this.f10109c.addListener(new a());
        }
        if (this.f10110d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<d, Float>) f10108o, 0.0f, 1.0f);
            this.f10110d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10112f.f10091n * 333.0f));
            this.f10110d.setInterpolator(this.f10111e);
            this.f10110d.addListener(new b());
        }
    }

    private void r(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            float fB = b(i10, f10106m[i11], 333);
            if (fB > 0.0f && fB < 1.0f) {
                int i12 = i11 + this.f10113g;
                int[] iArr = this.f10112f.f10082e;
                int length = i12 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i13 = iArr[length];
                int i14 = iArr[length2];
                ((k.a) this.f10184b.get(0)).f10173c = l5.c.b().evaluate(this.f10111e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(float f10) {
        this.f10115i = f10;
    }

    private void v() {
        q();
        this.f10109c.setDuration((long) (this.f10112f.f10091n * 5400.0f));
        this.f10110d.setDuration((long) (this.f10112f.f10091n * 333.0f));
    }

    private void w(int i10) {
        k.a aVar = (k.a) this.f10184b.get(0);
        float f10 = this.f10114h;
        aVar.f10171a = (f10 * 1520.0f) - 20.0f;
        aVar.f10172b = f10 * 1520.0f;
        for (int i11 = 0; i11 < 4; i11++) {
            aVar.f10172b += this.f10111e.getInterpolation(b(i10, f10104k[i11], 667)) * 250.0f;
            aVar.f10171a += this.f10111e.getInterpolation(b(i10, f10105l[i11], 667)) * 250.0f;
        }
        float f11 = aVar.f10171a;
        float f12 = aVar.f10172b;
        aVar.f10171a = (f11 + ((f12 - f11) * this.f10115i)) / 360.0f;
        aVar.f10172b = f12 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f10109c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        v();
        s();
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f10116j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f10110d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f10183a.isVisible()) {
            this.f10110d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void g() {
        q();
        s();
        this.f10109c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10116j = null;
    }

    void s() {
        this.f10113g = 0;
        ((k.a) this.f10184b.get(0)).f10173c = this.f10112f.f10082e[0];
        this.f10115i = 0.0f;
    }

    void t(float f10) {
        this.f10114h = f10;
        int i10 = (int) (f10 * 5400.0f);
        w(i10);
        r(i10);
        this.f10183a.invalidateSelf();
    }
}
