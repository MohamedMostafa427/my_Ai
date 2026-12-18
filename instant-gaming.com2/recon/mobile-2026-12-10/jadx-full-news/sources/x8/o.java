package x8;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f18570e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f18571f = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f18572g = AtomicLongFieldUpdater.newUpdater(o.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f18573h = new a0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f18577d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | ((long) i10);
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18578a;

        public b(int i10) {
            this.f18578a = i10;
        }
    }

    public o(int i10, boolean z10) {
        this.f18574a = i10;
        this.f18575b = z10;
        int i11 = i10 - 1;
        this.f18576c = i11;
        this.f18577d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final o b(long j10) {
        o oVar = new o(this.f18574a * 2, this.f18575b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f18576c;
            if ((i10 & i12) == (i12 & i11)) {
                f18572g.set(oVar, f18570e.d(j10, 1152921504606846976L));
                return oVar;
            }
            Object bVar = f().get(this.f18576c & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            oVar.f().set(oVar.f18576c & i10, bVar);
            i10++;
        }
    }

    private final o c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18571f;
        while (true) {
            o oVar = (o) atomicReferenceFieldUpdater.get(this);
            if (oVar != null) {
                return oVar;
            }
            androidx.concurrent.futures.a.a(f18571f, this, null, b(j10));
        }
    }

    private final o e(int i10, Object obj) {
        Object obj2 = f().get(this.f18576c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f18578a != i10) {
            return null;
        }
        f().set(i10 & this.f18576c, obj);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f18577d;
    }

    private final long k() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18572g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final o n(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18572g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return l();
            }
        } while (!f18572g.compareAndSet(this, j10, f18570e.b(j10, i11)));
        f().set(this.f18576c & i12, null);
        return null;
    }

    public final int a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18572g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f18570e.a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f18576c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f18575b && f().get(i11 & i12) != null) {
                int i13 = this.f18574a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f18572g.compareAndSet(this, j10, f18570e.c(j10, (i11 + 1) & 1073741823))) {
                f().set(i11 & i12, obj);
                o oVarE = this;
                while ((f18572g.get(oVarE) & 1152921504606846976L) != 0 && (oVarE = oVarE.l().e(i11, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18572g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    public final int g() {
        long j10 = f18572g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    public final boolean j() {
        long j10 = f18572g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    public final o l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18572g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f18573h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.f18576c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = f().get(this.f18576c & i10);
            if (obj == null) {
                if (this.f18575b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (f18572g.compareAndSet(this, j10, f18570e.b(j10, i12))) {
                    f().set(this.f18576c & i10, null);
                    return obj;
                }
                if (this.f18575b) {
                    o oVarN = this;
                    do {
                        oVarN = oVarN.n(i10, i12);
                    } while (oVarN != null);
                    return obj;
                }
            }
        }
    }
}
