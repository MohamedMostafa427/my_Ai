package androidx.room.driver;

import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.room.coroutines.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4686a;

    public b(c supportDriver) {
        j.f(supportDriver, "supportDriver");
        this.f4686a = supportDriver;
    }

    private final SupportSQLitePooledConnection a() {
        String databaseName = this.f4686a.b().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new SupportSQLitePooledConnection(this.f4686a.a(databaseName));
    }

    public final c b() {
        return this.f4686a;
    }

    @Override // androidx.room.coroutines.b, java.lang.AutoCloseable
    public void close() {
        this.f4686a.b().close();
    }

    @Override // androidx.room.coroutines.b
    public Object g0(boolean z10, p pVar, e8.c cVar) {
        return pVar.invoke(a(), cVar);
    }
}
