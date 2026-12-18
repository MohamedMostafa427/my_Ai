package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.google.firebase.perf.util.Constants;
import p0.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Interpolator f4926k = new LinearInterpolator();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Interpolator f4927l = new l1.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f4928m = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4929a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4930c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f4931e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animator f4932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f4933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f4934j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4935a;

        a(c cVar) {
            this.f4935a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f4935a);
            b.this.b(fFloatValue, this.f4935a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f4939a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f4940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f4941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f4942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f4943e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f4944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f4945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f4946h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f4947i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4948j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f4949k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f4950l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f4951m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f4952n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f4953o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f4954p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f4955q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4956r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f4957s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f4958t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4959u;

        c() {
            Paint paint = new Paint();
            this.f4940b = paint;
            Paint paint2 = new Paint();
            this.f4941c = paint2;
            Paint paint3 = new Paint();
            this.f4942d = paint3;
            this.f4943e = 0.0f;
            this.f4944f = 0.0f;
            this.f4945g = 0.0f;
            this.f4946h = 5.0f;
            this.f4954p = 1.0f;
            this.f4958t = Constants.MAX_HOST_LENGTH;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f4949k = this.f4943e;
            this.f4950l = this.f4944f;
            this.f4951m = this.f4945g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f4939a;
            float f10 = this.f4955q;
            float fMin = (this.f4946h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4956r * this.f4954p) / 2.0f, this.f4946h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f4943e;
            float f12 = this.f4945g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f4944f + f12) * 360.0f) - f13;
            this.f4940b.setColor(this.f4959u);
            this.f4940b.setAlpha(this.f4958t);
            float f15 = this.f4946h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f4942d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f4940b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f4952n) {
                Path path = this.f4953o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4953o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f4956r * this.f4954p) / 2.0f;
                this.f4953o.moveTo(0.0f, 0.0f);
                this.f4953o.lineTo(this.f4956r * this.f4954p, 0.0f);
                Path path3 = this.f4953o;
                float f13 = this.f4956r;
                float f14 = this.f4954p;
                path3.lineTo((f13 * f14) / 2.0f, this.f4957s * f14);
                this.f4953o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f4946h / 2.0f));
                this.f4953o.close();
                this.f4941c.setColor(this.f4959u);
                this.f4941c.setAlpha(this.f4958t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4953o, this.f4941c);
                canvas.restore();
            }
        }

        int c() {
            return this.f4958t;
        }

        float d() {
            return this.f4944f;
        }

        int e() {
            return this.f4947i[f()];
        }

        int f() {
            return (this.f4948j + 1) % this.f4947i.length;
        }

        float g() {
            return this.f4943e;
        }

        int h() {
            return this.f4947i[this.f4948j];
        }

        float i() {
            return this.f4950l;
        }

        float j() {
            return this.f4951m;
        }

        float k() {
            return this.f4949k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f4949k = 0.0f;
            this.f4950l = 0.0f;
            this.f4951m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f4958t = i10;
        }

        void o(float f10, float f11) {
            this.f4956r = (int) f10;
            this.f4957s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f4954p) {
                this.f4954p = f10;
            }
        }

        void q(float f10) {
            this.f4955q = f10;
        }

        void r(int i10) {
            this.f4959u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f4940b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f4948j = i10;
            this.f4959u = this.f4947i[i10];
        }

        void u(int[] iArr) {
            this.f4947i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f4944f = f10;
        }

        void w(float f10) {
            this.f4945g = f10;
        }

        void x(boolean z10) {
            if (this.f4952n != z10) {
                this.f4952n = z10;
            }
        }

        void y(float f10) {
            this.f4943e = f10;
        }

        void z(float f10) {
            this.f4946h = f10;
            this.f4940b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f4931e = ((Context) g.g(context)).getResources();
        c cVar = new c();
        this.f4929a = cVar;
        cVar.u(f4928m);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & Constants.MAX_HOST_LENGTH;
        int i13 = (i10 >> 16) & Constants.MAX_HOST_LENGTH;
        int i14 = (i10 >> 8) & Constants.MAX_HOST_LENGTH;
        int i15 = i10 & Constants.MAX_HOST_LENGTH;
        return ((i12 + ((int) ((((i11 >> 24) & Constants.MAX_HOST_LENGTH) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & Constants.MAX_HOST_LENGTH) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & Constants.MAX_HOST_LENGTH) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & Constants.MAX_HOST_LENGTH) - i15))));
    }

    private void h(float f10) {
        this.f4930c = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f4929a;
        float f14 = this.f4931e.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f4929a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f4926k);
        valueAnimatorOfFloat.addListener(new C0067b(cVar));
        this.f4932h = valueAnimatorOfFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f4934j) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f4927l.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f4927l.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f4933i) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public void d(boolean z10) {
        this.f4929a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f4930c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f4929a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f4929a.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f4929a.u(iArr);
        this.f4929a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f4929a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4929a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4932h.isRunning();
    }

    public void j(float f10, float f11) {
        this.f4929a.y(f10);
        this.f4929a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f4929a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f4929a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4929a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f4932h.cancel();
        this.f4929a.A();
        if (this.f4929a.d() != this.f4929a.g()) {
            this.f4934j = true;
            this.f4932h.setDuration(666L);
            this.f4932h.start();
        } else {
            this.f4929a.t(0);
            this.f4929a.m();
            this.f4932h.setDuration(1332L);
            this.f4932h.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4932h.cancel();
        h(0.0f);
        this.f4929a.x(false);
        this.f4929a.t(0);
        this.f4929a.m();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0067b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4937a;

        C0067b(c cVar) {
            this.f4937a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f4937a, true);
            this.f4937a.A();
            this.f4937a.l();
            b bVar = b.this;
            if (!bVar.f4934j) {
                bVar.f4933i += 1.0f;
                return;
            }
            bVar.f4934j = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f4937a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f4933i = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
