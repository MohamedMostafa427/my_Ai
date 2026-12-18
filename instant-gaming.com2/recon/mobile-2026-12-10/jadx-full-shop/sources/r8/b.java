package r8;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends a8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17146a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17147c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17148e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17149h;

    public b(char c10, char c11, int i10) {
        this.f17146a = i10;
        this.f17147c = c11;
        boolean z10 = false;
        if (i10 <= 0 ? j.g(c10, c11) >= 0 : j.g(c10, c11) <= 0) {
            z10 = true;
        }
        this.f17148e = z10;
        this.f17149h = z10 ? c10 : c11;
    }

    @Override // a8.f
    public char b() {
        int i10 = this.f17149h;
        if (i10 != this.f17147c) {
            this.f17149h = this.f17146a + i10;
        } else {
            if (!this.f17148e) {
                throw new NoSuchElementException();
            }
            this.f17148e = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f17148e;
    }
}
