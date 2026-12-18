package l5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f15490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15492e;

    public i(long j10, long j11) {
        this.f15490c = null;
        this.f15491d = 0;
        this.f15492e = 1;
        this.f15488a = j10;
        this.f15489b = j11;
    }

    static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        iVar.f15491d = valueAnimator.getRepeatCount();
        iVar.f15492e = valueAnimator.getRepeatMode();
        return iVar;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(f());
            valueAnimator.setRepeatMode(g());
        }
    }

    public long c() {
        return this.f15488a;
    }

    public long d() {
        return this.f15489b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f15490c;
        return timeInterpolator != null ? timeInterpolator : a.f15475b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (c() == iVar.c() && d() == iVar.d() && f() == iVar.f() && g() == iVar.g()) {
            return e().getClass().equals(iVar.e().getClass());
        }
        return false;
    }

    public int f() {
        return this.f15491d;
    }

    public int g() {
        return this.f15492e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f15491d = 0;
        this.f15492e = 1;
        this.f15488a = j10;
        this.f15489b = j11;
        this.f15490c = timeInterpolator;
    }
}
