package kotlinx.coroutines.sync;

import x8.a0;
import x8.d0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f15334a = d0.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a0 f15335b = new a0("PERMIT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a0 f15336c = new a0("TAKEN");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a0 f15337d = new a0("BROKEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a0 f15338e = new a0("CANCELLED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f15339f = d0.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    public static final b9.e a(int i10, int i11) {
        return new d(i10, i11);
    }

    public static /* synthetic */ b9.e b(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return a(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f j(long j10, f fVar) {
        return new f(j10, fVar, 0);
    }
}
