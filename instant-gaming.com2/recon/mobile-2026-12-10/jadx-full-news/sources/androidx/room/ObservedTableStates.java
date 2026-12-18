package androidx.room;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ObservedTableStates {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f4512a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f4513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f4514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4515d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum ObserveOp {
        NO_OP,
        ADD,
        REMOVE;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4520i = kotlin.enums.a.a(a());
    }

    public ObservedTableStates(int i10) {
        this.f4513b = new long[i10];
        this.f4514c = new boolean[i10];
    }

    public final void a() {
        ReentrantLock reentrantLock = this.f4512a;
        reentrantLock.lock();
        try {
            this.f4515d = true;
            z7.m mVar = z7.m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ObserveOp[] b() {
        ObserveOp observeOp;
        ReentrantLock reentrantLock = this.f4512a;
        reentrantLock.lock();
        try {
            if (!this.f4515d) {
                return null;
            }
            this.f4515d = false;
            int length = this.f4513b.length;
            ObserveOp[] observeOpArr = new ObserveOp[length];
            int i10 = 0;
            boolean z10 = false;
            while (i10 < length) {
                boolean z11 = true;
                boolean z12 = this.f4513b[i10] > 0;
                boolean[] zArr = this.f4514c;
                if (z12 != zArr[i10]) {
                    zArr[i10] = z12;
                    observeOp = z12 ? ObserveOp.ADD : ObserveOp.REMOVE;
                } else {
                    z11 = z10;
                    observeOp = ObserveOp.NO_OP;
                }
                observeOpArr[i10] = observeOp;
                i10++;
                z10 = z11;
            }
            return z10 ? observeOpArr : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c(int[] tableIds) {
        kotlin.jvm.internal.k.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f4512a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f4513b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    z10 = true;
                    this.f4515d = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean d(int[] tableIds) {
        kotlin.jvm.internal.k.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f4512a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f4513b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    z10 = true;
                    this.f4515d = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e() {
        ReentrantLock reentrantLock = this.f4512a;
        reentrantLock.lock();
        try {
            kotlin.collections.e.v(this.f4514c, false, 0, 0, 6, null);
            this.f4515d = true;
            z7.m mVar = z7.m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
