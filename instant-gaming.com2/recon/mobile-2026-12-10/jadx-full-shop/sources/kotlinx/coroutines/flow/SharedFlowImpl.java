package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.channels.BufferOverflow;
import x8.a0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class SharedFlowImpl extends kotlinx.coroutines.flow.internal.a implements k, kotlinx.coroutines.flow.b, kotlinx.coroutines.flow.internal.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f15202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f15203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BufferOverflow f15204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object[] f15205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f15206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f15207m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f15208n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f15209o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SharedFlowImpl f15210a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15211c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f15212e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final e8.c f15213h;

        public a(SharedFlowImpl sharedFlowImpl, long j10, Object obj, e8.c cVar) {
            this.f15210a = sharedFlowImpl;
            this.f15211c = j10;
            this.f15212e = obj;
            this.f15213h = cVar;
        }

        @Override // kotlinx.coroutines.a1
        public void d() {
            this.f15210a.w(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15214a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15214a = iArr;
        }
    }

    public SharedFlowImpl(int i10, int i11, BufferOverflow bufferOverflow) {
        this.f15202h = i10;
        this.f15203i = i11;
        this.f15204j = bufferOverflow;
    }

    private final void C() {
        Object[] objArr = this.f15205k;
        kotlin.jvm.internal.j.c(objArr);
        o.f(objArr, I(), null);
        this.f15208n--;
        long jI = I() + 1;
        if (this.f15206l < jI) {
            this.f15206l = jI;
        }
        if (this.f15207m < jI) {
            z(jI);
        }
    }

    static /* synthetic */ Object D(SharedFlowImpl sharedFlowImpl, Object obj, e8.c cVar) throws Throwable {
        if (sharedFlowImpl.O(obj)) {
            return z7.m.f18844a;
        }
        Object objE = sharedFlowImpl.E(obj, cVar);
        return objE == kotlin.coroutines.intrinsics.a.f() ? objE : z7.m.f18844a;
    }

    private final Object E(Object obj, e8.c cVar) throws Throwable {
        Throwable th;
        e8.c[] cVarArrG;
        a aVar;
        kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        e8.c[] cVarArrG2 = kotlinx.coroutines.flow.internal.b.f15236a;
        synchronized (this) {
            try {
                if (P(obj)) {
                    try {
                        Result.a aVar2 = Result.f14944a;
                        nVar.resumeWith(Result.b(z7.m.f18844a));
                        cVarArrG = G(cVarArrG2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, I() + ((long) M()), obj, nVar);
                        F(aVar);
                        this.f15209o++;
                        if (this.f15203i == 0) {
                            cVarArrG2 = G(cVarArrG2);
                        }
                        cVarArrG = cVarArrG2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    kotlinx.coroutines.p.a(nVar, aVar);
                }
                for (e8.c cVar2 : cVarArrG) {
                    if (cVar2 != null) {
                        Result.a aVar3 = Result.f14944a;
                        cVar2.resumeWith(Result.b(z7.m.f18844a));
                    }
                }
                Object objY = nVar.y();
                if (objY == kotlin.coroutines.intrinsics.a.f()) {
                    kotlin.coroutines.jvm.internal.f.c(cVar);
                }
                return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18844a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(Object obj) {
        int iM = M();
        Object[] objArrN = this.f15205k;
        if (objArrN == null) {
            objArrN = N(null, 0, 2);
        } else if (iM >= objArrN.length) {
            objArrN = N(objArrN, iM, objArrN.length * 2);
        }
        o.f(objArrN, I() + ((long) iM), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [e8.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final e8.c[] G(e8.c[] cVarArr) {
        kotlinx.coroutines.flow.internal.c[] cVarArr2;
        p pVar;
        e8.c cVar;
        int length = cVarArr.length;
        if (((kotlinx.coroutines.flow.internal.a) this).f15234c != 0 && (cVarArr2 = ((kotlinx.coroutines.flow.internal.a) this).f15233a) != null) {
            int length2 = cVarArr2.length;
            int i10 = 0;
            cVarArr = cVarArr;
            while (i10 < length2) {
                kotlinx.coroutines.flow.internal.c cVar2 = cVarArr2[i10];
                if (cVar2 != null && (cVar = (pVar = (p) cVar2).f15253b) != null && R(pVar) >= 0) {
                    int length3 = cVarArr.length;
                    cVarArr = cVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) cVarArr, Math.max(2, cVarArr.length * 2));
                        kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(...)");
                        cVarArr = objArrCopyOf;
                    }
                    ((e8.c[]) cVarArr)[length] = cVar;
                    pVar.f15253b = null;
                    length++;
                }
                i10++;
                cVarArr = cVarArr;
            }
        }
        return (e8.c[]) cVarArr;
    }

    private final long H() {
        return I() + ((long) this.f15208n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long I() {
        return Math.min(this.f15207m, this.f15206l);
    }

    private final Object J(long j10) {
        Object[] objArr = this.f15205k;
        kotlin.jvm.internal.j.c(objArr);
        Object objE = o.e(objArr, j10);
        return objE instanceof a ? ((a) objE).f15212e : objE;
    }

    private final long K() {
        return I() + ((long) this.f15208n) + ((long) this.f15209o);
    }

    private final int L() {
        return (int) ((I() + ((long) this.f15208n)) - this.f15206l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int M() {
        return this.f15208n + this.f15209o;
    }

    private final Object[] N(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f15205k = objArr2;
        if (objArr != null) {
            long jI = I();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jI;
                o.f(objArr2, j10, o.e(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P(Object obj) {
        if (j() == 0) {
            return Q(obj);
        }
        if (this.f15208n >= this.f15203i && this.f15207m <= this.f15206l) {
            int i10 = b.f15214a[this.f15204j.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        F(obj);
        int i11 = this.f15208n + 1;
        this.f15208n = i11;
        if (i11 > this.f15203i) {
            C();
        }
        if (L() > this.f15202h) {
            T(this.f15206l + 1, this.f15207m, H(), K());
        }
        return true;
    }

    private final boolean Q(Object obj) {
        if (this.f15202h == 0) {
            return true;
        }
        F(obj);
        int i10 = this.f15208n + 1;
        this.f15208n = i10;
        if (i10 > this.f15202h) {
            C();
        }
        this.f15207m = I() + ((long) this.f15208n);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long R(p pVar) {
        long j10 = pVar.f15252a;
        if (j10 >= H() && (this.f15203i > 0 || j10 > I() || this.f15209o == 0)) {
            return -1L;
        }
        return j10;
    }

    private final Object S(p pVar) {
        Object obj;
        e8.c[] cVarArrU = kotlinx.coroutines.flow.internal.b.f15236a;
        synchronized (this) {
            try {
                long jR = R(pVar);
                if (jR < 0) {
                    obj = o.f15251a;
                } else {
                    long j10 = pVar.f15252a;
                    Object objJ = J(jR);
                    pVar.f15252a = jR + 1;
                    cVarArrU = U(j10);
                    obj = objJ;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e8.c cVar : cVarArrU) {
            if (cVar != null) {
                Result.a aVar = Result.f14944a;
                cVar.resumeWith(Result.b(z7.m.f18844a));
            }
        }
        return obj;
    }

    private final void T(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jI = I(); jI < jMin; jI++) {
            Object[] objArr = this.f15205k;
            kotlin.jvm.internal.j.c(objArr);
            o.f(objArr, jI, null);
        }
        this.f15206l = j10;
        this.f15207m = j11;
        this.f15208n = (int) (j12 - jMin);
        this.f15209o = (int) (j13 - j12);
    }

    private final Object v(p pVar, e8.c cVar) {
        kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        synchronized (this) {
            try {
                if (R(pVar) < 0) {
                    pVar.f15253b = nVar;
                } else {
                    Result.a aVar = Result.f14944a;
                    nVar.resumeWith(Result.b(z7.m.f18844a));
                }
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objY = nVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(a aVar) {
        synchronized (this) {
            if (aVar.f15211c < I()) {
                return;
            }
            Object[] objArr = this.f15205k;
            kotlin.jvm.internal.j.c(objArr);
            if (o.e(objArr, aVar.f15211c) != aVar) {
                return;
            }
            o.f(objArr, aVar.f15211c, o.f15251a);
            x();
            z7.m mVar = z7.m.f18844a;
        }
    }

    private final void x() {
        if (this.f15203i != 0 || this.f15209o > 1) {
            Object[] objArr = this.f15205k;
            kotlin.jvm.internal.j.c(objArr);
            while (this.f15209o > 0 && o.e(objArr, (I() + ((long) M())) - 1) == o.f15251a) {
                this.f15209o--;
                o.f(objArr, I() + ((long) M()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, kotlinx.coroutines.flow.c] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.flow.internal.a] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlinx.coroutines.flow.SharedFlowImpl] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.c] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlinx.coroutines.flow.p] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.flow.p] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object y(kotlinx.coroutines.flow.SharedFlowImpl r8, kotlinx.coroutines.flow.c r9, e8.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.SharedFlowImpl$collect$1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.SharedFlowImpl$collect$1 r0 = (kotlinx.coroutines.flow.SharedFlowImpl$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.SharedFlowImpl$collect$1 r0 = new kotlinx.coroutines.flow.SharedFlowImpl$collect$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.f()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L77
            r8 = 1
            if (r2 == r8) goto L61
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.u1 r8 = (kotlinx.coroutines.u1) r8
            java.lang.Object r9 = r0.L$2
            kotlinx.coroutines.flow.p r9 = (kotlinx.coroutines.flow.p) r9
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.c r2 = (kotlinx.coroutines.flow.c) r2
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.SharedFlowImpl r5 = (kotlinx.coroutines.flow.SharedFlowImpl) r5
            kotlin.d.b(r10)     // Catch: java.lang.Throwable -> L42
        L3e:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L8f
        L42:
            r8 = move-exception
            goto Lc4
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.u1 r8 = (kotlinx.coroutines.u1) r8
            java.lang.Object r9 = r0.L$2
            kotlinx.coroutines.flow.p r9 = (kotlinx.coroutines.flow.p) r9
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.c r2 = (kotlinx.coroutines.flow.c) r2
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.SharedFlowImpl r5 = (kotlinx.coroutines.flow.SharedFlowImpl) r5
            kotlin.d.b(r10)     // Catch: java.lang.Throwable -> L42
            goto L92
        L61:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            kotlinx.coroutines.flow.p r9 = (kotlinx.coroutines.flow.p) r9
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.flow.c r8 = (kotlinx.coroutines.flow.c) r8
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.SharedFlowImpl r2 = (kotlinx.coroutines.flow.SharedFlowImpl) r2
            kotlin.d.b(r10)     // Catch: java.lang.Throwable -> L74
            r10 = r8
            r8 = r2
            goto L83
        L74:
            r8 = move-exception
            r5 = r2
            goto Lc4
        L77:
            kotlin.d.b(r10)
            kotlinx.coroutines.flow.internal.c r10 = r8.f()
            kotlinx.coroutines.flow.p r10 = (kotlinx.coroutines.flow.p) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L83:
            kotlin.coroutines.d r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.u1$b r5 = kotlinx.coroutines.u1.f15361f     // Catch: java.lang.Throwable -> Lc1
            kotlin.coroutines.d$b r2 = r2.a(r5)     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.u1 r2 = (kotlinx.coroutines.u1) r2     // Catch: java.lang.Throwable -> Lc1
        L8f:
            r5 = r8
            r8 = r2
            r2 = r10
        L92:
            java.lang.Object r10 = r5.S(r9)     // Catch: java.lang.Throwable -> L42
            x8.a0 r6 = kotlinx.coroutines.flow.o.f15251a     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto Lab
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L42
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L42
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L42
            r0.L$3 = r8     // Catch: java.lang.Throwable -> L42
            r0.label = r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r5.v(r9, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L92
            goto Lc0
        Lab:
            if (r8 == 0) goto Lb0
            kotlinx.coroutines.w1.f(r8)     // Catch: java.lang.Throwable -> L42
        Lb0:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L42
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L42
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L42
            r0.L$3 = r8     // Catch: java.lang.Throwable -> L42
            r0.label = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L3e
        Lc0:
            return r1
        Lc1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lc4:
            r5.i(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.y(kotlinx.coroutines.flow.SharedFlowImpl, kotlinx.coroutines.flow.c, e8.c):java.lang.Object");
    }

    private final void z(long j10) {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        if (((kotlinx.coroutines.flow.internal.a) this).f15234c != 0 && (cVarArr = ((kotlinx.coroutines.flow.internal.a) this).f15233a) != null) {
            for (kotlinx.coroutines.flow.internal.c cVar : cVarArr) {
                if (cVar != null) {
                    p pVar = (p) cVar;
                    long j11 = pVar.f15252a;
                    if (j11 >= 0 && j11 < j10) {
                        pVar.f15252a = j10;
                    }
                }
            }
        }
        this.f15207m = j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public p g() {
        return new p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public p[] h(int i10) {
        return new p[i10];
    }

    public boolean O(Object obj) {
        int i10;
        boolean z10;
        e8.c[] cVarArrG = kotlinx.coroutines.flow.internal.b.f15236a;
        synchronized (this) {
            if (P(obj)) {
                cVarArrG = G(cVarArrG);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (e8.c cVar : cVarArrG) {
            if (cVar != null) {
                Result.a aVar = Result.f14944a;
                cVar.resumeWith(Result.b(z7.m.f18844a));
            }
        }
        return z10;
    }

    public final e8.c[] U(long j10) {
        long j11;
        long j12;
        long j13;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        if (j10 > this.f15207m) {
            return kotlinx.coroutines.flow.internal.b.f15236a;
        }
        long jI = I();
        long j14 = ((long) this.f15208n) + jI;
        if (this.f15203i == 0 && this.f15209o > 0) {
            j14++;
        }
        if (((kotlinx.coroutines.flow.internal.a) this).f15234c != 0 && (cVarArr = ((kotlinx.coroutines.flow.internal.a) this).f15233a) != null) {
            for (kotlinx.coroutines.flow.internal.c cVar : cVarArr) {
                if (cVar != null) {
                    long j15 = ((p) cVar).f15252a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f15207m) {
            return kotlinx.coroutines.flow.internal.b.f15236a;
        }
        long jH = H();
        int iMin = j() > 0 ? Math.min(this.f15209o, this.f15203i - ((int) (jH - j14))) : this.f15209o;
        e8.c[] cVarArr2 = kotlinx.coroutines.flow.internal.b.f15236a;
        long j16 = ((long) this.f15209o) + jH;
        if (iMin > 0) {
            cVarArr2 = new e8.c[iMin];
            Object[] objArr = this.f15205k;
            kotlin.jvm.internal.j.c(objArr);
            j13 = 1;
            long j17 = jH;
            int i10 = 0;
            while (true) {
                if (jH >= j16) {
                    j11 = jI;
                    j12 = j14;
                    jH = j17;
                    break;
                }
                Object objE = o.e(objArr, jH);
                j11 = jI;
                a0 a0Var = o.f15251a;
                if (objE != a0Var) {
                    kotlin.jvm.internal.j.d(objE, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objE;
                    int i11 = i10 + 1;
                    j12 = j14;
                    cVarArr2[i10] = aVar.f15213h;
                    o.f(objArr, jH, a0Var);
                    o.f(objArr, j17, aVar.f15212e);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jH = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jH++;
                jI = j11;
                j14 = j12;
            }
        } else {
            j11 = jI;
            j12 = j14;
            j13 = 1;
        }
        e8.c[] cVarArr3 = cVarArr2;
        int i12 = (int) (jH - j11);
        long j19 = j() == 0 ? jH : j12;
        long jMax = Math.max(this.f15206l, jH - ((long) Math.min(this.f15202h, i12)));
        if (this.f15203i == 0 && jMax < j16) {
            Object[] objArr2 = this.f15205k;
            kotlin.jvm.internal.j.c(objArr2);
            if (kotlin.jvm.internal.j.a(o.e(objArr2, jMax), o.f15251a)) {
                jH += j13;
                jMax += j13;
            }
        }
        T(jMax, j19, jH, j16);
        x();
        return !(cVarArr3.length == 0) ? G(cVarArr3) : cVarArr3;
    }

    public final long V() {
        long j10 = this.f15206l;
        if (j10 < this.f15207m) {
            this.f15207m = j10;
        }
        return j10;
    }

    @Override // kotlinx.coroutines.flow.n, kotlinx.coroutines.flow.b
    public Object a(c cVar, e8.c cVar2) {
        return y(this, cVar, cVar2);
    }

    @Override // kotlinx.coroutines.flow.internal.j
    public kotlinx.coroutines.flow.b c(kotlin.coroutines.d dVar, int i10, BufferOverflow bufferOverflow) {
        return o.d(this, dVar, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.k, kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        return D(this, obj, cVar);
    }
}
