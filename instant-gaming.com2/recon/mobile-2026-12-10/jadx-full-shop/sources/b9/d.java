package b9;

import x8.a0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f6213a = new a0("NO_OWNER");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f6214b = new a0("ALREADY_LOCKED_BY_OWNER");

    public static final a a(boolean z10) {
        return new kotlinx.coroutines.sync.c(z10);
    }

    public static /* synthetic */ a b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return a(z10);
    }
}
