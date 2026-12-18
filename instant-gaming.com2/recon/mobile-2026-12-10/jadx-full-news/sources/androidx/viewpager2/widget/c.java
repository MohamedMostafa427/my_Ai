package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewPager2 f5251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f5253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f5254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f5258h;

    c(ViewPager2 viewPager2, e eVar, RecyclerView recyclerView) {
        this.f5251a = viewPager2;
        this.f5252b = eVar;
        this.f5253c = recyclerView;
    }

    private void a(long j10, int i10, float f10, float f11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f5258h, j10, i10, f10, f11, 0);
        this.f5254d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void c() {
        VelocityTracker velocityTracker = this.f5254d;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.f5254d = VelocityTracker.obtain();
            this.f5255e = ViewConfiguration.get(this.f5251a.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    boolean b() {
        if (this.f5252b.i()) {
            return false;
        }
        this.f5257g = 0;
        this.f5256f = 0;
        this.f5258h = SystemClock.uptimeMillis();
        c();
        this.f5252b.m();
        if (!this.f5252b.k()) {
            this.f5253c.stopScroll();
        }
        a(this.f5258h, 0, 0.0f, 0.0f);
        return true;
    }

    boolean d() {
        if (!this.f5252b.j()) {
            return false;
        }
        this.f5252b.o();
        VelocityTracker velocityTracker = this.f5254d;
        velocityTracker.computeCurrentVelocity(1000, this.f5255e);
        if (this.f5253c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.f5251a.snapToPage();
        return true;
    }

    boolean e(float f10) {
        if (!this.f5252b.j()) {
            return false;
        }
        float f11 = this.f5256f - f10;
        this.f5256f = f11;
        int iRound = Math.round(f11 - this.f5257g);
        this.f5257g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z10 = this.f5251a.getOrientation() == 0;
        int i10 = z10 ? iRound : 0;
        int i11 = z10 ? 0 : iRound;
        float f12 = z10 ? this.f5256f : 0.0f;
        float f13 = z10 ? 0.0f : this.f5256f;
        this.f5253c.scrollBy(i10, i11);
        a(jUptimeMillis, 2, f12, f13);
        return true;
    }

    boolean f() {
        return this.f5252b.j();
    }
}
