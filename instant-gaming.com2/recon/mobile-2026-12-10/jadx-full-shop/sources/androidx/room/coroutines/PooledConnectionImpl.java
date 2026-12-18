package androidx.room.coroutines;

import android.database.SQLException;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Transactor;
import androidx.room.h0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import m8.l;
import m8.p;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class PooledConnectionImpl implements Transactor, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f4624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.collections.d f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f4627d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a implements z1.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z1.d f4628a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f4629c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ PooledConnectionImpl f4630e;

        public a(PooledConnectionImpl pooledConnectionImpl, z1.d delegate) {
            j.f(delegate, "delegate");
            this.f4630e = pooledConnectionImpl;
            this.f4628a = delegate;
            this.f4629c = u1.d.b();
        }

        @Override // z1.d
        public boolean A0() {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.A0();
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public void L(int i10, String value) {
            j.f(value, "value");
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.L(i10, value);
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public String b0(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.b0(i10);
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d, java.lang.AutoCloseable
        public void close() {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.close();
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public void g(int i10, double d10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.g(i10, d10);
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public byte[] getBlob(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.getBlob(i10);
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public int getColumnCount() {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.getColumnCount();
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public String getColumnName(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.getColumnName(i10);
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public long getLong(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.getLong(i10);
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public boolean isNull(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                return this.f4628a.isNull(i10);
            }
            z1.a.b(21, "Attempted to use statement on a different thread");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public void j(int i10, long j10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.j(i10, j10);
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public void l(int i10, byte[] value) {
            j.f(value, "value");
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.l(i10, value);
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public void m(int i10) {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.m(i10);
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }

        @Override // z1.d
        public void reset() {
            if (this.f4630e.m()) {
                z1.a.b(21, "Statement is recycled");
                throw new KotlinNothingValueException();
            }
            if (this.f4629c == u1.d.b()) {
                this.f4628a.reset();
            } else {
                z1.a.b(21, "Attempted to use statement on a different thread");
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class b implements h0, h {
        public b() {
        }

        @Override // androidx.room.o
        public Object a(String str, l lVar, e8.c cVar) {
            return PooledConnectionImpl.this.a(str, lVar, cVar);
        }

        @Override // androidx.room.coroutines.h
        public z1.b d() {
            return PooledConnectionImpl.this.d();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4633b;

        public c(int i10, boolean z10) {
            this.f4632a = i10;
            this.f4633b = z10;
        }

        public final int a() {
            return this.f4632a;
        }

        public final boolean b() {
            return this.f4633b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4634a;

        static {
            int[] iArr = new int[Transactor.SQLiteTransactionType.values().length];
            try {
                iArr[Transactor.SQLiteTransactionType.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Transactor.SQLiteTransactionType.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4634a = iArr;
        }
    }

    public PooledConnectionImpl(g delegate, boolean z10) {
        j.f(delegate, "delegate");
        this.f4624a = delegate;
        this.f4625b = z10;
        this.f4626c = new kotlin.collections.d();
        this.f4627d = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Transactor.SQLiteTransactionType sQLiteTransactionType, e8.c cVar) throws Throwable {
        PooledConnectionImpl$beginTransaction$1 pooledConnectionImpl$beginTransaction$1;
        b9.a aVar;
        PooledConnectionImpl pooledConnectionImpl;
        if (cVar instanceof PooledConnectionImpl$beginTransaction$1) {
            pooledConnectionImpl$beginTransaction$1 = (PooledConnectionImpl$beginTransaction$1) cVar;
            int i10 = pooledConnectionImpl$beginTransaction$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                pooledConnectionImpl$beginTransaction$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, cVar);
            }
        } else {
            pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, cVar);
        }
        Object obj = pooledConnectionImpl$beginTransaction$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = pooledConnectionImpl$beginTransaction$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            aVar = this.f4624a;
            pooledConnectionImpl$beginTransaction$1.L$0 = this;
            pooledConnectionImpl$beginTransaction$1.L$1 = sQLiteTransactionType;
            pooledConnectionImpl$beginTransaction$1.L$2 = aVar;
            pooledConnectionImpl$beginTransaction$1.label = 1;
            if (aVar.f(null, pooledConnectionImpl$beginTransaction$1) == objF) {
                return objF;
            }
            pooledConnectionImpl = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b9.a aVar2 = (b9.a) pooledConnectionImpl$beginTransaction$1.L$2;
            Transactor.SQLiteTransactionType sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) pooledConnectionImpl$beginTransaction$1.L$1;
            pooledConnectionImpl = (PooledConnectionImpl) pooledConnectionImpl$beginTransaction$1.L$0;
            kotlin.d.b(obj);
            aVar = aVar2;
            sQLiteTransactionType = sQLiteTransactionType2;
        }
        try {
            int size = pooledConnectionImpl.f4626c.size();
            if (pooledConnectionImpl.f4626c.isEmpty()) {
                int i12 = d.f4634a[sQLiteTransactionType.ordinal()];
                if (i12 == 1) {
                    z1.a.a(pooledConnectionImpl.f4624a, "BEGIN DEFERRED TRANSACTION");
                } else if (i12 == 2) {
                    z1.a.a(pooledConnectionImpl.f4624a, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z1.a.a(pooledConnectionImpl.f4624a, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                z1.a.a(pooledConnectionImpl.f4624a, "SAVEPOINT '" + size + '\'');
            }
            pooledConnectionImpl.f4626c.addLast(new c(size, false));
            m mVar = m.f18844a;
            aVar.e(null);
            return mVar;
        } catch (Throwable th) {
            aVar.e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z10, e8.c cVar) throws Throwable {
        PooledConnectionImpl$endTransaction$1 pooledConnectionImpl$endTransaction$1;
        PooledConnectionImpl pooledConnectionImpl;
        b9.a aVar;
        if (cVar instanceof PooledConnectionImpl$endTransaction$1) {
            pooledConnectionImpl$endTransaction$1 = (PooledConnectionImpl$endTransaction$1) cVar;
            int i10 = pooledConnectionImpl$endTransaction$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                pooledConnectionImpl$endTransaction$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, cVar);
            }
        } else {
            pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, cVar);
        }
        Object obj = pooledConnectionImpl$endTransaction$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = pooledConnectionImpl$endTransaction$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            g gVar = this.f4624a;
            pooledConnectionImpl$endTransaction$1.L$0 = this;
            pooledConnectionImpl$endTransaction$1.L$1 = gVar;
            pooledConnectionImpl$endTransaction$1.Z$0 = z10;
            pooledConnectionImpl$endTransaction$1.label = 1;
            if (gVar.f(null, pooledConnectionImpl$endTransaction$1) == objF) {
                return objF;
            }
            pooledConnectionImpl = this;
            aVar = gVar;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = pooledConnectionImpl$endTransaction$1.Z$0;
            aVar = (b9.a) pooledConnectionImpl$endTransaction$1.L$1;
            pooledConnectionImpl = (PooledConnectionImpl) pooledConnectionImpl$endTransaction$1.L$0;
            kotlin.d.b(obj);
        }
        try {
            if (pooledConnectionImpl.f4626c.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar2 = (c) k.C(pooledConnectionImpl.f4626c);
            if (!z10 || cVar2.b()) {
                if (pooledConnectionImpl.f4626c.isEmpty()) {
                    z1.a.a(pooledConnectionImpl.f4624a, "ROLLBACK TRANSACTION");
                } else {
                    z1.a.a(pooledConnectionImpl.f4624a, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar2.a() + '\'');
                }
            } else if (pooledConnectionImpl.f4626c.isEmpty()) {
                z1.a.a(pooledConnectionImpl.f4624a, "END TRANSACTION");
            } else {
                z1.a.a(pooledConnectionImpl.f4624a, "RELEASE SAVEPOINT '" + cVar2.a() + '\'');
            }
            m mVar = m.f18844a;
            aVar.e(null);
            return mVar;
        } catch (Throwable th) {
            aVar.e(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m() {
        return this.f4627d.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(Transactor.SQLiteTransactionType sQLiteTransactionType, p pVar, e8.c cVar) throws Throwable {
        PooledConnectionImpl$transaction$1 pooledConnectionImpl$transaction$1;
        PooledConnectionImpl pooledConnectionImpl;
        PooledConnectionImpl pooledConnectionImpl2;
        int i10;
        SQLException e10;
        Throwable th;
        boolean z10;
        if (cVar instanceof PooledConnectionImpl$transaction$1) {
            pooledConnectionImpl$transaction$1 = (PooledConnectionImpl$transaction$1) cVar;
            int i11 = pooledConnectionImpl$transaction$1.label;
            if ((i11 & RecyclerView.UNDEFINED_DURATION) != 0) {
                pooledConnectionImpl$transaction$1.label = i11 - RecyclerView.UNDEFINED_DURATION;
            } else {
                pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, cVar);
            }
        } else {
            pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, cVar);
        }
        Object objInvoke = pooledConnectionImpl$transaction$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i12 = pooledConnectionImpl$transaction$1.label;
        try {
            if (i12 == 0) {
                kotlin.d.b(objInvoke);
                if (sQLiteTransactionType == null) {
                    sQLiteTransactionType = Transactor.SQLiteTransactionType.DEFERRED;
                }
                pooledConnectionImpl$transaction$1.L$0 = this;
                pooledConnectionImpl$transaction$1.L$1 = pVar;
                pooledConnectionImpl$transaction$1.label = 1;
                if (i(sQLiteTransactionType, pooledConnectionImpl$transaction$1) != objF) {
                    pooledConnectionImpl = this;
                }
                return objF;
            }
            if (i12 == 1) {
                pVar = (p) pooledConnectionImpl$transaction$1.L$1;
                pooledConnectionImpl = (PooledConnectionImpl) pooledConnectionImpl$transaction$1.L$0;
                kotlin.d.b(objInvoke);
            } else {
                if (i12 != 2) {
                    if (i12 == 3 || i12 == 4) {
                        Object obj = pooledConnectionImpl$transaction$1.L$0;
                        kotlin.d.b(objInvoke);
                        return obj;
                    }
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) pooledConnectionImpl$transaction$1.L$1;
                    th = (Throwable) pooledConnectionImpl$transaction$1.L$0;
                    try {
                        kotlin.d.b(objInvoke);
                        throw th;
                    } catch (SQLException e11) {
                        e10 = e11;
                        if (th != null) {
                            throw e10;
                        }
                        z7.a.a(th, e10);
                        throw th;
                    }
                }
                i10 = pooledConnectionImpl$transaction$1.I$0;
                pooledConnectionImpl2 = (PooledConnectionImpl) pooledConnectionImpl$transaction$1.L$0;
                try {
                    kotlin.d.b(objInvoke);
                    z10 = i10 != 0;
                    pooledConnectionImpl$transaction$1.L$0 = objInvoke;
                    pooledConnectionImpl$transaction$1.label = 3;
                    if (pooledConnectionImpl2.j(z10, pooledConnectionImpl$transaction$1) != objF) {
                        return objF;
                    }
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    pooledConnectionImpl = pooledConnectionImpl2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        try {
                            pooledConnectionImpl$transaction$1.L$0 = th;
                            pooledConnectionImpl$transaction$1.L$1 = th3;
                            pooledConnectionImpl$transaction$1.label = 5;
                            if (pooledConnectionImpl.j(false, pooledConnectionImpl$transaction$1) != objF) {
                                throw th3;
                            }
                        } catch (SQLException e12) {
                            e10 = e12;
                            th = th3;
                            if (th != null) {
                                throw e10;
                            }
                            z7.a.a(th, e10);
                            throw th;
                        }
                    }
                }
            }
            b bVar = pooledConnectionImpl.new b();
            pooledConnectionImpl$transaction$1.L$0 = pooledConnectionImpl;
            pooledConnectionImpl$transaction$1.L$1 = null;
            pooledConnectionImpl$transaction$1.I$0 = 1;
            pooledConnectionImpl$transaction$1.label = 2;
            objInvoke = pVar.invoke(bVar, pooledConnectionImpl$transaction$1);
            if (objInvoke != objF) {
                pooledConnectionImpl2 = pooledConnectionImpl;
                i10 = 1;
                if (i10 != 0) {
                }
                pooledConnectionImpl$transaction$1.L$0 = objInvoke;
                pooledConnectionImpl$transaction$1.label = 3;
                if (pooledConnectionImpl2.j(z10, pooledConnectionImpl$transaction$1) != objF) {
                    return objInvoke;
                }
            }
            return objF;
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.o
    public Object a(String str, l lVar, e8.c cVar) throws Throwable {
        PooledConnectionImpl$usePrepared$1 pooledConnectionImpl$usePrepared$1;
        b9.a aVar;
        PooledConnectionImpl pooledConnectionImpl;
        if (cVar instanceof PooledConnectionImpl$usePrepared$1) {
            pooledConnectionImpl$usePrepared$1 = (PooledConnectionImpl$usePrepared$1) cVar;
            int i10 = pooledConnectionImpl$usePrepared$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                pooledConnectionImpl$usePrepared$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, cVar);
            }
        } else {
            pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, cVar);
        }
        Object obj = pooledConnectionImpl$usePrepared$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = pooledConnectionImpl$usePrepared$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            if (m()) {
                z1.a.b(21, "Connection is recycled");
                throw new KotlinNothingValueException();
            }
            androidx.room.coroutines.a aVar2 = (androidx.room.coroutines.a) pooledConnectionImpl$usePrepared$1.getContext().a(androidx.room.coroutines.a.f4635c);
            if (aVar2 == null || aVar2.c() != this) {
                z1.a.b(21, "Attempted to use connection on a different coroutine");
                throw new KotlinNothingValueException();
            }
            aVar = this.f4624a;
            pooledConnectionImpl$usePrepared$1.L$0 = this;
            pooledConnectionImpl$usePrepared$1.L$1 = str;
            pooledConnectionImpl$usePrepared$1.L$2 = lVar;
            pooledConnectionImpl$usePrepared$1.L$3 = aVar;
            pooledConnectionImpl$usePrepared$1.label = 1;
            if (aVar.f(null, pooledConnectionImpl$usePrepared$1) == objF) {
                return objF;
            }
            pooledConnectionImpl = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b9.a aVar3 = (b9.a) pooledConnectionImpl$usePrepared$1.L$3;
            lVar = (l) pooledConnectionImpl$usePrepared$1.L$2;
            String str2 = (String) pooledConnectionImpl$usePrepared$1.L$1;
            pooledConnectionImpl = (PooledConnectionImpl) pooledConnectionImpl$usePrepared$1.L$0;
            kotlin.d.b(obj);
            aVar = aVar3;
            str = str2;
        }
        try {
            a aVar4 = new a(pooledConnectionImpl, pooledConnectionImpl.f4624a.E0(str));
            try {
                Object objInvoke = lVar.invoke(aVar4);
                k8.a.a(aVar4, null);
                aVar.e(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    k8.a.a(aVar4, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            aVar.e(null);
            throw th3;
        }
    }

    @Override // androidx.room.Transactor
    public Object b(Transactor.SQLiteTransactionType sQLiteTransactionType, p pVar, e8.c cVar) {
        if (m()) {
            z1.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        androidx.room.coroutines.a aVar = (androidx.room.coroutines.a) cVar.getContext().a(androidx.room.coroutines.a.f4635c);
        if (aVar != null && aVar.c() == this) {
            return o(sQLiteTransactionType, pVar, cVar);
        }
        z1.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.Transactor
    public Object c(e8.c cVar) {
        if (m()) {
            z1.a.b(21, "Connection is recycled");
            throw new KotlinNothingValueException();
        }
        androidx.room.coroutines.a aVar = (androidx.room.coroutines.a) cVar.getContext().a(androidx.room.coroutines.a.f4635c);
        if (aVar != null && aVar.c() == this) {
            return kotlin.coroutines.jvm.internal.a.a(!this.f4626c.isEmpty());
        }
        z1.a.b(21, "Attempted to use connection on a different coroutine");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.room.coroutines.h
    public z1.b d() {
        return this.f4624a;
    }

    public final g k() {
        return this.f4624a;
    }

    public final boolean l() {
        return this.f4625b;
    }

    public final void n() throws Exception {
        if (this.f4627d.compareAndSet(false, true)) {
            try {
                z1.a.a(this.f4624a, "ROLLBACK TRANSACTION");
            } catch (SQLException unused) {
            }
        }
    }
}
