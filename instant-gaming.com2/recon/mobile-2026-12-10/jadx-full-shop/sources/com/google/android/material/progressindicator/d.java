package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f10118k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10119l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f10120m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property f10121n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f10122o = new C0132d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l1.b f10125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10130j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            d dVar = d.this;
            dVar.f10127g = (dVar.f10127g + 4) % d.this.f10126f.f10096e.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            d.this.a();
            d dVar = d.this;
            androidx.vectordrawable.graphics.drawable.b bVar = dVar.f10130j;
            if (bVar != null) {
                bVar.b(dVar.f10197a);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10127g = 0;
        this.f10130j = null;
        this.f10126f = fVar;
        this.f10125e = new l1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float o() {
        return this.f10128h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f10129i;
    }

    private void q() {
        if (this.f10123c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<d, Float>) f10121n, 0.0f, 1.0f);
            this.f10123c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10126f.f10105n * 5400.0f));
            this.f10123c.setInterpolator(null);
            this.f10123c.setRepeatCount(-1);
            this.f10123c.addListener(new a());
        }
        if (this.f10124d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<d, Float>) f10122o, 0.0f, 1.0f);
            this.f10124d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10126f.f10105n * 333.0f));
            this.f10124d.setInterpolator(this.f10125e);
            this.f10124d.addListener(new b());
        }
    }

    private void r(int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            float fB = b(i10, f10120m[i11], 333);
            if (fB > 0.0f && fB < 1.0f) {
                int i12 = i11 + this.f10127g;
                int[] iArr = this.f10126f.f10096e;
                int length = i12 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i13 = iArr[length];
                int i14 = iArr[length2];
                ((k.a) this.f10198b.get(0)).f10187c = l5.c.b().evaluate(this.f10125e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(float f10) {
        this.f10129i = f10;
    }

    private void v() {
        q();
        this.f10123c.setDuration((long) (this.f10126f.f10105n * 5400.0f));
        this.f10124d.setDuration((long) (this.f10126f.f10105n * 333.0f));
    }

    private void w(int i10) {
        k.a aVar = (k.a) this.f10198b.get(0);
        float f10 = this.f10128h;
        aVar.f10185a = (f10 * 1520.0f) - 20.0f;
        aVar.f10186b = f10 * 1520.0f;
        for (int i11 = 0; i11 < 4; i11++) {
            aVar.f10186b += this.f10125e.getInterpolation(b(i10, f10118k[i11], 667)) * 250.0f;
            aVar.f10185a += this.f10125e.getInterpolation(b(i10, f10119l[i11], 667)) * 250.0f;
        }
        float f11 = aVar.f10185a;
        float f12 = aVar.f10186b;
        aVar.f10185a = (f11 + ((f12 - f11) * this.f10129i)) / 360.0f;
        aVar.f10186b = f12 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f10123c;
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
        this.f10130j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f10124d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f10197a.isVisible()) {
            this.f10124d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void g() {
        q();
        s();
        this.f10123c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10130j = null;
    }

    void s() {
        this.f10127g = 0;
        ((k.a) this.f10198b.get(0)).f10187c = this.f10126f.f10096e[0];
        this.f10129i = 0.0f;
    }

    void t(float f10) {
        this.f10128h = f10;
        int i10 = (int) (f10 * 5400.0f);
        w(i10);
        r(i10);
        this.f10197a.invalidateSelf();
    }
}
