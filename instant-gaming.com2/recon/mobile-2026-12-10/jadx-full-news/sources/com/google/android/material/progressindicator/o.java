package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class o extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Property f10198i = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l1.b f10200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10204h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            o oVar = o.this;
            oVar.f10202f = (oVar.f10202f + 1) % o.this.f10201e.f10082e.length;
            o.this.f10203g = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(o oVar) {
            return Float.valueOf(oVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(o oVar, Float f10) {
            oVar.r(f10.floatValue());
        }
    }

    public o(q qVar) {
        super(3);
        this.f10202f = 1;
        this.f10201e = qVar;
        this.f10200d = new l1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f10204h;
    }

    private void o() {
        if (this.f10199c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<o, Float>) f10198i, 0.0f, 1.0f);
            this.f10199c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10201e.f10091n * 333.0f));
            this.f10199c.setInterpolator(null);
            this.f10199c.setRepeatCount(-1);
            this.f10199c.addListener(new a());
        }
    }

    private void p() {
        if (!this.f10203g || ((k.a) this.f10184b.get(1)).f10172b >= 1.0f) {
            return;
        }
        ((k.a) this.f10184b.get(2)).f10173c = ((k.a) this.f10184b.get(1)).f10173c;
        ((k.a) this.f10184b.get(1)).f10173c = ((k.a) this.f10184b.get(0)).f10173c;
        ((k.a) this.f10184b.get(0)).f10173c = this.f10201e.f10082e[this.f10202f];
        this.f10203g = false;
    }

    private void s() {
        o();
        this.f10199c.setDuration((long) (this.f10201e.f10091n * 333.0f));
    }

    private void t(int i10) {
        ((k.a) this.f10184b.get(0)).f10171a = 0.0f;
        float fB = b(i10, 0, 667);
        k.a aVar = (k.a) this.f10184b.get(0);
        k.a aVar2 = (k.a) this.f10184b.get(1);
        float interpolation = this.f10200d.getInterpolation(fB);
        aVar2.f10171a = interpolation;
        aVar.f10172b = interpolation;
        k.a aVar3 = (k.a) this.f10184b.get(1);
        k.a aVar4 = (k.a) this.f10184b.get(2);
        float interpolation2 = this.f10200d.getInterpolation(fB + 0.49925038f);
        aVar4.f10171a = interpolation2;
        aVar3.f10172b = interpolation2;
        ((k.a) this.f10184b.get(2)).f10172b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f10199c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        s();
        q();
    }

    @Override // com.google.android.material.progressindicator.l
    public void g() {
        o();
        q();
        this.f10199c.start();
    }

    void q() {
        this.f10203g = true;
        this.f10202f = 1;
        for (k.a aVar : this.f10184b) {
            com.google.android.material.progressindicator.b bVar = this.f10201e;
            aVar.f10173c = bVar.f10082e[0];
            aVar.f10174d = bVar.f10086i / 2;
        }
    }

    void r(float f10) {
        this.f10204h = f10;
        t((int) (f10 * 333.0f));
        p();
        this.f10183a.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.l
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
    }
}
