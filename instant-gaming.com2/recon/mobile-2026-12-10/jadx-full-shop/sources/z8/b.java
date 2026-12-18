package z8;

import kotlinx.coroutines.h0;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f18847m = new b();

    private b() {
        super(i.f18859c, i.f18860d, i.f18861e, i.f18857a);
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= i.f18859c ? l.b(this, str) : super.H0(i10, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "Dispatchers.Default";
    }
}
