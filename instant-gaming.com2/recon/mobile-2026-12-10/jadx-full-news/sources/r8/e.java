package r8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a8.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17140a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17141c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17142e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17143h;

    public e(int i10, int i11, int i12) {
        this.f17140a = i12;
        this.f17141c = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f17142e = z10;
        this.f17143h = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f17142e;
    }

    @Override // a8.i
    public int nextInt() {
        int i10 = this.f17143h;
        if (i10 != this.f17141c) {
            this.f17143h = this.f17140a + i10;
            return i10;
        }
        if (!this.f17142e) {
            throw new NoSuchElementException();
        }
        this.f17142e = false;
        return i10;
    }
}
