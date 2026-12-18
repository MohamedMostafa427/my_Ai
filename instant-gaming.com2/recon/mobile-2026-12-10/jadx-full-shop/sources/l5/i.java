package l5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f15506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15508e;

    public i(long j10, long j11) {
        this.f15506c = null;
        this.f15507d = 0;
        this.f15508e = 1;
        this.f15504a = j10;
        this.f15505b = j11;
    }

    static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        iVar.f15507d = valueAnimator.getRepeatCount();
        iVar.f15508e = valueAnimator.getRepeatMode();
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
        return this.f15504a;
    }

    public long d() {
        return this.f15505b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f15506c;
        return timeInterpolator != null ? timeInterpolator : a.f15491b;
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
        return this.f15507d;
    }

    public int g() {
        return this.f15508e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f15507d = 0;
        this.f15508e = 1;
        this.f15504a = j10;
        this.f15505b = j11;
        this.f15506c = timeInterpolator;
    }
}
