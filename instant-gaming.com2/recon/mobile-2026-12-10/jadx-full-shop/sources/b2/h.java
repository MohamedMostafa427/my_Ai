package b2;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h implements a2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f6095a;

    public h(SQLiteProgram delegate) {
        j.f(delegate, "delegate");
        this.f6095a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6095a.close();
    }

    @Override // a2.e
    public void g(int i10, double d10) {
        this.f6095a.bindDouble(i10, d10);
    }

    @Override // a2.e
    public void j(int i10, long j10) {
        this.f6095a.bindLong(i10, j10);
    }

    @Override // a2.e
    public void l(int i10, byte[] value) {
        j.f(value, "value");
        this.f6095a.bindBlob(i10, value);
    }

    @Override // a2.e
    public void m(int i10) {
        this.f6095a.bindNull(i10);
    }

    @Override // a2.e
    public void w(int i10, String value) {
        j.f(value, "value");
        this.f6095a.bindString(i10, value);
    }
}
