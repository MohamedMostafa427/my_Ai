package b2;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements a2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f6100a;

    public h(SQLiteProgram delegate) {
        k.f(delegate, "delegate");
        this.f6100a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6100a.close();
    }

    @Override // a2.e
    public void g(int i10, double d10) {
        this.f6100a.bindDouble(i10, d10);
    }

    @Override // a2.e
    public void j(int i10, long j10) {
        this.f6100a.bindLong(i10, j10);
    }

    @Override // a2.e
    public void l(int i10, byte[] value) {
        k.f(value, "value");
        this.f6100a.bindBlob(i10, value);
    }

    @Override // a2.e
    public void m(int i10) {
        this.f6100a.bindNull(i10);
    }

    @Override // a2.e
    public void w(int i10, String value) {
        k.f(value, "value");
        this.f6100a.bindString(i10, value);
    }
}
