package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final ThreadLocal f4410i = new ThreadLocal();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static Comparator f4411j = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f4413c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f4414e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f4412a = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f4415h = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f4423d;
            if ((recyclerView == null) != (cVar2.f4423d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f4420a;
            if (z10 != cVar2.f4420a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f4421b - cVar.f4421b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f4422c - cVar2.f4422c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f4418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4419d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f4419d;
            int i13 = i12 * 2;
            int[] iArr = this.f4418c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f4418c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f4418c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f4418c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f4419d++;
        }

        void b() {
            int[] iArr = this.f4418c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4419d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f4419d = 0;
            int[] iArr = this.f4418c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.y0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.p()) {
                    oVar.u(recyclerView.mAdapter.d(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.t(this.f4416a, this.f4417b, recyclerView.mState, this);
            }
            int i10 = this.f4419d;
            if (i10 > oVar.f4208m) {
                oVar.f4208m = i10;
                oVar.f4209n = z10;
                recyclerView.mRecycler.K();
            }
        }

        boolean d(int i10) {
            if (this.f4418c != null) {
                int i11 = this.f4419d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f4418c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f4416a = i10;
            this.f4417b = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f4423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4424e;

        c() {
        }

        public void a() {
            this.f4420a = false;
            this.f4421b = 0;
            this.f4422c = 0;
            this.f4423d = null;
            this.f4424e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f4412a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f4412a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f4419d;
            }
        }
        this.f4415h.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f4412a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f4416a) + Math.abs(bVar.f4417b);
                for (int i14 = 0; i14 < bVar.f4419d * 2; i14 += 2) {
                    if (i12 >= this.f4415h.size()) {
                        cVar = new c();
                        this.f4415h.add(cVar);
                    } else {
                        cVar = (c) this.f4415h.get(i12);
                    }
                    int[] iArr = bVar.f4418c;
                    int i15 = iArr[i14 + 1];
                    cVar.f4420a = i15 <= iAbs;
                    cVar.f4421b = iAbs;
                    cVar.f4422c = i15;
                    cVar.f4423d = recyclerView2;
                    cVar.f4424e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f4415h, f4411j);
    }

    private void c(c cVar, long j10) {
        RecyclerView.c0 c0VarI = i(cVar.f4423d, cVar.f4424e, cVar.f4420a ? Long.MAX_VALUE : j10);
        if (c0VarI == null || c0VarI.f4163b == null || !c0VarI.s() || c0VarI.t()) {
            return;
        }
        h((RecyclerView) c0VarI.f4163b.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f4415h.size(); i10++) {
            c cVar = (c) this.f4415h.get(i10);
            if (cVar.f4423d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.mChildHelper.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i11));
            if (childViewHolderInt.f4164c == i10 && !childViewHolderInt.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.c(recyclerView, true);
        if (bVar.f4419d != 0) {
            try {
                l0.m.a("RV Nested Prefetch");
                recyclerView.mState.f(recyclerView.mAdapter);
                for (int i10 = 0; i10 < bVar.f4419d * 2; i10 += 2) {
                    i(recyclerView, bVar.f4418c[i10], j10);
                }
                l0.m.b();
            } catch (Throwable th) {
                l0.m.b();
                throw th;
            }
        }
    }

    private RecyclerView.c0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.c0 c0VarI = vVar.I(i10, false, j10);
            if (c0VarI != null) {
                if (!c0VarI.s() || c0VarI.t()) {
                    vVar.a(c0VarI, false);
                } else {
                    vVar.B(c0VarI.f4162a);
                }
            }
            return c0VarI;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f4412a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f4413c == 0) {
            this.f4413c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f4412a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            l0.m.a("RV Prefetch");
            if (!this.f4412a.isEmpty()) {
                int size = this.f4412a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f4412a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f4414e);
                }
            }
        } finally {
            this.f4413c = 0L;
            l0.m.b();
        }
    }
}
