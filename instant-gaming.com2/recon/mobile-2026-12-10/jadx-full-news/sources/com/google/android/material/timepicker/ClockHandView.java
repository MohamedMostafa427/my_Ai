package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k5.l;
import k5.m;
import t5.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10616a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f10617c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ValueAnimator f10618e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f10623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f10625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f10626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f10627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f10628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final RectF f10629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f10630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f10631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f10632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f10633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f10635x;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.K);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f10, float f11) {
        this.f10635x = s5.a.b((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) h(2)) + c0.g(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iH = h(this.f10635x);
        float f10 = width;
        float f11 = iH;
        float fCos = (((float) Math.cos(this.f10633v)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f10633v))) + f12;
        this.f10628q.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f10626o, this.f10628q);
        double dSin = Math.sin(this.f10633v);
        double dCos = Math.cos(this.f10633v);
        double d10 = iH - this.f10626o;
        this.f10628q.setStrokeWidth(this.f10630s);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f10628q);
        canvas.drawCircle(f10, f12, this.f10627p, this.f10628q);
    }

    private int f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int h(int i10) {
        return i10 == 2 ? Math.round(this.f10634w * 0.66f) : this.f10634w;
    }

    private Pair j(float f10) {
        float fG = g();
        if (Math.abs(fG - f10) > 180.0f) {
            if (fG > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fG < 180.0f && f10 > 180.0f) {
                fG += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fG), Float.valueOf(f10));
    }

    private boolean k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float f12 = f(f10, f11);
        boolean z13 = false;
        boolean z14 = g() != f12;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f10619h) {
            z13 = true;
        }
        o(f12, z13);
        return true;
    }

    private void l() {
        this.f10618e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.a(this.f10654a, valueAnimator);
            }
        });
        this.f10618e.addListener(new a());
    }

    private void p(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f10631t = f11;
        this.f10633v = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fH = h(this.f10635x);
        float fCos = width + (((float) Math.cos(this.f10633v)) * fH);
        float fSin = height + (fH * ((float) Math.sin(this.f10633v)));
        RectF rectF = this.f10629r;
        int i10 = this.f10626o;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f10625n.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f11, z10);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f10625n.add(bVar);
    }

    public RectF e() {
        return this.f10629r;
    }

    public float g() {
        return this.f10631t;
    }

    public int i() {
        return this.f10626o;
    }

    public void m(int i10) {
        this.f10634w = i10;
        invalidate();
    }

    public void n(float f10) {
        o(f10, false);
    }

    public void o(float f10, boolean z10) {
        this.f10618e.cancel();
        if (!z10) {
            p(f10, false);
            return;
        }
        Pair pairJ = j(f10);
        this.f10618e.setFloatValues(((Float) pairJ.first).floatValue(), ((Float) pairJ.second).floatValue());
        this.f10618e.setDuration(this.f10616a);
        this.f10618e.setInterpolator(this.f10617c);
        this.f10618e.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f10618e.isRunning()) {
            return;
        }
        n(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f10620i = x10;
            this.f10621j = y10;
            this.f10622k = true;
            this.f10632u = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f10620i);
            int i11 = (int) (y10 - this.f10621j);
            this.f10622k = (i10 * i10) + (i11 * i11) > this.f10623l;
            z11 = this.f10632u;
            boolean z13 = actionMasked == 1;
            if (this.f10624m) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f10632u |= k(x10, y10, z11, z10, z12);
        return true;
    }

    void q(boolean z10) {
        if (this.f10624m && !z10) {
            this.f10635x = 1;
        }
        this.f10624m = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10618e = new ValueAnimator();
        this.f10625n = new ArrayList();
        Paint paint = new Paint();
        this.f10628q = paint;
        this.f10629r = new RectF();
        this.f10635x = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f14742k2, i10, l.U);
        this.f10616a = k.f(context, k5.c.T, 200);
        this.f10617c = k.g(context, k5.c.f14353d0, l5.a.f15475b);
        this.f10634w = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f14764m2, 0);
        this.f10626o = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f14775n2, 0);
        Resources resources = getResources();
        this.f10630s = resources.getDimensionPixelSize(k5.e.Z);
        this.f10627p = resources.getDimensionPixelSize(k5.e.X);
        int color = typedArrayObtainStyledAttributes.getColor(m.f14753l2, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        n(0.0f);
        this.f10623l = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        l();
    }
}
