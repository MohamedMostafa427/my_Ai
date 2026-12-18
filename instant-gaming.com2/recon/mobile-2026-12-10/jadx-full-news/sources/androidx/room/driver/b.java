package androidx.room.driver;

import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.room.coroutines.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4691a;

    public b(c supportDriver) {
        k.f(supportDriver, "supportDriver");
        this.f4691a = supportDriver;
    }

    private final SupportSQLitePooledConnection a() {
        String databaseName = this.f4691a.b().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new SupportSQLitePooledConnection(this.f4691a.a(databaseName));
    }

    public final c b() {
        return this.f4691a;
    }

    @Override // androidx.room.coroutines.b, java.lang.AutoCloseable
    public void close() {
        this.f4691a.b().close();
    }

    @Override // androidx.room.coroutines.b
    public Object g0(boolean z10, p pVar, e8.c cVar) {
        return pVar.invoke(a(), cVar);
    }
}
