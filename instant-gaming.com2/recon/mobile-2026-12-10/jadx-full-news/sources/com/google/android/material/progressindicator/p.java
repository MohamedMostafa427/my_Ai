package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f10206k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10207l = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Property f10208m = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f10211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10215i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10216j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            p pVar = p.this;
            pVar.f10213g = (pVar.f10213g + 1) % p.this.f10212f.f10082e.length;
            p.this.f10214h = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            p.this.a();
            p pVar = p.this;
            androidx.vectordrawable.graphics.drawable.b bVar = pVar.f10216j;
            if (bVar != null) {
                bVar.b(pVar.f10183a);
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
        public Float get(p pVar) {
            return Float.valueOf(pVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(p pVar, Float f10) {
            pVar.r(f10.floatValue());
        }
    }

    public p(Context context, q qVar) {
        super(2);
        this.f10213g = 0;
        this.f10216j = null;
        this.f10212f = qVar;
        this.f10211e = new Interpolator[]{androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14334a), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14335b), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14336c), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14337d)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f10215i;
    }

    private void o() {
        if (this.f10209c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<p, Float>) f10208m, 0.0f, 1.0f);
            this.f10209c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10212f.f10091n * 1800.0f));
            this.f10209c.setInterpolator(null);
            this.f10209c.setRepeatCount(-1);
            this.f10209c.addListener(new a());
        }
        if (this.f10210d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<p, Float>) f10208m, 1.0f);
            this.f10210d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10212f.f10091n * 1800.0f));
            this.f10210d.setInterpolator(null);
            this.f10210d.addListener(new b());
        }
    }

    private void p() {
        if (this.f10214h) {
            Iterator it = this.f10184b.iterator();
            while (it.hasNext()) {
                ((k.a) it.next()).f10173c = this.f10212f.f10082e[this.f10213g];
            }
            this.f10214h = false;
        }
    }

    private void s() {
        o();
        this.f10209c.setDuration((long) (this.f10212f.f10091n * 1800.0f));
        this.f10210d.setDuration((long) (this.f10212f.f10091n * 1800.0f));
    }

    private void t(int i10) {
        for (int i11 = 0; i11 < this.f10184b.size(); i11++) {
            k.a aVar = (k.a) this.f10184b.get(i11);
            int[] iArr = f10207l;
            int i12 = i11 * 2;
            int i13 = iArr[i12];
            int[] iArr2 = f10206k;
            aVar.f10171a = j0.a.a(this.f10211e[i12].getInterpolation(b(i10, i13, iArr2[i12])), 0.0f, 1.0f);
            int i14 = i12 + 1;
            aVar.f10172b = j0.a.a(this.f10211e[i14].getInterpolation(b(i10, iArr[i14], iArr2[i14])), 0.0f, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f10209c;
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
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f10216j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    public void f() {
        ObjectAnimator objectAnimator = this.f10210d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.f10183a.isVisible()) {
            this.f10210d.setFloatValues(this.f10215i, 1.0f);
            this.f10210d.setDuration((long) ((1.0f - this.f10215i) * 1800.0f));
            this.f10210d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void g() {
        o();
        q();
        this.f10209c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10216j = null;
    }

    void q() {
        this.f10213g = 0;
        Iterator it = this.f10184b.iterator();
        while (it.hasNext()) {
            ((k.a) it.next()).f10173c = this.f10212f.f10082e[0];
        }
    }

    void r(float f10) {
        this.f10215i = f10;
        t((int) (f10 * 1800.0f));
        p();
        this.f10183a.invalidateSelf();
    }
}
