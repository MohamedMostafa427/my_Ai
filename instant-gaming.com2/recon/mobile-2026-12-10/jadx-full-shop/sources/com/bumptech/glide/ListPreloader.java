package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import java.util.List;
import java.util.Queue;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue f6609a;

        d(int i10) {
            this.f6609a = l.g(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f6609a.offer(new c());
            }
        }

        public c a(int i10, int i11) {
            c cVar = (c) this.f6609a.poll();
            this.f6609a.offer(cVar);
            cVar.f6607c = i10;
            cVar.f6606a = i11;
            return cVar;
        }
    }

    public ListPreloader(h hVar, a aVar, b bVar, int i10) {
        this.requestManager = hVar;
        this.maxPreload = i10;
        this.preloadTargetQueue = new d(i10 + 1);
    }

    private void cancelAll() {
        for (int i10 = 0; i10 < this.preloadTargetQueue.f6609a.size(); i10++) {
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements m3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6606a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6607c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private l3.b f6608e;

        c() {
        }

        @Override // m3.d
        public void c(m3.c cVar) {
            cVar.d(this.f6607c, this.f6606a);
        }

        @Override // m3.d
        public l3.b h() {
            return this.f6608e;
        }

        @Override // m3.d
        public void j(l3.b bVar) {
            this.f6608e = bVar;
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
