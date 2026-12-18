package androidx.room;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0055a f4586c = new C0055a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4588b;

    /* JADX INFO: renamed from: androidx.room.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0055a {
        public /* synthetic */ C0055a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0055a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected final class b implements z1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z1.c f4589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f4590b;

        /* JADX INFO: renamed from: androidx.room.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        static final class C0056a implements m8.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f4591a;

            C0056a(String str) {
                this.f4591a = str;
            }

            @Override // m8.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable error) {
                kotlin.jvm.internal.j.f(error, "error");
                throw new IllegalStateException("Unable to open database '" + this.f4591a + "'. Was a proper path / name used in Room's database builder?", error);
            }
        }

        public b(a aVar, z1.c actual) {
            kotlin.jvm.internal.j.f(actual, "actual");
            this.f4590b = aVar;
            this.f4589a = actual;
        }

        private final z1.b c(final String str) {
            u1.b bVar = new u1.b(str, (this.f4590b.f4587a || this.f4590b.f4588b || kotlin.jvm.internal.j.a(str, ":memory:")) ? false : true);
            final a aVar = this.f4590b;
            return (z1.b) bVar.b(new m8.a() { // from class: androidx.room.b
                @Override // m8.a
                public final Object invoke() {
                    return a.b.d(aVar, this, str);
                }
            }, new C0056a(str));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final z1.b d(a aVar, b bVar, String str) throws Exception {
            if (aVar.f4588b) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            z1.b bVarA = bVar.f4589a.a(str);
            if (aVar.f4587a) {
                aVar.g(bVarA);
                return bVarA;
            }
            try {
                aVar.f4588b = true;
                aVar.i(bVarA);
                return bVarA;
            } finally {
                aVar.f4588b = false;
            }
        }

        @Override // z1.c
        public z1.b a(String fileName) {
            kotlin.jvm.internal.j.f(fileName, "fileName");
            return c(this.f4590b.A(fileName));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4592a;

        static {
            int[] iArr = new int[RoomDatabase.JournalMode.values().length];
            try {
                iArr[RoomDatabase.JournalMode.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4592a = iArr;
        }
    }

    private final void B(z1.b bVar) throws Exception {
        l(bVar);
        z1.a.a(bVar, x.a(r().c()));
    }

    private final void f(z1.b bVar) throws Exception {
        Object objB;
        if (t(bVar)) {
            z1.d dVarE0 = bVar.E0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strB0 = dVarE0.A0() ? dVarE0.b0(0) : null;
                k8.a.a(dVarE0, null);
                if (kotlin.jvm.internal.j.a(r().c(), strB0) || kotlin.jvm.internal.j.a(r().d(), strB0)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + r().c() + ", found: " + strB0).toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    k8.a.a(dVarE0, th);
                    throw th2;
                }
            }
        }
        z1.a.a(bVar, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            Result.a aVar = Result.f14944a;
            y.a aVarJ = r().j(bVar);
            if (!aVarJ.f4820a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.f4821b).toString());
            }
            r().h(bVar);
            B(bVar);
            objB = Result.b(z7.m.f18844a);
            if (Result.g(objB)) {
                z1.a.a(bVar, "END TRANSACTION");
            }
            Throwable thD = Result.d(objB);
            if (thD == null) {
                Result.a(objB);
            } else {
                z1.a.a(bVar, "ROLLBACK TRANSACTION");
                throw thD;
            }
        } catch (Throwable th3) {
            Result.a aVar2 = Result.f14944a;
            objB = Result.b(kotlin.d.a(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(z1.b bVar) throws Exception {
        k(bVar);
        h(bVar);
        r().g(bVar);
    }

    private final void h(z1.b bVar) throws Exception {
        z1.d dVarE0 = bVar.E0("PRAGMA busy_timeout");
        try {
            dVarE0.A0();
            long j10 = dVarE0.getLong(0);
            k8.a.a(dVarE0, null);
            if (j10 < 3000) {
                z1.a.a(bVar, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(z1.b bVar) throws Exception {
        Object objB;
        j(bVar);
        k(bVar);
        h(bVar);
        z1.d dVarE0 = bVar.E0("PRAGMA user_version");
        try {
            dVarE0.A0();
            int i10 = (int) dVarE0.getLong(0);
            k8.a.a(dVarE0, null);
            if (i10 != r().e()) {
                z1.a.a(bVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    Result.a aVar = Result.f14944a;
                    if (i10 == 0) {
                        x(bVar);
                    } else {
                        y(bVar, i10, r().e());
                    }
                    z1.a.a(bVar, "PRAGMA user_version = " + r().e());
                    objB = Result.b(z7.m.f18844a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f14944a;
                    objB = Result.b(kotlin.d.a(th));
                }
                if (Result.g(objB)) {
                    z1.a.a(bVar, "END TRANSACTION");
                }
                Throwable thD = Result.d(objB);
                if (thD != null) {
                    z1.a.a(bVar, "ROLLBACK TRANSACTION");
                    throw thD;
                }
            }
            z(bVar);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                k8.a.a(dVarE0, th2);
                throw th3;
            }
        }
    }

    private final void j(z1.b bVar) throws Exception {
        if (o().f4653g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
            z1.a.a(bVar, "PRAGMA journal_mode = WAL");
        } else {
            z1.a.a(bVar, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    private final void k(z1.b bVar) throws Exception {
        if (o().f4653g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
            z1.a.a(bVar, "PRAGMA synchronous = NORMAL");
        } else {
            z1.a.a(bVar, "PRAGMA synchronous = FULL");
        }
    }

    private final void l(z1.b bVar) throws Exception {
        z1.a.a(bVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void m(z1.b bVar) throws Exception {
        if (!o().f4665s) {
            r().b(bVar);
            return;
        }
        z1.d dVarE0 = bVar.E0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listC = kotlin.collections.k.c();
            while (dVarE0.A0()) {
                String strB0 = dVarE0.b0(0);
                if (!kotlin.text.f.L(strB0, "sqlite_", false, 2, null) && !kotlin.jvm.internal.j.a(strB0, "android_metadata")) {
                    listC.add(z7.g.a(strB0, Boolean.valueOf(kotlin.jvm.internal.j.a(dVarE0.b0(1), "view"))));
                }
            }
            List<Pair> listA = kotlin.collections.k.a(listC);
            k8.a.a(dVarE0, null);
            for (Pair pair : listA) {
                String str = (String) pair.a();
                if (((Boolean) pair.b()).booleanValue()) {
                    z1.a.a(bVar, "DROP VIEW IF EXISTS " + str);
                } else {
                    z1.a.a(bVar, "DROP TABLE IF EXISTS " + str);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private final boolean s(z1.b bVar) throws Exception {
        z1.d dVarE0 = bVar.E0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (dVarE0.A0() && dVarE0.getLong(0) == 0) {
                z10 = true;
            }
            k8.a.a(dVarE0, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private final boolean t(z1.b bVar) throws Exception {
        z1.d dVarE0 = bVar.E0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = false;
            if (dVarE0.A0() && dVarE0.getLong(0) != 0) {
                z10 = true;
            }
            k8.a.a(dVarE0, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                k8.a.a(dVarE0, th);
                throw th2;
            }
        }
    }

    private final void u(z1.b bVar) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.b) it.next()).b(bVar);
        }
    }

    private final void v(z1.b bVar) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.b) it.next()).d(bVar);
        }
    }

    private final void w(z1.b bVar) {
        Iterator it = n().iterator();
        while (it.hasNext()) {
            ((RoomDatabase.b) it.next()).f(bVar);
        }
    }

    public abstract String A(String str);

    protected abstract List n();

    protected abstract d o();

    protected final int p(RoomDatabase.JournalMode journalMode) {
        kotlin.jvm.internal.j.f(journalMode, "<this>");
        int i10 = c.f4592a[journalMode.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + journalMode + '\'').toString());
    }

    protected final int q(RoomDatabase.JournalMode journalMode) {
        kotlin.jvm.internal.j.f(journalMode, "<this>");
        int i10 = c.f4592a[journalMode.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + journalMode + '\'').toString());
    }

    protected abstract y r();

    protected final void x(z1.b connection) {
        kotlin.jvm.internal.j.f(connection, "connection");
        boolean zS = s(connection);
        r().a(connection);
        if (!zS) {
            y.a aVarJ = r().j(connection);
            if (!aVarJ.f4820a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.f4821b).toString());
            }
        }
        B(connection);
        r().f(connection);
        u(connection);
    }

    protected final void y(z1.b connection, int i10, int i11) {
        kotlin.jvm.internal.j.f(connection, "connection");
        List listB = androidx.room.util.f.b(o().f4650d, i10, i11);
        if (listB == null) {
            if (!androidx.room.util.f.d(o(), i10, i11)) {
                m(connection);
                v(connection);
                r().a(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        r().i(connection);
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            ((v1.b) it.next()).b(connection);
        }
        y.a aVarJ = r().j(connection);
        if (aVarJ.f4820a) {
            r().h(connection);
            B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarJ.f4821b).toString());
        }
    }

    protected final void z(z1.b connection) {
        kotlin.jvm.internal.j.f(connection, "connection");
        f(connection);
        r().g(connection);
        w(connection);
        this.f4587a = true;
    }
}
