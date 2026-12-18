package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f4450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.t f4451c = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4452a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            super.a(recyclerView, i10);
            if (i10 == 0 && this.f4452a) {
                this.f4452a = false;
                n.this.j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f4452a = true;
        }
    }

    private void e() {
        this.f4449a.removeOnScrollListener(this.f4451c);
        this.f4449a.setOnFlingListener(null);
    }

    private void h() {
        if (this.f4449a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f4449a.addOnScrollListener(this.f4451c);
        this.f4449a.setOnFlingListener(this);
    }

    private boolean i(RecyclerView.o oVar, int i10, int i11) {
        RecyclerView.y yVarD;
        int iG;
        if (!(oVar instanceof RecyclerView.y.b) || (yVarD = d(oVar)) == null || (iG = g(oVar, i10, i11)) == -1) {
            return false;
        }
        yVarD.p(iG);
        oVar.N1(yVarD);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public boolean a(int i10, int i11) {
        RecyclerView.o layoutManager = this.f4449a.getLayoutManager();
        if (layoutManager == null || this.f4449a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f4449a.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && i(layoutManager, i10, i11);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4449a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            e();
        }
        this.f4449a = recyclerView;
        if (recyclerView != null) {
            h();
            this.f4450b = new Scroller(this.f4449a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public abstract int[] c(RecyclerView.o oVar, View view);

    protected abstract RecyclerView.y d(RecyclerView.o oVar);

    public abstract View f(RecyclerView.o oVar);

    public abstract int g(RecyclerView.o oVar, int i10, int i11);

    void j() {
        RecyclerView.o layoutManager;
        View viewF;
        RecyclerView recyclerView = this.f4449a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f4449a.smoothScrollBy(i10, iArrC[1]);
    }
}
