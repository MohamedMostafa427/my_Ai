package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Property f10212i = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l1.b f10214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10218h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            o oVar = o.this;
            oVar.f10216f = (oVar.f10216f + 1) % o.this.f10215e.f10096e.length;
            o.this.f10217g = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10216f = 1;
        this.f10215e = qVar;
        this.f10214d = new l1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f10218h;
    }

    private void o() {
        if (this.f10213c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<o, Float>) f10212i, 0.0f, 1.0f);
            this.f10213c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10215e.f10105n * 333.0f));
            this.f10213c.setInterpolator(null);
            this.f10213c.setRepeatCount(-1);
            this.f10213c.addListener(new a());
        }
    }

    private void p() {
        if (!this.f10217g || ((k.a) this.f10198b.get(1)).f10186b >= 1.0f) {
            return;
        }
        ((k.a) this.f10198b.get(2)).f10187c = ((k.a) this.f10198b.get(1)).f10187c;
        ((k.a) this.f10198b.get(1)).f10187c = ((k.a) this.f10198b.get(0)).f10187c;
        ((k.a) this.f10198b.get(0)).f10187c = this.f10215e.f10096e[this.f10216f];
        this.f10217g = false;
    }

    private void s() {
        o();
        this.f10213c.setDuration((long) (this.f10215e.f10105n * 333.0f));
    }

    private void t(int i10) {
        ((k.a) this.f10198b.get(0)).f10185a = 0.0f;
        float fB = b(i10, 0, 667);
        k.a aVar = (k.a) this.f10198b.get(0);
        k.a aVar2 = (k.a) this.f10198b.get(1);
        float interpolation = this.f10214d.getInterpolation(fB);
        aVar2.f10185a = interpolation;
        aVar.f10186b = interpolation;
        k.a aVar3 = (k.a) this.f10198b.get(1);
        k.a aVar4 = (k.a) this.f10198b.get(2);
        float interpolation2 = this.f10214d.getInterpolation(fB + 0.49925038f);
        aVar4.f10185a = interpolation2;
        aVar3.f10186b = interpolation2;
        ((k.a) this.f10198b.get(2)).f10186b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f10213c;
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
        this.f10213c.start();
    }

    void q() {
        this.f10217g = true;
        this.f10216f = 1;
        for (k.a aVar : this.f10198b) {
            com.google.android.material.progressindicator.b bVar = this.f10215e;
            aVar.f10187c = bVar.f10096e[0];
            aVar.f10188d = bVar.f10100i / 2;
        }
    }

    void r(float f10) {
        this.f10218h = f10;
        t((int) (f10 * 333.0f));
        p();
        this.f10197a.invalidateSelf();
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
