package n2;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15822c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15824b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, r entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.f15789a);
            statement.j(2, entity.a());
            statement.j(3, entity.f15791c);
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

    public x(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15823a = __db;
        this.f15824b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r j(String str, String str2, int i10, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.j(2, i10);
            return dVarE0.A0() ? new r(dVarE0.b0(androidx.room.util.j.d(dVarE0, "work_spec_id")), (int) dVarE0.getLong(androidx.room.util.j.d(dVarE0, "generation")), (int) dVarE0.getLong(androidx.room.util.j.d(dVarE0, "system_id"))) : null;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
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
    public static final z7.m l(x xVar, r rVar, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        xVar.f15824b.c(_connection, rVar);
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m m(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    @Override // n2.s
    public List a() {
        final String str = "SELECT DISTINCT work_spec_id FROM SystemIdInfo";
        return (List) androidx.room.util.a.c(this.f15823a, true, false, new m8.l() { // from class: n2.u
            @Override // m8.l
            public final Object invoke(Object obj) {
                return x.k(str, (z1.b) obj);
            }
        });
    }

    @Override // n2.s
    public void b(final r systemIdInfo) {
        kotlin.jvm.internal.j.f(systemIdInfo, "systemIdInfo");
        androidx.room.util.a.c(this.f15823a, false, true, new m8.l() { // from class: n2.t
            @Override // m8.l
            public final Object invoke(Object obj) {
                return x.l(this.f15800a, systemIdInfo, (z1.b) obj);
            }
        });
    }

    @Override // n2.s
    public void d(final String workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        final String str = "DELETE FROM SystemIdInfo where work_spec_id=?";
        androidx.room.util.a.c(this.f15823a, false, true, new m8.l() { // from class: n2.w
            @Override // m8.l
            public final Object invoke(Object obj) {
                return x.m(str, workSpecId, (z1.b) obj);
            }
        });
    }

    @Override // n2.s
    public r e(final String workSpecId, final int i10) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        final String str = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?";
        return (r) androidx.room.util.a.c(this.f15823a, true, false, new m8.l() { // from class: n2.v
            @Override // m8.l
            public final Object invoke(Object obj) {
                return x.j(str, workSpecId, i10, (z1.b) obj);
            }
        });
    }
}
