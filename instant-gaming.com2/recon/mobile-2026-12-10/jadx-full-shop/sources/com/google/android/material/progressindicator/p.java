package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f10220k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10221l = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Property f10222m = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f10225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10230j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            p pVar = p.this;
            pVar.f10227g = (pVar.f10227g + 1) % p.this.f10226f.f10096e.length;
            p.this.f10228h = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            p.this.a();
            p pVar = p.this;
            androidx.vectordrawable.graphics.drawable.b bVar = pVar.f10230j;
            if (bVar != null) {
                bVar.b(pVar.f10197a);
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
        this.f10227g = 0;
        this.f10230j = null;
        this.f10226f = qVar;
        this.f10225e = new Interpolator[]{androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14351a), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14352b), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14353c), androidx.vectordrawable.graphics.drawable.d.a(context, k5.a.f14354d)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.f10229i;
    }

    private void o() {
        if (this.f10223c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<p, Float>) f10222m, 0.0f, 1.0f);
            this.f10223c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10226f.f10105n * 1800.0f));
            this.f10223c.setInterpolator(null);
            this.f10223c.setRepeatCount(-1);
            this.f10223c.addListener(new a());
        }
        if (this.f10224d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<p, Float>) f10222m, 1.0f);
            this.f10224d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10226f.f10105n * 1800.0f));
            this.f10224d.setInterpolator(null);
            this.f10224d.addListener(new b());
        }
    }

    private void p() {
        if (this.f10228h) {
            Iterator it = this.f10198b.iterator();
            while (it.hasNext()) {
                ((k.a) it.next()).f10187c = this.f10226f.f10096e[this.f10227g];
            }
            this.f10228h = false;
        }
    }

    private void s() {
        o();
        this.f10223c.setDuration((long) (this.f10226f.f10105n * 1800.0f));
        this.f10224d.setDuration((long) (this.f10226f.f10105n * 1800.0f));
    }

    private void t(int i10) {
        for (int i11 = 0; i11 < this.f10198b.size(); i11++) {
            k.a aVar = (k.a) this.f10198b.get(i11);
            int[] iArr = f10221l;
            int i12 = i11 * 2;
            int i13 = iArr[i12];
            int[] iArr2 = f10220k;
            aVar.f10185a = j0.a.a(this.f10225e[i12].getInterpolation(b(i10, i13, iArr2[i12])), 0.0f, 1.0f);
            int i14 = i12 + 1;
            aVar.f10186b = j0.a.a(this.f10225e[i14].getInterpolation(b(i10, iArr[i14], iArr2[i14])), 0.0f, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void a() {
        ObjectAnimator objectAnimator = this.f10223c;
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
        this.f10230j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    public void f() {
        ObjectAnimator objectAnimator = this.f10224d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.f10197a.isVisible()) {
            this.f10224d.setFloatValues(this.f10229i, 1.0f);
            this.f10224d.setDuration((long) ((1.0f - this.f10229i) * 1800.0f));
            this.f10224d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void g() {
        o();
        q();
        this.f10223c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10230j = null;
    }

    void q() {
        this.f10227g = 0;
        Iterator it = this.f10198b.iterator();
        while (it.hasNext()) {
            ((k.a) it.next()).f10187c = this.f10226f.f10096e[0];
        }
    }

    void r(float f10) {
        this.f10229i = f10;
        t((int) (f10 * 1800.0f));
        p();
        this.f10197a.invalidateSelf();
    }
}
