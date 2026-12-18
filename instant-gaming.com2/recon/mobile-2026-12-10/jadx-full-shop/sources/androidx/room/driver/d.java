package androidx.room.driver;

import a2.e;
import a2.g;
import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements z1.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f4688h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.c f4689a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4690c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4691e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private final boolean b(String str) {
            String string = kotlin.text.f.M0(str).toString();
            if (string.length() < 3) {
                return false;
            }
            String strSubstring = string.substring(0, 3);
            j.e(strSubstring, "substring(...)");
            String upperCase = strSubstring.toUpperCase(Locale.ROOT);
            j.e(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode != 79487) {
                if (iHashCode != 81978) {
                    if (iHashCode == 85954 && upperCase.equals("WIT")) {
                        return true;
                    }
                } else if (upperCase.equals("SEL")) {
                    return true;
                }
            } else if (upperCase.equals("PRA")) {
                return true;
            }
            return false;
        }

        public final d a(a2.c db, String sql) {
            j.f(db, "db");
            j.f(sql, "sql");
            return b(sql) ? new b(db, sql) : new c(db, sql);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends d {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f4692o = new a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int[] f4693i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long[] f4694j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private double[] f4695k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String[] f4696l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte[][] f4697m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Cursor f4698n;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: androidx.room.driver.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0059b implements a2.f {
            C0059b() {
            }

            @Override // a2.f
            public int a() {
                return b.this.f4693i.length;
            }

            @Override // a2.f
            public void b(e statement) {
                j.f(statement, "statement");
                int length = b.this.f4693i.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = b.this.f4693i[i10];
                    if (i11 == 1) {
                        statement.j(i10, b.this.f4694j[i10]);
                    } else if (i11 == 2) {
                        statement.g(i10, b.this.f4695k[i10]);
                    } else if (i11 == 3) {
                        String str = b.this.f4696l[i10];
                        j.c(str);
                        statement.w(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = b.this.f4697m[i10];
                        j.c(bArr);
                        statement.l(i10, bArr);
                    } else if (i11 == 5) {
                        statement.m(i10);
                    }
                }
            }

            @Override // a2.f
            public String d() {
                return b.this.b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a2.c db, String sql) {
            super(db, sql, null);
            j.f(db, "db");
            j.f(sql, "sql");
            this.f4693i = new int[0];
            this.f4694j = new long[0];
            this.f4695k = new double[0];
            this.f4696l = new String[0];
            this.f4697m = new byte[0][];
        }

        private final void E(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                z1.a.b(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        private final Cursor F() {
            Cursor cursor = this.f4698n;
            if (cursor != null) {
                return cursor;
            }
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        private final void y(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f4693i;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                j.e(iArrCopyOf, "copyOf(...)");
                this.f4693i = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f4694j;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    j.e(jArrCopyOf, "copyOf(...)");
                    this.f4694j = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f4695k;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    j.e(dArrCopyOf, "copyOf(...)");
                    this.f4695k = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f4696l;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    j.e(objArrCopyOf, "copyOf(...)");
                    this.f4696l = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f4697m;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                j.e(objArrCopyOf2, "copyOf(...)");
                this.f4697m = (byte[][]) objArrCopyOf2;
            }
        }

        private final void z() {
            if (this.f4698n == null) {
                this.f4698n = a().e0(new C0059b());
            }
        }

        @Override // z1.d
        public boolean A0() {
            e();
            z();
            Cursor cursor = this.f4698n;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // z1.d
        public void L(int i10, String value) {
            j.f(value, "value");
            e();
            y(3, i10);
            this.f4693i[i10] = 3;
            this.f4696l[i10] = value;
        }

        @Override // z1.d
        public String b0(int i10) {
            e();
            Cursor cursorF = F();
            E(cursorF, i10);
            String string = cursorF.getString(i10);
            j.e(string, "getString(...)");
            return string;
        }

        @Override // z1.d, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                x();
                reset();
            }
            d(true);
        }

        @Override // z1.d
        public void g(int i10, double d10) {
            e();
            y(2, i10);
            this.f4693i[i10] = 2;
            this.f4695k[i10] = d10;
        }

        @Override // z1.d
        public byte[] getBlob(int i10) {
            e();
            Cursor cursorF = F();
            E(cursorF, i10);
            byte[] blob = cursorF.getBlob(i10);
            j.e(blob, "getBlob(...)");
            return blob;
        }

        @Override // z1.d
        public int getColumnCount() {
            e();
            z();
            Cursor cursor = this.f4698n;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // z1.d
        public String getColumnName(int i10) {
            e();
            z();
            Cursor cursor = this.f4698n;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            E(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            j.e(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // z1.d
        public long getLong(int i10) {
            e();
            Cursor cursorF = F();
            E(cursorF, i10);
            return cursorF.getLong(i10);
        }

        @Override // z1.d
        public boolean isNull(int i10) {
            e();
            Cursor cursorF = F();
            E(cursorF, i10);
            return cursorF.isNull(i10);
        }

        @Override // z1.d
        public void j(int i10, long j10) {
            e();
            y(1, i10);
            this.f4693i[i10] = 1;
            this.f4694j[i10] = j10;
        }

        @Override // z1.d
        public void l(int i10, byte[] value) {
            j.f(value, "value");
            e();
            y(4, i10);
            this.f4693i[i10] = 4;
            this.f4697m[i10] = value;
        }

        @Override // z1.d
        public void m(int i10) {
            e();
            y(5, i10);
            this.f4693i[i10] = 5;
        }

        @Override // z1.d
        public void reset() {
            e();
            Cursor cursor = this.f4698n;
            if (cursor != null) {
                cursor.close();
            }
            this.f4698n = null;
        }

        public void x() {
            e();
            this.f4693i = new int[0];
            this.f4694j = new long[0];
            this.f4695k = new double[0];
            this.f4696l = new String[0];
            this.f4697m = new byte[0][];
        }
    }

    public /* synthetic */ d(a2.c cVar, String str, f fVar) {
        this(cVar, str);
    }

    protected final a2.c a() {
        return this.f4689a;
    }

    protected final String b() {
        return this.f4690c;
    }

    protected final void d(boolean z10) {
        this.f4691e = z10;
    }

    protected final void e() {
        if (this.f4691e) {
            z1.a.b(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
    }

    protected final boolean isClosed() {
        return this.f4691e;
    }

    private d(a2.c cVar, String str) {
        this.f4689a = cVar;
        this.f4690c = str;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c extends d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final g f4700i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a2.c db, String sql) {
            super(db, sql, null);
            j.f(db, "db");
            j.f(sql, "sql");
            this.f4700i = db.B(sql);
        }

        @Override // z1.d
        public boolean A0() {
            e();
            this.f4700i.c();
            return false;
        }

        @Override // z1.d
        public void L(int i10, String value) {
            j.f(value, "value");
            e();
            this.f4700i.w(i10, value);
        }

        @Override // z1.d
        public String b0(int i10) {
            e();
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f4700i.close();
            d(true);
        }

        @Override // z1.d
        public void g(int i10, double d10) {
            e();
            this.f4700i.g(i10, d10);
        }

        @Override // z1.d
        public byte[] getBlob(int i10) {
            e();
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public int getColumnCount() {
            e();
            return 0;
        }

        @Override // z1.d
        public String getColumnName(int i10) {
            e();
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public long getLong(int i10) {
            e();
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public boolean isNull(int i10) {
            e();
            z1.a.b(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // z1.d
        public void j(int i10, long j10) {
            e();
            this.f4700i.j(i10, j10);
        }

        @Override // z1.d
        public void l(int i10, byte[] value) {
            j.f(value, "value");
            e();
            this.f4700i.l(i10, value);
        }

        @Override // z1.d
        public void m(int i10) {
            e();
            this.f4700i.m(i10);
        }

        @Override // z1.d
        public void reset() {
        }
    }
}
