package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class e extends l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final TimeInterpolator f10133k = l5.a.f15491b;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f10134l = {0, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, 4500};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f10135m = {0.1f, 0.87f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Property f10136n = new c(Float.class, "animationFraction");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Property f10137o = new d(Float.class, "completeEndFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ObjectAnimator f10138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f10139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.material.progressindicator.b f10141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.vectordrawable.graphics.drawable.b f10145j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            e eVar = e.this;
            eVar.f10142g = (eVar.f10142g + e.f10134l.length) % e.this.f10141f.f10096e.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            e.this.a();
            e eVar = e.this;
            androidx.vectordrawable.graphics.drawable.b bVar = eVar.f10145j;
            if (bVar != null) {
                bVar.b(eVar.f10197a);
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
        public Float get(e eVar) {
            return Float.valueOf(eVar.p());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, Float f10) {
            eVar.u(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10142g = 0;
        this.f10145j = null;
        this.f10141f = fVar;
        this.f10140e = t5.k.g(context, k5.c.f14376g0, f10133k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float p() {
        return this.f10143h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.f10144i;
    }

    private void r() {
        if (this.f10138c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<e, Float>) f10136n, 0.0f, 1.0f);
            this.f10138c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (this.f10141f.f10105n * 6000.0f));
            this.f10138c.setInterpolator(null);
            this.f10138c.setRepeatCount(-1);
            this.f10138c.addListener(new a());
        }
        if (this.f10139d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<e, Float>) f10137o, 0.0f, 1.0f);
            this.f10139d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (this.f10141f.f10105n * 500.0f));
            this.f10139d.addListener(new b());
        }
    }

    private void s(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = f10134l;
            if (i11 >= iArr.length) {
                return;
            }
            float fB = b(i10, iArr[i11], 100);
            if (fB >= 0.0f && fB <= 1.0f) {
                int i12 = i11 + this.f10142g;
                int[] iArr2 = this.f10141f.f10096e;
                int length = i12 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i13 = iArr2[length];
                int i14 = iArr2[length2];
                ((k.a) this.f10198b.get(0)).f10187c = l5.c.b().evaluate(this.f10140e.getInterpolation(fB), Integer.valueOf(i13), Integer.valueOf(i14)).intValue();
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f10) {
        this.f10144i = f10;
    }

    private void w() {
        r();
        this.f10138c.setDuration((long) (this.f10141f.f10105n * 6000.0f));
        this.f10139d.setDuration((long) (this.f10141f.f10105n * 500.0f));
    }

    private void x(int i10) {
        k.a aVar = (k.a) this.f10198b.get(0);
        float f10 = this.f10143h * 1080.0f;
        float interpolation = 0.0f;
        for (int i11 : f10134l) {
            interpolation += this.f10140e.getInterpolation(b(i10, i11, 500)) * 90.0f;
        }
        aVar.f10191g = f10 + interpolation;
        float interpolation2 = this.f10140e.getInterpolation(b(i10, 0, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS)) - this.f10140e.getInterpolation(b(i10, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS));
        aVar.f10185a = 0.0f;
        float[] fArr = f10135m;
        float f11 = s5.a.f(fArr[0], fArr[1], interpolation2);
        aVar.f10186b = f11;
        float f12 = this.f10144i;
        if (f12 > 0.0f) {
            aVar.f10186b = f11 * (1.0f - f12);
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void a() {
        ObjectAnimator objectAnimator = this.f10138c;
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
        this.f10145j = bVar;
    }

    @Override // com.google.android.material.progressindicator.l
    void f() {
        ObjectAnimator objectAnimator = this.f10139d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f10197a.isVisible()) {
            this.f10139d.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.l
    void g() {
        r();
        t();
        this.f10138c.start();
    }

    @Override // com.google.android.material.progressindicator.l
    public void h() {
        this.f10145j = null;
    }

    void t() {
        this.f10142g = 0;
        ((k.a) this.f10198b.get(0)).f10187c = this.f10141f.f10096e[0];
        this.f10144i = 0.0f;
    }

    void u(float f10) {
        this.f10143h = f10;
        int i10 = (int) (f10 * 6000.0f);
        x(i10);
        s(i10);
        this.f10197a.invalidateSelf();
    }
}
