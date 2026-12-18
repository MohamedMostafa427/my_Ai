package b2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.k;
import m8.r;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a2.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6093c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f6094e = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f6095h = new String[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final z7.f f6096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final z7.f f6097j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f6098a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method c() {
            return (Method) e.f6097j.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method d() {
            return (Method) e.f6096i.getValue();
        }

        private a() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f6096i = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: b2.c
            @Override // m8.a
            public final Object invoke() {
                return e.p();
            }
        });
        f6097j = kotlin.a.a(lazyThreadSafetyMode, new m8.a() { // from class: b2.d
            @Override // m8.a
            public final Object invoke() {
                return e.n();
            }
        });
    }

    public e(SQLiteDatabase delegate) {
        k.f(delegate, "delegate");
        this.f6098a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor E(r rVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) rVar.e(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method n() {
        Class<?> returnType;
        try {
            Method methodD = f6093c.d();
            if (methodD == null || (returnType = methodD.getReturnType()) == null) {
                return null;
            }
            Class cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method p() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void x(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, InvocationTargetException {
        a aVar = f6093c;
        if (aVar.c() == null || aVar.d() == null) {
            if (sQLiteTransactionListener != null) {
                o(sQLiteTransactionListener);
                return;
            } else {
                q();
                return;
            }
        }
        Method methodC = aVar.c();
        k.c(methodC);
        Method methodD = aVar.d();
        k.c(methodD);
        Object objInvoke = methodD.invoke(this.f6098a, null);
        if (objInvoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        methodC.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteCursor z(a2.f fVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        k.c(sQLiteQuery);
        fVar.b(new h(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // a2.c
    public a2.g B(String sql) {
        k.f(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f6098a.compileStatement(sql);
        k.e(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new i(sQLiteStatementCompileStatement);
    }

    @Override // a2.c
    public void G() throws IllegalAccessException, InvocationTargetException {
        x(null);
    }

    @Override // a2.c
    public void N() {
        this.f6098a.setTransactionSuccessful();
    }

    @Override // a2.c
    public void O(String sql, Object[] bindArgs) {
        k.f(sql, "sql");
        k.f(bindArgs, "bindArgs");
        this.f6098a.execSQL(sql, bindArgs);
    }

    @Override // a2.c
    public void P() {
        this.f6098a.beginTransactionNonExclusive();
    }

    @Override // a2.c
    public int Q(String table, int i10, ContentValues values, String str, Object[] objArr) {
        k.f(table, "table");
        k.f(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(f6094e[i10]);
        sb.append(table);
        sb.append(" SET ");
        int i11 = 0;
        for (String str2 : values.keySet()) {
            sb.append(i11 > 0 ? "," : "");
            sb.append(str2);
            objArr2[i11] = values.get(str2);
            sb.append("=?");
            i11++;
        }
        if (objArr != null) {
            for (int i12 = size; i12 < length; i12++) {
                objArr2[i12] = objArr[i12 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(" WHERE ");
            sb.append(str);
        }
        a2.g gVarB = B(sb.toString());
        a2.a.f104e.b(gVarB, objArr2);
        return gVarB.A();
    }

    @Override // a2.c
    public void Y() {
        this.f6098a.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6098a.close();
    }

    @Override // a2.c
    public Cursor e0(final a2.f query) {
        k.f(query, "query");
        final r rVar = new r() { // from class: b2.a
            @Override // m8.r
            public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
                return e.z(query, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f6098a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: b2.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return e.E(rVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.d(), f6095h, null);
        k.e(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // a2.c
    public boolean isOpen() {
        return this.f6098a.isOpen();
    }

    @Override // a2.c
    public String n0() {
        return this.f6098a.getPath();
    }

    public void o(SQLiteTransactionListener transactionListener) {
        k.f(transactionListener, "transactionListener");
        this.f6098a.beginTransactionWithListener(transactionListener);
    }

    @Override // a2.c
    public boolean p0() {
        return this.f6098a.inTransaction();
    }

    @Override // a2.c
    public void q() {
        this.f6098a.beginTransaction();
    }

    @Override // a2.c
    public List t() {
        return this.f6098a.getAttachedDbs();
    }

    @Override // a2.c
    public void v(String sql) {
        k.f(sql, "sql");
        this.f6098a.execSQL(sql);
    }

    @Override // a2.c
    public boolean v0() {
        return this.f6098a.isWriteAheadLoggingEnabled();
    }

    public final boolean y(SQLiteDatabase sqLiteDatabase) {
        k.f(sqLiteDatabase, "sqLiteDatabase");
        return k.a(this.f6098a, sqLiteDatabase);
    }
}
