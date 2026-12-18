package androidx.room;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ObservedTableStates {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReentrantLock f4507a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f4508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f4509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4510d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum ObserveOp {
        NO_OP,
        ADD,
        REMOVE;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4515i = kotlin.enums.a.a(a());
    }

    public ObservedTableStates(int i10) {
        this.f4508b = new long[i10];
        this.f4509c = new boolean[i10];
    }

    public final void a() {
        ReentrantLock reentrantLock = this.f4507a;
        reentrantLock.lock();
        try {
            this.f4510d = true;
            z7.m mVar = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ObserveOp[] b() {
        ObserveOp observeOp;
        ReentrantLock reentrantLock = this.f4507a;
        reentrantLock.lock();
        try {
            if (!this.f4510d) {
                return null;
            }
            this.f4510d = false;
            int length = this.f4508b.length;
            ObserveOp[] observeOpArr = new ObserveOp[length];
            int i10 = 0;
            boolean z10 = false;
            while (i10 < length) {
                boolean z11 = true;
                boolean z12 = this.f4508b[i10] > 0;
                boolean[] zArr = this.f4509c;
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
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f4507a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f4508b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    z10 = true;
                    this.f4510d = true;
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
        kotlin.jvm.internal.j.f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f4507a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f4508b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    z10 = true;
                    this.f4510d = true;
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
        ReentrantLock reentrantLock = this.f4507a;
        reentrantLock.lock();
        try {
            kotlin.collections.e.v(this.f4509c, false, 0, 0, 6, null);
            this.f4510d = true;
            z7.m mVar = z7.m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
