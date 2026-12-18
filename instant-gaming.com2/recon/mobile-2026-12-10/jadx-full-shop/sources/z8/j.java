package z8;

import kotlinx.coroutines.h0;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class j extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f18863e = new j();

    private j() {
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        l.a(i10);
        return i10 >= i.f18860d ? l.b(this, str) : super.H0(i10, str);
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        b.f18847m.L0(runnable, true, false);
    }

    @Override // kotlinx.coroutines.h0
    public void y0(kotlin.coroutines.d dVar, Runnable runnable) {
        b.f18847m.L0(runnable, true, true);
    }
}
