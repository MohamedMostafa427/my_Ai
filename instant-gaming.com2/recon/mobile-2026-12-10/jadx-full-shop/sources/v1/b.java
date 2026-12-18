package v1;

import a2.c;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17696b;

    public b(int i10, int i11) {
        this.f17695a = i10;
        this.f17696b = i11;
    }

    public void a(c db) {
        j.f(db, "db");
        throw new NotImplementedError("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public void b(z1.b connection) {
        j.f(connection, "connection");
        if (!(connection instanceof androidx.room.driver.a)) {
            throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        a(((androidx.room.driver.a) connection).a());
    }
}
