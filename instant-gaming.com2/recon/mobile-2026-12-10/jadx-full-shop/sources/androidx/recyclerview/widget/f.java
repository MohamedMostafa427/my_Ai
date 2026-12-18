package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f4423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f4424e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f4427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f4428i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f4420a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4425f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f4426g = 0;

    f() {
    }

    boolean a(RecyclerView.z zVar) {
        int i10 = this.f4422c;
        return i10 >= 0 && i10 < zVar.b();
    }

    View b(RecyclerView.v vVar) {
        View viewO = vVar.o(this.f4422c);
        this.f4422c += this.f4423d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f4421b + ", mCurrentPosition=" + this.f4422c + ", mItemDirection=" + this.f4423d + ", mLayoutDirection=" + this.f4424e + ", mStartLine=" + this.f4425f + ", mEndLine=" + this.f4426g + '}';
    }
}
