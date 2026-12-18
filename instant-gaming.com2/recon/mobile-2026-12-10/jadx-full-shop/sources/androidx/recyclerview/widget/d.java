package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import com.google.android.gms.common.ConnectionResult;
import com.google.firebase.perf.util.Constants;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d extends RecyclerView.n implements RecyclerView.s {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.t C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f4376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f4377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f4380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f4381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f4386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f4387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f4388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f4389p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f4392s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f4399z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4390q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4391r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f4393t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4394u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4395v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4396w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f4397x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f4398y = new int[2];

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.q(500);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            d.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4402a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4402a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4402a) {
                this.f4402a = false;
                return;
            }
            if (((Float) d.this.f4399z.getAnimatedValue()).floatValue() == 0.0f) {
                d dVar = d.this;
                dVar.A = 0;
                dVar.y(0);
            } else {
                d dVar2 = d.this;
                dVar2.A = 2;
                dVar2.v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class C0054d implements ValueAnimator.AnimatorUpdateListener {
        C0054d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            d.this.f4376c.setAlpha(iFloatValue);
            d.this.f4377d.setAlpha(iFloatValue);
            d.this.v();
        }
    }

    d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4399z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f4376c = stateListDrawable;
        this.f4377d = drawable;
        this.f4380g = stateListDrawable2;
        this.f4381h = drawable2;
        this.f4378e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f4379f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f4382i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f4383j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f4374a = i11;
        this.f4375b = i12;
        stateListDrawable.setAlpha(Constants.MAX_HOST_LENGTH);
        drawable.setAlpha(Constants.MAX_HOST_LENGTH);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new C0054d());
        j(recyclerView);
    }

    private void C(float f10) {
        int[] iArrP = p();
        float fMax = Math.max(iArrP[0], Math.min(iArrP[1], f10));
        if (Math.abs(this.f4385l - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f4386m, fMax, iArrP, this.f4392s.computeVerticalScrollRange(), this.f4392s.computeVerticalScrollOffset(), this.f4391r);
        if (iX != 0) {
            this.f4392s.scrollBy(0, iX);
        }
        this.f4386m = fMax;
    }

    private void k() {
        this.f4392s.removeCallbacks(this.B);
    }

    private void l() {
        this.f4392s.removeItemDecoration(this);
        this.f4392s.removeOnItemTouchListener(this);
        this.f4392s.removeOnScrollListener(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f4391r;
        int i11 = this.f4382i;
        int i12 = i10 - i11;
        int i13 = this.f4388o;
        int i14 = this.f4387n;
        int i15 = i13 - (i14 / 2);
        this.f4380g.setBounds(0, 0, i14, i11);
        this.f4381h.setBounds(0, 0, this.f4390q, this.f4383j);
        canvas.translate(0.0f, i12);
        this.f4381h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f4380g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void n(Canvas canvas) {
        int i10 = this.f4390q;
        int i11 = this.f4378e;
        int i12 = i10 - i11;
        int i13 = this.f4385l;
        int i14 = this.f4384k;
        int i15 = i13 - (i14 / 2);
        this.f4376c.setBounds(0, 0, i11, i14);
        this.f4377d.setBounds(0, 0, this.f4379f, this.f4391r);
        if (!s()) {
            canvas.translate(i12, 0.0f);
            this.f4377d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f4376c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f4377d.draw(canvas);
        canvas.translate(this.f4378e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f4376c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f4378e, -i15);
    }

    private int[] o() {
        int[] iArr = this.f4398y;
        int i10 = this.f4375b;
        iArr[0] = i10;
        iArr[1] = this.f4390q - i10;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f4397x;
        int i10 = this.f4375b;
        iArr[0] = i10;
        iArr[1] = this.f4391r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrO = o();
        float fMax = Math.max(iArrO[0], Math.min(iArrO[1], f10));
        if (Math.abs(this.f4388o - fMax) < 2.0f) {
            return;
        }
        int iX = x(this.f4389p, fMax, iArrO, this.f4392s.computeHorizontalScrollRange(), this.f4392s.computeHorizontalScrollOffset(), this.f4390q);
        if (iX != 0) {
            this.f4392s.scrollBy(iX, 0);
        }
        this.f4389p = fMax;
    }

    private boolean s() {
        return y0.z(this.f4392s) == 1;
    }

    private void w(int i10) {
        k();
        this.f4392s.postDelayed(this.B, i10);
    }

    private int x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void z() {
        this.f4392s.addItemDecoration(this);
        this.f4392s.addOnItemTouchListener(this);
        this.f4392s.addOnScrollListener(this.C);
    }

    public void A() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f4399z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f4399z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f4399z.setDuration(500L);
        this.f4399z.setStartDelay(0L);
        this.f4399z.start();
    }

    void B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f4392s.computeVerticalScrollRange();
        int i12 = this.f4391r;
        this.f4393t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f4374a;
        int iComputeHorizontalScrollRange = this.f4392s.computeHorizontalScrollRange();
        int i13 = this.f4390q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f4374a;
        this.f4394u = z10;
        boolean z11 = this.f4393t;
        if (!z11 && !z10) {
            if (this.f4395v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f4385l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f4384k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f4394u) {
            float f11 = i13;
            this.f4388o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f4387n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f4395v;
        if (i14 == 0 || i14 == 1) {
            y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f4395v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            boolean zT = t(motionEvent.getX(), motionEvent.getY());
            if (zU || zT) {
                if (zT) {
                    this.f4396w = 1;
                    this.f4389p = (int) motionEvent.getX();
                } else if (zU) {
                    this.f4396w = 2;
                    this.f4386m = (int) motionEvent.getY();
                }
                y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f4395v == 2) {
            this.f4386m = 0.0f;
            this.f4389p = 0.0f;
            y(1);
            this.f4396w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f4395v == 2) {
            A();
            if (this.f4396w == 1) {
                r(motionEvent.getX());
            }
            if (this.f4396w == 2) {
                C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f4395v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        boolean zT = t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zU && !zT)) {
            return false;
        }
        if (zT) {
            this.f4396w = 1;
            this.f4389p = (int) motionEvent.getX();
        } else if (zU) {
            this.f4396w = 2;
            this.f4386m = (int) motionEvent.getY();
        }
        y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
        if (this.f4390q != this.f4392s.getWidth() || this.f4391r != this.f4392s.getHeight()) {
            this.f4390q = this.f4392s.getWidth();
            this.f4391r = this.f4392s.getHeight();
            y(0);
        } else if (this.A != 0) {
            if (this.f4393t) {
                n(canvas);
            }
            if (this.f4394u) {
                m(canvas);
            }
        }
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4392s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            l();
        }
        this.f4392s = recyclerView;
        if (recyclerView != null) {
            z();
        }
    }

    void q(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f4399z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f4399z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f4399z.setDuration(i10);
        this.f4399z.start();
    }

    boolean t(float f10, float f11) {
        if (f11 < this.f4391r - this.f4382i) {
            return false;
        }
        int i10 = this.f4388o;
        int i11 = this.f4387n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    boolean u(float f10, float f11) {
        if (s()) {
            if (f10 > this.f4378e) {
                return false;
            }
        } else if (f10 < this.f4390q - this.f4378e) {
            return false;
        }
        int i10 = this.f4385l;
        int i11 = this.f4384k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    void v() {
        this.f4392s.invalidate();
    }

    void y(int i10) {
        if (i10 == 2 && this.f4395v != 2) {
            this.f4376c.setState(D);
            k();
        }
        if (i10 == 0) {
            v();
        } else {
            A();
        }
        if (this.f4395v == 2 && i10 != 2) {
            this.f4376c.setState(E);
            w(1200);
        } else if (i10 == 1) {
            w(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.f4395v = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void c(boolean z10) {
    }
}
