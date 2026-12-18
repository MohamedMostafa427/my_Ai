package androidx.room.support;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class AutoClosingRoomOpenHelper implements a2.d, androidx.room.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.d f4743a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AutoCloser f4744c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AutoClosingSupportSQLiteDatabase f4745e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class AutoClosingSupportSQLiteDatabase implements a2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AutoCloser f4746a;

        public AutoClosingSupportSQLiteDatabase(AutoCloser autoCloser) {
            kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
            this.f4746a = autoCloser;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m f(String str, a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            db.v(str);
            return m.f18844a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m k(String str, Object[] objArr, a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            db.O(str, objArr);
            return m.f18844a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object o(a2.c it) {
            kotlin.jvm.internal.j.f(it, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int p(String str, int i10, ContentValues contentValues, String str2, Object[] objArr, a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            return db.Q(str, i10, contentValues, str2, objArr);
        }

        @Override // a2.c
        public a2.g B(String sql) {
            kotlin.jvm.internal.j.f(sql, "sql");
            return new a(sql, this.f4746a);
        }

        @Override // a2.c
        public void N() {
            a2.c cVarI = this.f4746a.i();
            kotlin.jvm.internal.j.c(cVarI);
            cVarI.N();
        }

        @Override // a2.c
        public void O(final String sql, final Object[] bindArgs) {
            kotlin.jvm.internal.j.f(sql, "sql");
            kotlin.jvm.internal.j.f(bindArgs, "bindArgs");
            this.f4746a.h(new l() { // from class: androidx.room.support.e
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.k(sql, bindArgs, (a2.c) obj);
                }
            });
        }

        @Override // a2.c
        public void P() {
            try {
                this.f4746a.j().P();
            } catch (Throwable th) {
                this.f4746a.g();
                throw th;
            }
        }

        @Override // a2.c
        public int Q(final String table, final int i10, final ContentValues values, final String str, final Object[] objArr) {
            kotlin.jvm.internal.j.f(table, "table");
            kotlin.jvm.internal.j.f(values, "values");
            return ((Number) this.f4746a.h(new l() { // from class: androidx.room.support.c
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.p(table, i10, values, str, objArr, (a2.c) obj));
                }
            })).intValue();
        }

        @Override // a2.c
        public void Y() {
            try {
                a2.c cVarI = this.f4746a.i();
                kotlin.jvm.internal.j.c(cVarI);
                cVarI.Y();
            } finally {
                this.f4746a.g();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f4746a.f();
        }

        @Override // a2.c
        public Cursor e0(a2.f query) {
            kotlin.jvm.internal.j.f(query, "query");
            try {
                return new b(this.f4746a.j().e0(query), this.f4746a);
            } catch (Throwable th) {
                this.f4746a.g();
                throw th;
            }
        }

        @Override // a2.c
        public boolean isOpen() {
            a2.c cVarI = this.f4746a.i();
            if (cVarI != null) {
                return cVarI.isOpen();
            }
            return false;
        }

        public final void n() {
            this.f4746a.h(new l() { // from class: androidx.room.support.b
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.o((a2.c) obj);
                }
            });
        }

        @Override // a2.c
        public String n0() {
            return (String) this.f4746a.h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1
                @Override // s8.h
                public Object get(Object obj) {
                    return ((a2.c) obj).n0();
                }
            });
        }

        @Override // a2.c
        public boolean p0() {
            if (this.f4746a.i() == null) {
                return false;
            }
            return ((Boolean) this.f4746a.h(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1.f4748a)).booleanValue();
        }

        @Override // a2.c
        public void q() {
            try {
                this.f4746a.j().q();
            } catch (Throwable th) {
                this.f4746a.g();
                throw th;
            }
        }

        @Override // a2.c
        public List t() {
            return (List) this.f4746a.h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1
                @Override // s8.h
                public Object get(Object obj) {
                    return ((a2.c) obj).t();
                }
            });
        }

        @Override // a2.c
        public void v(final String sql) {
            kotlin.jvm.internal.j.f(sql, "sql");
            this.f4746a.h(new l() { // from class: androidx.room.support.d
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.f(sql, (a2.c) obj);
                }
            });
        }

        @Override // a2.c
        public boolean v0() {
            return ((Boolean) this.f4746a.h(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1
                @Override // s8.h
                public Object get(Object obj) {
                    return Boolean.valueOf(((a2.c) obj).v0());
                }
            })).booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class a implements a2.g {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0062a f4751l = new C0062a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4752a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AutoCloser f4753c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f4754e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long[] f4755h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double[] f4756i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String[] f4757j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private byte[][] f4758k;

        /* JADX INFO: renamed from: androidx.room.support.AutoClosingRoomOpenHelper$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0062a {
            public /* synthetic */ C0062a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0062a() {
            }
        }

        public a(String sql, AutoCloser autoCloser) {
            kotlin.jvm.internal.j.f(sql, "sql");
            kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
            this.f4752a = sql;
            this.f4753c = autoCloser;
            this.f4754e = new int[0];
            this.f4755h = new long[0];
            this.f4756i = new double[0];
            this.f4757j = new String[0];
            this.f4758k = new byte[0][];
        }

        private final void e(a2.e eVar) {
            int length = this.f4754e.length;
            for (int i10 = 1; i10 < length; i10++) {
                int i11 = this.f4754e[i10];
                if (i11 == 1) {
                    eVar.j(i10, this.f4755h[i10]);
                } else if (i11 == 2) {
                    eVar.g(i10, this.f4756i[i10]);
                } else if (i11 == 3) {
                    String str = this.f4757j[i10];
                    kotlin.jvm.internal.j.c(str);
                    eVar.w(i10, str);
                } else if (i11 == 4) {
                    byte[] bArr = this.f4758k[i10];
                    kotlin.jvm.internal.j.c(bArr);
                    eVar.l(i10, bArr);
                } else if (i11 == 5) {
                    eVar.m(i10);
                }
            }
        }

        private final void k(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f4754e;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                kotlin.jvm.internal.j.e(iArrCopyOf, "copyOf(...)");
                this.f4754e = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f4755h;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    kotlin.jvm.internal.j.e(jArrCopyOf, "copyOf(...)");
                    this.f4755h = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f4756i;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    kotlin.jvm.internal.j.e(dArrCopyOf, "copyOf(...)");
                    this.f4756i = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f4757j;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    kotlin.jvm.internal.j.e(objArrCopyOf, "copyOf(...)");
                    this.f4757j = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f4758k;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                kotlin.jvm.internal.j.e(objArrCopyOf2, "copyOf(...)");
                this.f4758k = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m n(a2.g statement) {
            kotlin.jvm.internal.j.f(statement, "statement");
            statement.c();
            return m.f18844a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int o(a2.g obj) {
            kotlin.jvm.internal.j.f(obj, "obj");
            return obj.A();
        }

        private final Object p(final l lVar) {
            return this.f4753c.h(new l() { // from class: androidx.room.support.h
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.a.x(this.f4769a, lVar, (a2.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object x(a aVar, l lVar, a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            a2.g gVarB = db.B(aVar.f4752a);
            aVar.e(gVarB);
            return lVar.invoke(gVarB);
        }

        @Override // a2.g
        public int A() {
            return ((Number) p(new l() { // from class: androidx.room.support.g
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.a.o((a2.g) obj));
                }
            })).intValue();
        }

        @Override // a2.g
        public void c() {
            p(new l() { // from class: androidx.room.support.f
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.a.n((a2.g) obj);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            f();
        }

        public void f() {
            this.f4754e = new int[0];
            this.f4755h = new long[0];
            this.f4756i = new double[0];
            this.f4757j = new String[0];
            this.f4758k = new byte[0][];
        }

        @Override // a2.e
        public void g(int i10, double d10) {
            k(2, i10);
            this.f4754e[i10] = 2;
            this.f4756i[i10] = d10;
        }

        @Override // a2.e
        public void j(int i10, long j10) {
            k(1, i10);
            this.f4754e[i10] = 1;
            this.f4755h[i10] = j10;
        }

        @Override // a2.e
        public void l(int i10, byte[] value) {
            kotlin.jvm.internal.j.f(value, "value");
            k(4, i10);
            this.f4754e[i10] = 4;
            this.f4758k[i10] = value;
        }

        @Override // a2.e
        public void m(int i10) {
            k(5, i10);
            this.f4754e[i10] = 5;
        }

        @Override // a2.e
        public void w(int i10, String value) {
            kotlin.jvm.internal.j.f(value, "value");
            k(3, i10);
            this.f4754e[i10] = 3;
            this.f4757j[i10] = value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements Cursor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cursor f4759a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AutoCloser f4760c;

        public b(Cursor delegate, AutoCloser autoCloser) {
            kotlin.jvm.internal.j.f(delegate, "delegate");
            kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
            this.f4759a = delegate;
            this.f4760c = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f4759a.close();
            this.f4760c.g();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f4759a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f4759a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f4759a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f4759a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f4759a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f4759a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f4759a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f4759a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f4759a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f4759a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f4759a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f4759a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f4759a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f4759a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.f4759a.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f4759a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f4759a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f4759a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f4759a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f4759a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f4759a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f4759a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f4759a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f4759a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f4759a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f4759a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f4759a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f4759a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f4759a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f4759a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f4759a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f4759a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f4759a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f4759a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f4759a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f4759a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.f4759a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f4759a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f4759a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f4759a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(a2.d delegate, AutoCloser autoCloser) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
        this.f4743a = delegate;
        this.f4744c = autoCloser;
        this.f4745e = new AutoClosingSupportSQLiteDatabase(autoCloser);
        autoCloser.l(a());
    }

    @Override // a2.d
    public a2.c T() {
        this.f4745e.n();
        return this.f4745e;
    }

    @Override // androidx.room.e
    public a2.d a() {
        return this.f4743a;
    }

    public final AutoCloser b() {
        return this.f4744c;
    }

    @Override // a2.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4745e.close();
    }

    @Override // a2.d
    public String getDatabaseName() {
        return this.f4743a.getDatabaseName();
    }

    @Override // a2.d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f4743a.setWriteAheadLoggingEnabled(z10);
    }
}
