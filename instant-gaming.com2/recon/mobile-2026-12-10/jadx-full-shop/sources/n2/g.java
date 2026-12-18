package n2;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements n2.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15691c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15693b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, n2.a entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.b());
            statement.L(2, entity.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a() {
            return kotlin.collections.k.l();
        }

        private b() {
        }
    }

    public g(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15692a = __db;
        this.f15693b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarE0.A0()) {
                arrayList.add(dVarE0.b0(0));
            }
            dVarE0.close();
            return arrayList;
        } catch (Throwable th) {
            dVarE0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            boolean z10 = false;
            if (dVarE0.A0()) {
                z10 = ((int) dVarE0.getLong(0)) != 0;
            }
            return z10;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            boolean z10 = false;
            if (dVarE0.A0()) {
                z10 = ((int) dVarE0.getLong(0)) != 0;
            }
            return z10;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m l(g gVar, n2.a aVar, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        gVar.f15693b.c(_connection, aVar);
        return z7.m.f18844a;
    }

    @Override // n2.b
    public void a(final n2.a dependency) {
        kotlin.jvm.internal.j.f(dependency, "dependency");
        androidx.room.util.a.c(this.f15692a, false, true, new m8.l() { // from class: n2.c
            @Override // m8.l
            public final Object invoke(Object obj) {
                return g.l(this.f15665a, dependency, (z1.b) obj);
            }
        });
    }

    @Override // n2.b
    public List b(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?";
        return (List) androidx.room.util.a.c(this.f15692a, true, false, new m8.l() { // from class: n2.e
            @Override // m8.l
            public final Object invoke(Object obj) {
                return g.i(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.b
    public boolean c(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)";
        return ((Boolean) androidx.room.util.a.c(this.f15692a, true, false, new m8.l() { // from class: n2.f
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.j(str, id, (z1.b) obj));
            }
        })).booleanValue();
    }

    @Override // n2.b
    public boolean d(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?";
        return ((Boolean) androidx.room.util.a.c(this.f15692a, true, false, new m8.l() { // from class: n2.d
            @Override // m8.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(g.k(str, id, (z1.b) obj));
            }
        })).booleanValue();
    }
}
