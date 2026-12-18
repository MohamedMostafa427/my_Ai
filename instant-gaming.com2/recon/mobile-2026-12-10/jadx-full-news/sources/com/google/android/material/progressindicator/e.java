package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class e extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final TimeInterpolator f10119k = l5.a.f15475b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10120l = {0, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, 4500};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f10121m = {0.1f, 0.87f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property f10122n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f10123o = new d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10131j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            e eVar = e.this;
            eVar.f10128g = (eVar.f10128g + e.f10120l.length) % e.this.f10127f.f10082e.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.this.a();
            e eVar = e.this;
            androidx.vectordrawable.graphics.drawable.b bVar = eVar.f10131j;
            if (bVar != null) {
                bVar.b(eVar.f10183a);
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
        public Float get(e eVar) {
            return Float.valueOf(eVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f10) {
            eVar.u(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(e eVar) {
            return Float.valueOf(eVar.q());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f10) {
            eVar.v(f10.floatValue());
        }
    }

    public e(Context context, f fVar) {
        super(1);
        this.f10128g = 0;
        this.f10131j = null;
        this.f10127f = fVar;
        this.f10126e = t5.k.g(context, k5.c.f14359g0, f10119k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f10129h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.f10130i;
    }

    private void r() {
        if (this.f10124c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<e, Float>) f10122n, 0.0f, 1.0f);
            this.f10124c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10127f.f10091n * 6000.0f));
            this.f10124c.setInterpolator(null);
            this.f10124c.setRepeatCount(-1);
            this.f10124c.addListener(new a());
        }
        if (this.f10125d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<e, Float>) f10123o, 0.0f, 1.0f);
            this.f10125d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10127f.f10091n * 500.0f));
            this.f10125d.addListener(new b());
        }
    }

    private void s(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = f10120l;
            if (i11 >= iArr.length) {
                return;
            }
            float fB = b(i10, iArr[i11], 100);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i12 = i11 + this.f10128g;
                int[] iArr2 = this.f10127f.f10082e;
                int length = i12 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i13 = iArr2[length];
                int i14 = iArr2[length2];
                ((k.a) this.f10184b.get(0)).f10173c = l5.c.b().evaluate(this.f10126e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f10) {
        this.f10130i = f10;
    }

    private void w() {
        r();
        this.f10124c.setDuration((long) (this.f10127f.f10091n * 6000.0f));
        this.f10125d.setDuration((long) (this.f10127f.f10091n * 500.0f));
    }

    private void x(int i10) {
        k.a aVar = (k.a) this.f10184b.get(0);
        float f10 = this.f10129h * 1080.0f;
        float interpolation = 0.0f;
        for (int i11 : f10120l) {
            interpolation += this.f10126e.getInterpolation(b(i10, i11, 500)) * 90.0f;
        }
        aVar.f10177g = f10 + interpolation;
        float interpolation2 = this.f10126e.getInterpolation(b(i10, 0, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS)) - this.f10126e.getInterpolation(b(i10, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS));
        aVar.f10171a = 0.0f;
        float[] fArr = f10121m;
        float f11 = s5.a.f(fArr[0], fArr[1], interpolation2);
        aVar.f10172b = f11;
        float f12 = this.f10130i;
        if (f12 > 0.0f) {
            aVar.f10172b = f11 * (1.0f - f12);
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f10124c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    public void c() {
        w();
        t();
    }

    @Override // com.google.android.material.progressindicator.l
    public void d(androidx.vectordrawable.graphics.drawable.b bVar) {
        this.f10131j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f10125d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f10183a.isVisible()) {
            this.f10125d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void g() {
        r();
        t();
        this.f10124c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10131j = null;
    }

    void t() {
        this.f10128g = 0;
        ((k.a) this.f10184b.get(0)).f10173c = this.f10127f.f10082e[0];
        this.f10130i = 0.0f;
    }

    void u(float f10) {
        this.f10129h = f10;
        int i10 = (int) (f10 * 6000.0f);
        x(i10);
        s(i10);
        this.f10183a.invalidateSelf();
    }
}
