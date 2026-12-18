package v1;

import a2.c;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17681b;

    public b(int i10, int i11) {
        this.f17680a = i10;
        this.f17681b = i11;
    }

    public void a(c db) {
        k.f(db, "db");
        throw new NotImplementedError("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }

    public void b(z1.b connection) {
        k.f(connection, "connection");
        if (!(connection instanceof androidx.room.driver.a)) {
            throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        a(((androidx.room.driver.a) connection).a());
    }
}
