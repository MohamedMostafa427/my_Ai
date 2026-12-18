package b9;

import x8.a0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f6218a = new a0("NO_OWNER");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f6219b = new a0("ALREADY_LOCKED_BY_OWNER");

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
