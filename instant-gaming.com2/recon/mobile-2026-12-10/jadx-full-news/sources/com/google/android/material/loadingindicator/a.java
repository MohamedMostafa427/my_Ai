package com.google.android.material.loadingindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import f1.i;
import f1.k;
import f1.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Property f10011i = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final i f10012j = new c("morphFactor");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f10017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f10018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.android.material.loadingindicator.b f10019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.android.material.loadingindicator.c.a f10020h = new com.google.android.material.loadingindicator.c.a();

    /* JADX INFO: renamed from: com.google.android.material.loadingindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0131a extends AnimatorListenerAdapter {
        C0131a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            a.this.f10017e.o(a.a(a.this));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(a aVar) {
            return Float.valueOf(aVar.f());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(a aVar, Float f10) {
            aVar.l(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends i {
        c(String str) {
            super(str);
        }

        @Override // f1.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(a aVar) {
            return aVar.g();
        }

        @Override // f1.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(a aVar, float f10) {
            aVar.m(f10);
        }
    }

    public a(d dVar) {
        this.f10018f = dVar;
    }

    static /* synthetic */ int a(a aVar) {
        int i10 = aVar.f10013a + 1;
        aVar.f10013a = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float f() {
        return this.f10014b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float g() {
        return this.f10015c;
    }

    private void i() {
        if (this.f10017e == null) {
            this.f10017e = (k) new k(this, f10012j).s(new l().h(200.0f).f(0.6f)).h(0.01f);
        }
        if (this.f10016d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<a, Float>) f10011i, 0.0f, 1.0f);
            this.f10016d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(650L);
            this.f10016d.setInterpolator(null);
            this.f10016d.setRepeatCount(-1);
            this.f10016d.addListener(new C0131a());
        }
    }

    private void o(int i10) {
        float f10 = this.f10013a - 1;
        float f11 = this.f10015c - f10;
        float f12 = i10 / 650.0f;
        if (f12 == 1.0f) {
            f12 = 0.0f;
        }
        this.f10020h.f10037c = (((f10 * 140.0f) + (f12 * 50.0f)) + (f11 * 90.0f)) % 360.0f;
    }

    private void p() {
        com.google.android.material.loadingindicator.c.a aVar = this.f10020h;
        aVar.f10036b = this.f10015c;
        int i10 = this.f10013a - 1;
        int[] iArr = this.f10018f.f10042e;
        int length = i10 % iArr.length;
        aVar.f10035a = l5.c.b().evaluate(j0.a.a(this.f10015c - (this.f10013a - 1), 0.0f, 1.0f), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[(length + 1) % iArr.length])).intValue();
    }

    void e() {
        ObjectAnimator objectAnimator = this.f10016d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        k kVar = this.f10017e;
        if (kVar != null) {
            kVar.t();
        }
    }

    void h() {
        k();
    }

    protected void j(com.google.android.material.loadingindicator.b bVar) {
        this.f10019g = bVar;
    }

    void k() {
        this.f10013a = 1;
        m(0.0f);
        this.f10020h.f10035a = this.f10018f.f10042e[0];
    }

    void l(float f10) {
        this.f10014b = f10;
        o((int) (f10 * 650.0f));
        com.google.android.material.loadingindicator.b bVar = this.f10019g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void m(float f10) {
        this.f10015c = f10;
        p();
        com.google.android.material.loadingindicator.b bVar = this.f10019g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void n() {
        i();
        k();
        this.f10017e.o(this.f10013a);
        this.f10016d.start();
    }
}
