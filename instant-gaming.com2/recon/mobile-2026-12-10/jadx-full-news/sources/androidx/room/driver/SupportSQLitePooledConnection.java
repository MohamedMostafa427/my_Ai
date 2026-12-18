package androidx.room.driver;

import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Transactor;
import androidx.room.coroutines.h;
import androidx.room.h0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import m8.l;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class SupportSQLitePooledConnection implements Transactor, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.driver.a f4686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Transactor.SQLiteTransactionType f4687b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a implements h0, h {
        public a() {
        }

        @Override // androidx.room.o
        public Object a(String str, l lVar, e8.c cVar) {
            return SupportSQLitePooledConnection.this.a(str, lVar, cVar);
        }

        @Override // androidx.room.coroutines.h
        public z1.b d() {
            return SupportSQLitePooledConnection.this.d();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4689a;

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
            f4689a = iArr;
        }
    }

    public SupportSQLitePooledConnection(androidx.room.driver.a delegate) {
        k.f(delegate, "delegate");
        this.f4686a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Transactor.SQLiteTransactionType sQLiteTransactionType, p pVar, e8.c cVar) throws Throwable {
        SupportSQLitePooledConnection$transaction$1 supportSQLitePooledConnection$transaction$1;
        Throwable th;
        a2.c cVar2;
        SupportSQLitePooledConnection supportSQLitePooledConnection;
        if (cVar instanceof SupportSQLitePooledConnection$transaction$1) {
            supportSQLitePooledConnection$transaction$1 = (SupportSQLitePooledConnection$transaction$1) cVar;
            int i10 = supportSQLitePooledConnection$transaction$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                supportSQLitePooledConnection$transaction$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                supportSQLitePooledConnection$transaction$1 = new SupportSQLitePooledConnection$transaction$1(this, cVar);
            }
        } else {
            supportSQLitePooledConnection$transaction$1 = new SupportSQLitePooledConnection$transaction$1(this, cVar);
        }
        Object obj = supportSQLitePooledConnection$transaction$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = supportSQLitePooledConnection$transaction$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            a2.c cVarA = this.f4686a.a();
            if (!cVarA.p0()) {
                this.f4687b = sQLiteTransactionType;
            }
            int i12 = b.f4689a[sQLiteTransactionType.ordinal()];
            if (i12 == 1) {
                cVarA.G();
            } else if (i12 == 2) {
                cVarA.P();
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                cVarA.q();
            }
            try {
                Object aVar = new a();
                supportSQLitePooledConnection$transaction$1.L$0 = this;
                supportSQLitePooledConnection$transaction$1.L$1 = cVarA;
                supportSQLitePooledConnection$transaction$1.label = 1;
                Object objInvoke = pVar.invoke(aVar, supportSQLitePooledConnection$transaction$1);
                if (objInvoke == objF) {
                    return objF;
                }
                obj = objInvoke;
                cVar2 = cVarA;
                supportSQLitePooledConnection = this;
            } catch (Throwable th2) {
                th = th2;
                cVar2 = cVarA;
                supportSQLitePooledConnection = this;
                cVar2.Y();
                if (!cVar2.p0()) {
                    supportSQLitePooledConnection.f4687b = null;
                }
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (a2.c) supportSQLitePooledConnection$transaction$1.L$1;
            supportSQLitePooledConnection = (SupportSQLitePooledConnection) supportSQLitePooledConnection$transaction$1.L$0;
            try {
                kotlin.d.b(obj);
            } catch (Throwable th3) {
                th = th3;
                cVar2.Y();
                if (!cVar2.p0()) {
                    supportSQLitePooledConnection.f4687b = null;
                }
                throw th;
            }
        }
        cVar2.N();
        cVar2.Y();
        if (!cVar2.p0()) {
            supportSQLitePooledConnection.f4687b = null;
        }
        return obj;
    }

    @Override // androidx.room.o
    public Object a(String str, l lVar, e8.c cVar) throws Exception {
        d dVarE0 = this.f4686a.E0(str);
        try {
            Object objInvoke = lVar.invoke(dVarE0);
            k8.a.a(dVarE0, null);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    @Override // androidx.room.Transactor
    public Object b(Transactor.SQLiteTransactionType sQLiteTransactionType, p pVar, e8.c cVar) {
        return f(sQLiteTransactionType, pVar, cVar);
    }

    @Override // androidx.room.Transactor
    public Object c(e8.c cVar) {
        return kotlin.coroutines.jvm.internal.a.a(this.f4686a.a().p0());
    }

    @Override // androidx.room.coroutines.h
    public z1.b d() {
        return this.f4686a;
    }
}
