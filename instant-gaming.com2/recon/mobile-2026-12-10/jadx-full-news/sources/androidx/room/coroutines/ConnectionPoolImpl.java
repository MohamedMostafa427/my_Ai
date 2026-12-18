package androidx.room.coroutines;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.k;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.s2;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionPoolImpl implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z1.c f4607a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pool f4608c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Pool f4609e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ThreadLocal f4610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f4611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f4612j;

    public ConnectionPoolImpl(final z1.c driver, final String fileName) {
        k.f(driver, "driver");
        k.f(fileName, "fileName");
        this.f4610h = new ThreadLocal();
        this.f4611i = new AtomicBoolean(false);
        v8.a.C0257a c0257a = v8.a.f17750c;
        this.f4612j = v8.c.o(30, DurationUnit.SECONDS);
        this.f4607a = driver;
        Pool pool = new Pool(1, new m8.a() { // from class: androidx.room.coroutines.e
            @Override // m8.a
            public final Object invoke() {
                return ConnectionPoolImpl.e(driver, fileName);
            }
        });
        this.f4608c = pool;
        this.f4609e = pool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z1.b e(z1.c cVar, String str) {
        return cVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z1.b f(z1.c cVar, String str) throws Exception {
        z1.b bVarA = cVar.a(str);
        z1.a.a(bVarA, "PRAGMA query_only = 1");
        return bVarA;
    }

    private final boolean isClosed() {
        return this.f4611i.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z1.b k(z1.c cVar, String str) {
        return cVar.a(str);
    }

    private final kotlin.coroutines.d n(PooledConnectionImpl pooledConnectionImpl) {
        return new a(pooledConnectionImpl).f(u1.d.a(this.f4610h, pooledConnectionImpl));
    }

    private final Void o(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append('\n');
        sb.append('\n');
        sb.append("Writer pool:");
        sb.append('\n');
        this.f4609e.c(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        this.f4608c.c(sb);
        z1.a.b(5, sb.toString());
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.coroutines.b, java.lang.AutoCloseable
    public void close() {
        if (this.f4611i.compareAndSet(false, true)) {
            this.f4608c.b();
            this.f4609e.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0194 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #3 {all -> 0x01a5, blocks: (B:88:0x018e, B:90:0x0194), top: B:117:0x018e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, androidx.room.coroutines.PooledConnectionImpl] */
    /* JADX WARN: Type inference failed for: r14v4 */
    @Override // androidx.room.coroutines.b
    public Object g0(boolean z10, p pVar, e8.c cVar) throws Throwable {
        ConnectionPoolImpl$useConnection$1 connectionPoolImpl$useConnection$1;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        Pool pool;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Pool pool2;
        kotlin.coroutines.d dVar;
        ConnectionPoolImpl connectionPoolImpl;
        p pVar2;
        Ref$ObjectRef ref$ObjectRef4;
        ConnectionPoolImpl connectionPoolImpl2;
        boolean z11;
        Ref$ObjectRef ref$ObjectRef5;
        ConnectionPoolImpl connectionPoolImpl3;
        ?? pooledConnectionImpl;
        PooledConnectionImpl pooledConnectionImpl2;
        boolean z12 = z10;
        p pVar3 = pVar;
        if (cVar instanceof ConnectionPoolImpl$useConnection$1) {
            connectionPoolImpl$useConnection$1 = (ConnectionPoolImpl$useConnection$1) cVar;
            int i10 = connectionPoolImpl$useConnection$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                connectionPoolImpl$useConnection$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, cVar);
            }
        } else {
            connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, cVar);
        }
        Object objG = connectionPoolImpl$useConnection$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = connectionPoolImpl$useConnection$1.label;
        boolean z13 = true;
        try {
            if (i11 == 0) {
                kotlin.d.b(objG);
                if (isClosed()) {
                    z1.a.b(21, "Connection pool is closed");
                    throw new KotlinNothingValueException();
                }
                PooledConnectionImpl pooledConnectionImplC = (PooledConnectionImpl) this.f4610h.get();
                if (pooledConnectionImplC == null) {
                    a aVar = (a) connectionPoolImpl$useConnection$1.getContext().a(a.f4640c);
                    pooledConnectionImplC = aVar != null ? aVar.c() : null;
                }
                if (pooledConnectionImplC == null) {
                    Pool pool3 = z12 ? this.f4608c : this.f4609e;
                    ref$ObjectRef = new Ref$ObjectRef();
                    try {
                        kotlin.coroutines.d context = connectionPoolImpl$useConnection$1.getContext();
                        ref$ObjectRef2 = new Ref$ObjectRef();
                        try {
                            long j10 = this.f4612j;
                            ConnectionPoolImpl$acquireWithTimeout$2 connectionPoolImpl$acquireWithTimeout$2 = new ConnectionPoolImpl$acquireWithTimeout$2(ref$ObjectRef2, pool3, null);
                            connectionPoolImpl$useConnection$1.L$0 = this;
                            connectionPoolImpl$useConnection$1.L$1 = pVar3;
                            connectionPoolImpl$useConnection$1.L$2 = pool3;
                            connectionPoolImpl$useConnection$1.L$3 = ref$ObjectRef;
                            connectionPoolImpl$useConnection$1.L$4 = context;
                            connectionPoolImpl$useConnection$1.L$5 = ref$ObjectRef2;
                            connectionPoolImpl$useConnection$1.Z$0 = z12;
                            connectionPoolImpl$useConnection$1.label = 3;
                            if (s2.d(j10, connectionPoolImpl$acquireWithTimeout$2, connectionPoolImpl$useConnection$1) != objF) {
                                ref$ObjectRef3 = ref$ObjectRef;
                                pool2 = pool3;
                                dVar = context;
                                pVar2 = pVar3;
                                ref$ObjectRef4 = ref$ObjectRef2;
                                connectionPoolImpl2 = this;
                                Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef4;
                                z11 = z12;
                                ref$ObjectRef5 = ref$ObjectRef3;
                                connectionPoolImpl3 = connectionPoolImpl2;
                                ref$ObjectRef2 = ref$ObjectRef6;
                                th = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ref$ObjectRef3 = ref$ObjectRef;
                            pool2 = pool3;
                            dVar = context;
                            connectionPoolImpl = this;
                            p pVar4 = pVar3;
                            z11 = z12;
                            ref$ObjectRef5 = ref$ObjectRef3;
                            connectionPoolImpl3 = connectionPoolImpl;
                            pVar2 = pVar4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        pool = pool3;
                        throw th;
                    }
                } else {
                    if (!z12 && pooledConnectionImplC.l()) {
                        z1.a.b(1, "Cannot upgrade connection from reader to writer");
                        throw new KotlinNothingValueException();
                    }
                    if (connectionPoolImpl$useConnection$1.getContext().a(a.f4640c) == null) {
                        kotlin.coroutines.d dVarN = n(pooledConnectionImplC);
                        ConnectionPoolImpl$useConnection$2 connectionPoolImpl$useConnection$2 = new ConnectionPoolImpl$useConnection$2(pVar3, pooledConnectionImplC, null);
                        connectionPoolImpl$useConnection$1.label = 1;
                        Object objG2 = kotlinx.coroutines.g.g(dVarN, connectionPoolImpl$useConnection$2, connectionPoolImpl$useConnection$1);
                        if (objG2 != objF) {
                            return objG2;
                        }
                    } else {
                        connectionPoolImpl$useConnection$1.label = 2;
                        Object objInvoke = pVar3.invoke(pooledConnectionImplC, connectionPoolImpl$useConnection$1);
                        if (objInvoke != objF) {
                            return objInvoke;
                        }
                    }
                }
                return objF;
            }
            if (i11 == 1) {
                kotlin.d.b(objG);
                return objG;
            }
            if (i11 == 2) {
                kotlin.d.b(objG);
                return objG;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$ObjectRef5 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$1;
                pool = (Pool) connectionPoolImpl$useConnection$1.L$0;
                try {
                    kotlin.d.b(objG);
                    try {
                        pooledConnectionImpl2 = (PooledConnectionImpl) ref$ObjectRef5.element;
                        if (pooledConnectionImpl2 != null) {
                            pooledConnectionImpl2.n();
                            pooledConnectionImpl2.k().n();
                            pool.d(pooledConnectionImpl2.k());
                        }
                    } catch (Throwable unused) {
                    }
                    return objG;
                } catch (Throwable th4) {
                    th = th4;
                    ref$ObjectRef = ref$ObjectRef5;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        try {
                            PooledConnectionImpl pooledConnectionImpl3 = (PooledConnectionImpl) ref$ObjectRef.element;
                            if (pooledConnectionImpl3 == null) {
                                throw th5;
                            }
                            pooledConnectionImpl3.n();
                            pooledConnectionImpl3.k().n();
                            pool.d(pooledConnectionImpl3.k());
                            throw th5;
                        } catch (Throwable th6) {
                            z7.a.a(th, th6);
                            throw th5;
                        }
                    }
                }
            }
            z12 = connectionPoolImpl$useConnection$1.Z$0;
            ref$ObjectRef4 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$5;
            dVar = (kotlin.coroutines.d) connectionPoolImpl$useConnection$1.L$4;
            ref$ObjectRef3 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$3;
            pool2 = (Pool) connectionPoolImpl$useConnection$1.L$2;
            pVar2 = (p) connectionPoolImpl$useConnection$1.L$1;
            connectionPoolImpl2 = (ConnectionPoolImpl) connectionPoolImpl$useConnection$1.L$0;
            try {
                kotlin.d.b(objG);
                Ref$ObjectRef ref$ObjectRef7 = ref$ObjectRef4;
                z11 = z12;
                ref$ObjectRef5 = ref$ObjectRef3;
                connectionPoolImpl3 = connectionPoolImpl2;
                ref$ObjectRef2 = ref$ObjectRef7;
                th = null;
            } catch (Throwable th7) {
                th = th7;
                ref$ObjectRef2 = ref$ObjectRef4;
                pVar3 = pVar2;
                connectionPoolImpl = connectionPoolImpl2;
                p pVar5 = pVar3;
                z11 = z12;
                ref$ObjectRef5 = ref$ObjectRef3;
                connectionPoolImpl3 = connectionPoolImpl;
                pVar2 = pVar5;
            }
            Pair pairA = z7.g.a(ref$ObjectRef2.element, th);
            g gVar = (g) pairA.a();
            Throwable th8 = (Throwable) pairA.b();
            if (gVar != null) {
                g gVarK = gVar.k(dVar);
                if (connectionPoolImpl3.f4608c == connectionPoolImpl3.f4609e || !z11) {
                    z13 = false;
                }
                pooledConnectionImpl = new PooledConnectionImpl(gVarK, z13);
            } else {
                pooledConnectionImpl = 0;
            }
            ref$ObjectRef5.element = pooledConnectionImpl;
            if (th8 instanceof TimeoutCancellationException) {
                connectionPoolImpl3.o(z11);
                throw new KotlinNothingValueException();
            }
            if (th8 != null) {
                throw th8;
            }
            if (pooledConnectionImpl == 0) {
                throw new IllegalArgumentException("Required value was null.");
            }
            kotlin.coroutines.d dVarN2 = connectionPoolImpl3.n(pooledConnectionImpl);
            ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$4 = new ConnectionPoolImpl$useConnection$4(pVar2, ref$ObjectRef5, null);
            connectionPoolImpl$useConnection$1.L$0 = pool2;
            connectionPoolImpl$useConnection$1.L$1 = ref$ObjectRef5;
            connectionPoolImpl$useConnection$1.L$2 = null;
            connectionPoolImpl$useConnection$1.L$3 = null;
            connectionPoolImpl$useConnection$1.L$4 = null;
            connectionPoolImpl$useConnection$1.L$5 = null;
            connectionPoolImpl$useConnection$1.label = 4;
            objG = kotlinx.coroutines.g.g(dVarN2, connectionPoolImpl$useConnection$4, connectionPoolImpl$useConnection$1);
            if (objG != objF) {
                pool = pool2;
                pooledConnectionImpl2 = (PooledConnectionImpl) ref$ObjectRef5.element;
                if (pooledConnectionImpl2 != null) {
                    pooledConnectionImpl2.n();
                    pooledConnectionImpl2.k().n();
                    pool.d(pooledConnectionImpl2.k());
                }
                return objG;
            }
            return objF;
        } catch (Throwable th9) {
            th = th9;
            pool = pool2;
            ref$ObjectRef = ref$ObjectRef5;
            th = th;
            throw th;
        }
    }

    public ConnectionPoolImpl(final z1.c driver, final String fileName, int i10, int i11) {
        k.f(driver, "driver");
        k.f(fileName, "fileName");
        this.f4610h = new ThreadLocal();
        this.f4611i = new AtomicBoolean(false);
        v8.a.C0257a c0257a = v8.a.f17750c;
        this.f4612j = v8.c.o(30, DurationUnit.SECONDS);
        if (i10 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i11 > 0) {
            this.f4607a = driver;
            this.f4608c = new Pool(i10, new m8.a() { // from class: androidx.room.coroutines.c
                @Override // m8.a
                public final Object invoke() {
                    return ConnectionPoolImpl.f(driver, fileName);
                }
            });
            this.f4609e = new Pool(i11, new m8.a() { // from class: androidx.room.coroutines.d
                @Override // m8.a
                public final Object invoke() {
                    return ConnectionPoolImpl.k(driver, fileName);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
