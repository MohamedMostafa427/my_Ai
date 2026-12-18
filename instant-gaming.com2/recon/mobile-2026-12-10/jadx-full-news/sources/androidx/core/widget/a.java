package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f2853v = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final View f2856e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f2857h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2861l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2865p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f2866q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f2867r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f2868s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2869t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2870u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0034a f2854a = new C0034a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Interpolator f2855c = new AccelerateInterpolator();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f2858i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f2859j = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float[] f2862m = {0.0f, 0.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float[] f2863n = {0.0f, 0.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f2864o = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0034a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f2873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f2874d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f2880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f2881k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f2875e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f2879i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f2876f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f2877g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2878h = 0;

        C0034a() {
        }

        private float e(long j10) {
            long j11 = this.f2875e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f2879i;
            if (j12 < 0 || j10 < j12) {
                return a.e((j10 - j11) / this.f2871a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f2880j;
            return (1.0f - f10) + (f10 * a.e((j10 - j12) / this.f2881k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f2876f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f2876f;
            this.f2876f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f2877g = (int) (this.f2873c * f10);
            this.f2878h = (int) (f10 * this.f2874d);
        }

        public int b() {
            return this.f2877g;
        }

        public int c() {
            return this.f2878h;
        }

        public int d() {
            float f10 = this.f2873c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f2874d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f2879i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2879i + ((long) this.f2881k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2881k = a.f((int) (jCurrentAnimationTimeMillis - this.f2875e), 0, this.f2872b);
            this.f2880j = e(jCurrentAnimationTimeMillis);
            this.f2879i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f2872b = i10;
        }

        public void k(int i10) {
            this.f2871a = i10;
        }

        public void l(float f10, float f11) {
            this.f2873c = f10;
            this.f2874d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2875e = jCurrentAnimationTimeMillis;
            this.f2879i = -1L;
            this.f2876f = jCurrentAnimationTimeMillis;
            this.f2880j = 0.5f;
            this.f2877g = 0;
            this.f2878h = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f2868s) {
                if (aVar.f2866q) {
                    aVar.f2866q = false;
                    aVar.f2854a.m();
                }
                C0034a c0034a = a.this.f2854a;
                if (c0034a.h() || !a.this.u()) {
                    a.this.f2868s = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f2867r) {
                    aVar2.f2867r = false;
                    aVar2.c();
                }
                c0034a.a();
                a.this.j(c0034a.b(), c0034a.c());
                y0.b0(a.this.f2856e, this);
            }
        }
    }

    public a(View view) {
        this.f2856e = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f2853v);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f2858i[i10], f11, this.f2859j[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f2862m[i10];
        float f14 = this.f2863n[i10];
        float f15 = this.f2864o[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f2860k;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f2868s && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f2855c.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f2855c.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f2866q) {
            this.f2868s = false;
        } else {
            this.f2854a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f2857h == null) {
            this.f2857h = new b();
        }
        this.f2868s = true;
        this.f2866q = true;
        if (this.f2865p || (i10 = this.f2861l) <= 0) {
            this.f2857h.run();
        } else {
            y0.c0(this.f2856e, this.f2857h, i10);
        }
        this.f2865p = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2856e.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f2861l = i10;
        return this;
    }

    public a l(int i10) {
        this.f2860k = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f2869t && !z10) {
            i();
        }
        this.f2869t = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f2859j;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f2864o;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f2869t) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    i();
                }
            }
            return !this.f2870u && this.f2868s;
        }
        this.f2867r = true;
        this.f2865p = false;
        this.f2854a.l(d(0, motionEvent.getX(), view.getWidth(), this.f2856e.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f2856e.getHeight()));
        if (!this.f2868s && u()) {
            v();
        }
        if (this.f2870u) {
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f2863n;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f2854a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f2854a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f2858i;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f2862m;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0034a c0034a = this.f2854a;
        int iF = c0034a.f();
        int iD = c0034a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
