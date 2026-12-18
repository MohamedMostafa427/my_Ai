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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10630a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f10631c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ValueAnimator f10632e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10636k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f10637l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f10639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f10640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f10641p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Paint f10642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final RectF f10643r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f10644s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f10645t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f10646u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f10647v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10648w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f10649x;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f10649x = s5.a.b((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) h(2)) + c0.g(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iH = h(this.f10649x);
        float f10 = width;
        float f11 = iH;
        float fCos = (((float) Math.cos(this.f10647v)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f10647v))) + f12;
        this.f10642q.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f10640o, this.f10642q);
        double dSin = Math.sin(this.f10647v);
        double dCos = Math.cos(this.f10647v);
        double d10 = iH - this.f10640o;
        this.f10642q.setStrokeWidth(this.f10644s);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f10642q);
        canvas.drawCircle(f10, f12, this.f10641p, this.f10642q);
    }

    private int f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int h(int i10) {
        return i10 == 2 ? Math.round(this.f10648w * 0.66f) : this.f10648w;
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
        if (z12 && this.f10633h) {
            z13 = true;
        }
        o(f12, z13);
        return true;
    }

    private void l() {
        this.f10632e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.a(this.f10668a, valueAnimator);
            }
        });
        this.f10632e.addListener(new a());
    }

    private void p(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f10645t = f11;
        this.f10647v = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fH = h(this.f10649x);
        float fCos = width + (((float) Math.cos(this.f10647v)) * fH);
        float fSin = height + (fH * ((float) Math.sin(this.f10647v)));
        RectF rectF = this.f10643r;
        int i10 = this.f10640o;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f10639n.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f11, z10);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f10639n.add(bVar);
    }

    public RectF e() {
        return this.f10643r;
    }

    public float g() {
        return this.f10645t;
    }

    public int i() {
        return this.f10640o;
    }

    public void m(int i10) {
        this.f10648w = i10;
        invalidate();
    }

    public void n(float f10) {
        o(f10, false);
    }

    public void o(float f10, boolean z10) {
        this.f10632e.cancel();
        if (!z10) {
            p(f10, false);
            return;
        }
        Pair pairJ = j(f10);
        this.f10632e.setFloatValues(((Float) pairJ.first).floatValue(), ((Float) pairJ.second).floatValue());
        this.f10632e.setDuration(this.f10630a);
        this.f10632e.setInterpolator(this.f10631c);
        this.f10632e.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f10632e.isRunning()) {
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
            this.f10634i = x10;
            this.f10635j = y10;
            this.f10636k = true;
            this.f10646u = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f10634i);
            int i11 = (int) (y10 - this.f10635j);
            this.f10636k = (i10 * i10) + (i11 * i11) > this.f10637l;
            z11 = this.f10646u;
            boolean z13 = actionMasked == 1;
            if (this.f10638m) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f10646u |= k(x10, y10, z11, z10, z12);
        return true;
    }

    void q(boolean z10) {
        if (this.f10638m && !z10) {
            this.f10649x = 1;
        }
        this.f10638m = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10632e = new ValueAnimator();
        this.f10639n = new ArrayList();
        Paint paint = new Paint();
        this.f10642q = paint;
        this.f10643r = new RectF();
        this.f10649x = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f14759k2, i10, l.U);
        this.f10630a = k.f(context, k5.c.T, 200);
        this.f10631c = k.g(context, k5.c.f14370d0, l5.a.f15491b);
        this.f10648w = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f14781m2, 0);
        this.f10640o = typedArrayObtainStyledAttributes.getDimensionPixelSize(m.f14792n2, 0);
        Resources resources = getResources();
        this.f10644s = resources.getDimensionPixelSize(k5.e.Z);
        this.f10641p = resources.getDimensionPixelSize(k5.e.X);
        int color = typedArrayObtainStyledAttributes.getColor(m.f14770l2, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        n(0.0f);
        this.f10637l = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        l();
    }
}
