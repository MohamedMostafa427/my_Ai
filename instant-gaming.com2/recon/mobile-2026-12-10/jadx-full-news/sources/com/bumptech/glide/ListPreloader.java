package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import java.util.List;
import java.util.Queue;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {
    private int lastEnd;
    private int lastStart;
    private final int maxPreload;
    private final b preloadDimensionProvider;
    private final a preloadModelProvider;
    private final d preloadTargetQueue;
    private final h requestManager;
    private int totalItemCount;
    private int lastFirstVisible = -1;
    private boolean isIncreasing = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue f6596a;

        d(int i10) {
            this.f6596a = l.g(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f6596a.offer(new c());
            }
        }

        public c a(int i10, int i11) {
            c cVar = (c) this.f6596a.poll();
            this.f6596a.offer(cVar);
            cVar.f6594c = i10;
            cVar.f6593a = i11;
            return cVar;
        }
    }

    public ListPreloader(h hVar, a aVar, b bVar, int i10) {
        this.requestManager = hVar;
        this.maxPreload = i10;
        this.preloadTargetQueue = new d(i10 + 1);
    }

    private void cancelAll() {
        for (int i10 = 0; i10 < this.preloadTargetQueue.f6596a.size(); i10++) {
            this.requestManager.k(this.preloadTargetQueue.a(0, 0));
        }
    }

    private void preload(int i10, boolean z10) {
        if (this.isIncreasing != z10) {
            this.isIncreasing = z10;
            cancelAll();
        }
        preload(i10, (z10 ? this.maxPreload : -this.maxPreload) + i10);
    }

    private void preloadAdapterPosition(List<T> list, int i10, boolean z10) {
        int size = list.size();
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                preloadItem(list.get(i11), i10, i11);
            }
            return;
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            preloadItem(list.get(i12), i10, i12);
        }
    }

    private void preloadItem(T t10, int i10, int i11) {
        if (t10 != null) {
            throw null;
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        if (this.totalItemCount == 0 && i12 == 0) {
            return;
        }
        this.totalItemCount = i12;
        int i13 = this.lastFirstVisible;
        if (i10 > i13) {
            preload(i11 + i10, true);
        } else if (i10 < i13) {
            preload(i10, false);
        }
        this.lastFirstVisible = i10;
    }

    private void preload(int i10, int i11) {
        int iMin;
        int iMax;
        if (i10 < i11) {
            iMax = Math.max(this.lastEnd, i10);
            iMin = i11;
        } else {
            iMin = Math.min(this.lastStart, i10);
            iMax = i11;
        }
        int iMin2 = Math.min(this.totalItemCount, iMin);
        int iMin3 = Math.min(this.totalItemCount, Math.max(0, iMax));
        if (i10 < i11) {
            if (iMin3 < iMin2) {
                throw null;
            }
        } else if (iMin2 - 1 >= iMin3) {
            throw null;
        }
        this.lastStart = iMin3;
        this.lastEnd = iMin2;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c implements m3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6593a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6594c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private l3.b f6595e;

        c() {
        }

        @Override // m3.d
        public void c(m3.c cVar) {
            cVar.d(this.f6594c, this.f6593a);
        }

        @Override // m3.d
        public l3.b h() {
            return this.f6595e;
        }

        @Override // m3.d
        public void j(l3.b bVar) {
            this.f6595e = bVar;
        }

        @Override // i3.l
        public void onDestroy() {
        }

        @Override // i3.l
        public void onStart() {
        }

        @Override // i3.l
        public void onStop() {
        }

        @Override // m3.d
        public void a(m3.c cVar) {
        }

        @Override // m3.d
        public void d(Drawable drawable) {
        }

        @Override // m3.d
        public void e(Drawable drawable) {
        }

        @Override // m3.d
        public void i(Drawable drawable) {
        }

        @Override // m3.d
        public void g(Object obj, n3.b bVar) {
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i10) {
    }
}
