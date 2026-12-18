package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f4454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f4455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.t f4456c = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f4457a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i10) {
            super.a(recyclerView, i10);
            if (i10 == 0 && this.f4457a) {
                this.f4457a = false;
                n.this.j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f4457a = true;
        }
    }

    private void e() {
        this.f4454a.removeOnScrollListener(this.f4456c);
        this.f4454a.setOnFlingListener(null);
    }

    private void h() {
        if (this.f4454a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f4454a.addOnScrollListener(this.f4456c);
        this.f4454a.setOnFlingListener(this);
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
        RecyclerView.o layoutManager = this.f4454a.getLayoutManager();
        if (layoutManager == null || this.f4454a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f4454a.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && i(layoutManager, i10, i11);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4454a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            e();
        }
        this.f4454a = recyclerView;
        if (recyclerView != null) {
            h();
            this.f4455b = new Scroller(this.f4454a.getContext(), new DecelerateInterpolator());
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
        RecyclerView recyclerView = this.f4454a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f4454a.smoothScrollBy(i10, iArrC[1]);
    }
}
