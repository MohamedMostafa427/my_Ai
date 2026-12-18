package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x8.a0 f15245a = new x8.a0("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x8.a0 f15246b = new x8.a0("CLOSED_EMPTY");

    public static final long c(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j10 * 1000000;
    }
}
