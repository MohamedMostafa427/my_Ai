package com.google.android.material.loadingindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import f1.i;
import f1.k;
import f1.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Property f10025i = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final i f10026j = new c("morphFactor");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f10031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d f10032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.android.material.loadingindicator.b f10033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.android.material.loadingindicator.c.a f10034h = new com.google.android.material.loadingindicator.c.a();

    /* JADX INFO: renamed from: com.google.android.material.loadingindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0131a extends AnimatorListenerAdapter {
        C0131a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            a.this.f10031e.o(a.a(a.this));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10032f = dVar;
    }

    static /* synthetic */ int a(a aVar) {
        int i10 = aVar.f10027a + 1;
        aVar.f10027a = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float f() {
        return this.f10028b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float g() {
        return this.f10029c;
    }

    private void i() {
        if (this.f10031e == null) {
            this.f10031e = (k) new k(this, f10026j).s(new l().h(200.0f).f(0.6f)).h(0.01f);
        }
        if (this.f10030d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<a, Float>) f10025i, 0.0f, 1.0f);
            this.f10030d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(650L);
            this.f10030d.setInterpolator(null);
            this.f10030d.setRepeatCount(-1);
            this.f10030d.addListener(new C0131a());
        }
    }

    private void o(int i10) {
        float f10 = this.f10027a - 1;
        float f11 = this.f10029c - f10;
        float f12 = i10 / 650.0f;
        if (f12 == 1.0f) {
            f12 = 0.0f;
        }
        this.f10034h.f10051c = (((f10 * 140.0f) + (f12 * 50.0f)) + (f11 * 90.0f)) % 360.0f;
    }

    private void p() {
        com.google.android.material.loadingindicator.c.a aVar = this.f10034h;
        aVar.f10050b = this.f10029c;
        int i10 = this.f10027a - 1;
        int[] iArr = this.f10032f.f10056e;
        int length = i10 % iArr.length;
        aVar.f10049a = l5.c.b().evaluate(j0.a.a(this.f10029c - (this.f10027a - 1), 0.0f, 1.0f), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[(length + 1) % iArr.length])).intValue();
    }

    void e() {
        ObjectAnimator objectAnimator = this.f10030d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        k kVar = this.f10031e;
        if (kVar != null) {
            kVar.t();
        }
    }

    void h() {
        k();
    }

    protected void j(com.google.android.material.loadingindicator.b bVar) {
        this.f10033g = bVar;
    }

    void k() {
        this.f10027a = 1;
        m(0.0f);
        this.f10034h.f10049a = this.f10032f.f10056e[0];
    }

    void l(float f10) {
        this.f10028b = f10;
        o((int) (f10 * 650.0f));
        com.google.android.material.loadingindicator.b bVar = this.f10033g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void m(float f10) {
        this.f10029c = f10;
        p();
        com.google.android.material.loadingindicator.b bVar = this.f10033g;
        if (bVar != null) {
            bVar.invalidateSelf();
        }
    }

    void n() {
        i();
        k();
        this.f10031e.o(this.f10027a);
        this.f10030d.start();
    }
}
