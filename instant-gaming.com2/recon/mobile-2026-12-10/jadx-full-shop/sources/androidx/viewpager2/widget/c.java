package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewPager2 f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f5248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f5249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f5253h;

    c(ViewPager2 viewPager2, e eVar, RecyclerView recyclerView) {
        this.f5246a = viewPager2;
        this.f5247b = eVar;
        this.f5248c = recyclerView;
    }

    private void a(long j10, int i10, float f10, float f11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f5253h, j10, i10, f10, f11, 0);
        this.f5249d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void c() {
        VelocityTracker velocityTracker = this.f5249d;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.f5249d = VelocityTracker.obtain();
            this.f5250e = ViewConfiguration.get(this.f5246a.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    boolean b() {
        if (this.f5247b.i()) {
            return false;
        }
        this.f5252g = 0;
        this.f5251f = 0;
        this.f5253h = SystemClock.uptimeMillis();
        c();
        this.f5247b.m();
        if (!this.f5247b.k()) {
            this.f5248c.stopScroll();
        }
        a(this.f5253h, 0, 0.0f, 0.0f);
        return true;
    }

    boolean d() {
        if (!this.f5247b.j()) {
            return false;
        }
        this.f5247b.o();
        VelocityTracker velocityTracker = this.f5249d;
        velocityTracker.computeCurrentVelocity(1000, this.f5250e);
        if (this.f5248c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.f5246a.snapToPage();
        return true;
    }

    boolean e(float f10) {
        if (!this.f5247b.j()) {
            return false;
        }
        float f11 = this.f5251f - f10;
        this.f5251f = f11;
        int iRound = Math.round(f11 - this.f5252g);
        this.f5252g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z10 = this.f5246a.getOrientation() == 0;
        int i10 = z10 ? iRound : 0;
        int i11 = z10 ? 0 : iRound;
        float f12 = z10 ? this.f5251f : 0.0f;
        float f13 = z10 ? 0.0f : this.f5251f;
        this.f5248c.scrollBy(i10, i11);
        a(jUptimeMillis, 2, f12, f13);
        return true;
    }

    boolean f() {
        return this.f5247b.j();
    }
}
