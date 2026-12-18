package r8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends a8.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17156a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17157c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17158e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17159h;

    public e(int i10, int i11, int i12) {
        this.f17156a = i12;
        this.f17157c = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f17158e = z10;
        this.f17159h = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f17158e;
    }

    @Override // a8.i
    public int nextInt() {
        int i10 = this.f17159h;
        if (i10 != this.f17157c) {
            this.f17159h = this.f17156a + i10;
            return i10;
        }
        if (!this.f17158e) {
            throw new NoSuchElementException();
        }
        this.f17158e = false;
        return i10;
    }
}
