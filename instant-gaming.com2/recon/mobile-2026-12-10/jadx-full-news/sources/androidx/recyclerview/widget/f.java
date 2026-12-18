package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f4429e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f4432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f4433i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f4425a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4430f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f4431g = 0;

    f() {
    }

    boolean a(RecyclerView.z zVar) {
        int i10 = this.f4427c;
        return i10 >= 0 && i10 < zVar.b();
    }

    View b(RecyclerView.v vVar) {
        View viewO = vVar.o(this.f4427c);
        this.f4427c += this.f4428d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f4426b + ", mCurrentPosition=" + this.f4427c + ", mItemDirection=" + this.f4428d + ", mLayoutDirection=" + this.f4429e + ", mStartLine=" + this.f4430f + ", mEndLine=" + this.f4431g + '}';
    }
}
