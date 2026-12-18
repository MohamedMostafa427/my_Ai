package z8;

import kotlinx.coroutines.h0;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f18831m = new b();

    private b() {
        super(i.f18843c, i.f18844d, i.f18845e, i.f18841a);
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= i.f18843c ? l.b(this, str) : super.H0(i10, str);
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
