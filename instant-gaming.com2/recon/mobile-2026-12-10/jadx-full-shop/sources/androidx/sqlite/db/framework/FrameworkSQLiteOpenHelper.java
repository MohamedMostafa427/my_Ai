package androidx.sqlite.db.framework;

import a2.c;
import a2.d;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import b2.e;
import java.io.File;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import z7.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelper implements d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f4874l = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4875a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4876c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.a f4877e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f4878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f4880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4881k;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class OpenHelper extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f4882l = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4883a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f4884c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final d.a f4885e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f4886h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f4887i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final c2.a f4888j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4889k;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static final class CallbackException extends RuntimeException {
            private final CallbackName callbackName;
            private final Throwable cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CallbackException(CallbackName callbackName, Throwable cause) {
                super(cause);
                j.f(callbackName, "callbackName");
                j.f(cause, "cause");
                this.callbackName = callbackName;
                this.cause = cause;
            }

            public final CallbackName a() {
                return this.callbackName;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public enum CallbackName {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN;


            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private static final /* synthetic */ f8.a f4896k = kotlin.enums.a.a(a());
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final e a(b refHolder, SQLiteDatabase sqLiteDatabase) {
                j.f(refHolder, "refHolder");
                j.f(sqLiteDatabase, "sqLiteDatabase");
                e eVarA = refHolder.a();
                if (eVarA != null && eVarA.y(sqLiteDatabase)) {
                    return eVarA;
                }
                e eVar = new e(sqLiteDatabase);
                refHolder.b(eVar);
                return eVar;
            }

            private a() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f4897a;

            static {
                int[] iArr = new int[CallbackName.values().length];
                try {
                    iArr[CallbackName.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CallbackName.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CallbackName.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CallbackName.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CallbackName.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f4897a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenHelper(Context context, String str, final b dbRef, final d.a callback, boolean z10) {
            String string;
            super(context, str, null, callback.f105a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.a
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    FrameworkSQLiteOpenHelper.OpenHelper.b(callback, dbRef, sQLiteDatabase);
                }
            });
            j.f(context, "context");
            j.f(dbRef, "dbRef");
            j.f(callback, "callback");
            this.f4883a = context;
            this.f4884c = dbRef;
            this.f4885e = callback;
            this.f4886h = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                j.e(string, "toString(...)");
            } else {
                string = str;
            }
            this.f4888j = new c2.a(string, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(d.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            a aVar2 = f4882l;
            j.c(sQLiteDatabase);
            aVar.c(aVar2.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase f(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                j.c(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            j.c(readableDatabase);
            return readableDatabase;
        }

        private final SQLiteDatabase k(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f4889k;
            if (databaseName != null && !z11 && (parentFile = this.f4883a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                return f(z10);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return f(z10);
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof CallbackException) {
                        CallbackException callbackException = (CallbackException) th;
                        Throwable cause = callbackException.getCause();
                        int i10 = b.f4897a[callbackException.a().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw cause;
                        }
                        if (i10 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f4886h) {
                        throw th;
                    }
                    this.f4883a.deleteDatabase(databaseName);
                    try {
                        return f(z10);
                    } catch (CallbackException e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                c2.a.c(this.f4888j, false, 1, null);
                super.close();
                this.f4884c.b(null);
                this.f4889k = false;
            } finally {
                this.f4888j.d();
            }
        }

        public final c d(boolean z10) {
            c cVarE;
            try {
                this.f4888j.b((this.f4889k || getDatabaseName() == null) ? false : true);
                this.f4887i = false;
                SQLiteDatabase sQLiteDatabaseK = k(z10);
                if (this.f4887i) {
                    close();
                    cVarE = d(z10);
                } else {
                    cVarE = e(sQLiteDatabaseK);
                }
                return cVarE;
            } finally {
                this.f4888j.d();
            }
        }

        public final e e(SQLiteDatabase sqLiteDatabase) {
            j.f(sqLiteDatabase, "sqLiteDatabase");
            return f4882l.a(this.f4884c, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db) {
            j.f(db, "db");
            if (!this.f4887i && this.f4885e.f105a != db.getVersion()) {
                db.setMaxSqlCacheSize(1);
            }
            try {
                this.f4885e.b(e(db));
            } catch (Throwable th) {
                throw new CallbackException(CallbackName.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            j.f(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f4885e.d(e(sqLiteDatabase));
            } catch (Throwable th) {
                throw new CallbackException(CallbackName.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int i10, int i11) {
            j.f(db, "db");
            this.f4887i = true;
            try {
                this.f4885e.e(e(db), i10, i11);
            } catch (Throwable th) {
                throw new CallbackException(CallbackName.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db) {
            j.f(db, "db");
            if (!this.f4887i) {
                try {
                    this.f4885e.f(e(db));
                } catch (Throwable th) {
                    throw new CallbackException(CallbackName.ON_OPEN, th);
                }
            }
            this.f4889k = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            j.f(sqLiteDatabase, "sqLiteDatabase");
            this.f4887i = true;
            try {
                this.f4885e.g(e(sqLiteDatabase), i10, i11);
            } catch (Throwable th) {
                throw new CallbackException(CallbackName.ON_UPGRADE, th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f4898a;

        public b(e eVar) {
            this.f4898a = eVar;
        }

        public final e a() {
            return this.f4898a;
        }

        public final void b(e eVar) {
            this.f4898a = eVar;
        }
    }

    public FrameworkSQLiteOpenHelper(Context context, String str, d.a callback, boolean z10, boolean z11) {
        j.f(context, "context");
        j.f(callback, "callback");
        this.f4875a = context;
        this.f4876c = str;
        this.f4877e = callback;
        this.f4878h = z10;
        this.f4879i = z11;
        this.f4880j = kotlin.a.b(new m8.a() { // from class: b2.f
            @Override // m8.a
            public final Object invoke() {
                return FrameworkSQLiteOpenHelper.d(this.f6094a);
            }
        });
    }

    private final OpenHelper b() {
        return (OpenHelper) this.f4880j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenHelper d(FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper) {
        OpenHelper openHelper;
        if (frameworkSQLiteOpenHelper.f4876c == null || !frameworkSQLiteOpenHelper.f4878h) {
            openHelper = new OpenHelper(frameworkSQLiteOpenHelper.f4875a, frameworkSQLiteOpenHelper.f4876c, new b(null), frameworkSQLiteOpenHelper.f4877e, frameworkSQLiteOpenHelper.f4879i);
        } else {
            openHelper = new OpenHelper(frameworkSQLiteOpenHelper.f4875a, new File(a2.b.a(frameworkSQLiteOpenHelper.f4875a), frameworkSQLiteOpenHelper.f4876c).getAbsolutePath(), new b(null), frameworkSQLiteOpenHelper.f4877e, frameworkSQLiteOpenHelper.f4879i);
        }
        openHelper.setWriteAheadLoggingEnabled(frameworkSQLiteOpenHelper.f4881k);
        return openHelper;
    }

    @Override // a2.d
    public c T() {
        return b().d(true);
    }

    @Override // a2.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f4880j.isInitialized()) {
            b().close();
        }
    }

    @Override // a2.d
    public String getDatabaseName() {
        return this.f4876c;
    }

    @Override // a2.d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f4880j.isInitialized()) {
            b().setWriteAheadLoggingEnabled(z10);
        }
        this.f4881k = z10;
    }
}
