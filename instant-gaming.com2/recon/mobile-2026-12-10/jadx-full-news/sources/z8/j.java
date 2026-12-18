package z8;

import kotlinx.coroutines.h0;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class j extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f18847e = new j();

    private j() {
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= i.f18844d ? l.b(this, str) : super.H0(i10, str);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        b.f18831m.L0(runnable, true, false);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        b.f18831m.L0(runnable, true, true);
    }
}
