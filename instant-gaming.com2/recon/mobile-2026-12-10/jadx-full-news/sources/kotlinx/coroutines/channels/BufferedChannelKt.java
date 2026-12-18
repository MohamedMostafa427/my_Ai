package kotlinx.coroutines.channels;

import x8.a0;
import x8.d0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BufferedChannelKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i f15093a = new i(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15094b = d0.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f15095c = d0.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f15096d = new a0("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a0 f15097e = new a0("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a0 f15098f = new a0("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a0 f15099g = new a0("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a0 f15100h = new a0("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a0 f15101i = new a0("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a0 f15102j = new a0("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a0 f15103k = new a0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a0 f15104l = new a0("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a0 f15105m = new a0("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final a0 f15106n = new a0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a0 f15107o = new a0("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a0 f15108p = new a0("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final a0 f15109q = new a0("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a0 f15110r = new a0("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a0 f15111s = new a0("NO_CLOSE_CAUSE");

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(kotlinx.coroutines.l lVar, Object obj, m8.q qVar) {
        Object objC = lVar.c(obj, null, qVar);
        if (objC == null) {
            return false;
        }
        lVar.w(objC);
        return true;
    }

    static /* synthetic */ boolean C(kotlinx.coroutines.l lVar, Object obj, m8.q qVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            qVar = null;
        }
        return B(lVar, obj, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i x(long j10, i iVar) {
        return new i(j10, iVar, iVar.y(), 0);
    }

    public static final s8.e y() {
        return BufferedChannelKt$createSegmentFunction$1.f15112a;
    }

    public static final a0 z() {
        return f15104l;
    }
}
