package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Property;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class j extends Drawable implements Animatable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Property f10147u = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f10148a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.material.progressindicator.b f10149c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ValueAnimator f10151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ValueAnimator f10152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f10155l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f10157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private androidx.vectordrawable.graphics.drawable.b f10158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10160q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10162s;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10156m = -1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Paint f10161r = new Paint();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Rect f10163t = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.google.android.material.progressindicator.a f10150e = new com.google.android.material.progressindicator.a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            j.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            j.super.setVisible(false, false);
            j.this.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(j jVar) {
            return Float.valueOf(jVar.h());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(j jVar, Float f10) {
            jVar.p(f10.floatValue());
        }
    }

    j(Context context, com.google.android.material.progressindicator.b bVar) {
        this.f10148a = context;
        this.f10149c = bVar;
        setAlpha(Constants.MAX_HOST_LENGTH);
    }

    private void d(ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f10159p;
        this.f10159p = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f10159p = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        androidx.vectordrawable.graphics.drawable.b bVar = this.f10158o;
        if (bVar != null) {
            bVar.b(this);
        }
        List list = this.f10157n;
        if (list == null || this.f10159p) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((androidx.vectordrawable.graphics.drawable.b) it.next()).b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        androidx.vectordrawable.graphics.drawable.b bVar = this.f10158o;
        if (bVar != null) {
            bVar.c(this);
        }
        List list = this.f10157n;
        if (list == null || this.f10159p) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((androidx.vectordrawable.graphics.drawable.b) it.next()).c(this);
        }
    }

    private void g(ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f10159p;
        this.f10159p = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f10159p = z10;
    }

    private boolean k() {
        return this instanceof i;
    }

    private void n() {
        if (this.f10151h == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<j, Float>) f10147u, 0.0f, 1.0f);
            this.f10151h = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f10151h.setInterpolator(l5.a.f15475b);
            r(this.f10151h);
        }
        if (this.f10152i == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<j, Float>) f10147u, 1.0f, 0.0f);
            this.f10152i = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f10152i.setInterpolator(l5.a.f15475b);
            q(this.f10152i);
        }
    }

    private void q(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f10152i;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f10152i = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void r(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f10151h;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f10151h = valueAnimator;
        valueAnimator.addListener(new a());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10162s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    float h() {
        if (this.f10149c.d() || this.f10149c.c()) {
            return (this.f10154k || this.f10153j) ? this.f10155l : this.f10160q;
        }
        return 1.0f;
    }

    float i() {
        float f10 = this.f10156m;
        if (f10 > 0.0f) {
            return f10;
        }
        if (this.f10149c.b(k()) && this.f10149c.f10090m != 0) {
            float fA = this.f10150e.a(this.f10148a.getContentResolver());
            if (fA > 0.0f) {
                int i10 = (int) ((((k() ? this.f10149c.f10087j : this.f10149c.f10088k) * 1000.0f) / this.f10149c.f10090m) * fA);
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) i10)) / i10;
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public boolean isRunning() {
        return m() || l();
    }

    public boolean j() {
        return s(false, false, false);
    }

    public boolean l() {
        ValueAnimator valueAnimator = this.f10152i;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f10154k;
    }

    public boolean m() {
        ValueAnimator valueAnimator = this.f10151h;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f10153j;
    }

    public void o(androidx.vectordrawable.graphics.drawable.b bVar) {
        if (this.f10157n == null) {
            this.f10157n = new ArrayList();
        }
        if (this.f10157n.contains(bVar)) {
            return;
        }
        this.f10157n.add(bVar);
    }

    void p(float f10) {
        if (this.f10160q != f10) {
            this.f10160q = f10;
            invalidateSelf();
        }
    }

    public boolean s(boolean z10, boolean z11, boolean z12) {
        return t(z10, z11, z12 && this.f10150e.a(this.f10148a.getContentResolver()) > 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f10162s = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10161r.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return s(z10, z11, true);
    }

    public void start() {
        t(true, true, false);
    }

    public void stop() {
        t(false, true, false);
    }

    boolean t(boolean z10, boolean z11, boolean z12) {
        n();
        if (!isVisible() && !z10) {
            return false;
        }
        ValueAnimator valueAnimator = z10 ? this.f10151h : this.f10152i;
        ValueAnimator valueAnimator2 = z10 ? this.f10152i : this.f10151h;
        if (!z12) {
            if (valueAnimator2.isRunning()) {
                d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                g(valueAnimator);
            }
            return super.setVisible(z10, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z13 = !z10 || super.setVisible(z10, false);
        if (!(z10 ? this.f10149c.d() : this.f10149c.c())) {
            g(valueAnimator);
            return z13;
        }
        if (z11 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z13;
        }
        valueAnimator.resume();
        return z13;
    }

    public boolean u(androidx.vectordrawable.graphics.drawable.b bVar) {
        List list = this.f10157n;
        if (list == null || !list.contains(bVar)) {
            return false;
        }
        this.f10157n.remove(bVar);
        if (!this.f10157n.isEmpty()) {
            return true;
        }
        this.f10157n = null;
        return true;
    }
}
