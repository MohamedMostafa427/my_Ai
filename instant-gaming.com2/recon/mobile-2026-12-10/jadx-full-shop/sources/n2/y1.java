package n2;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15831c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15833b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, t1 entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.a());
            statement.L(2, entity.b());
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

    public y1(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15832a = __db;
        this.f15833b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m h(String str, String str2, z1.b _connection) {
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
    public static final z7.m j(y1 y1Var, t1 t1Var, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        y1Var.f15833b.c(_connection, t1Var);
        return z7.m.f18844a;
    }

    @Override // n2.u1
    public void a(final t1 workTag) {
        kotlin.jvm.internal.j.f(workTag, "workTag");
        androidx.room.util.a.c(this.f15832a, false, true, new m8.l() { // from class: n2.v1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return y1.j(this.f15814a, workTag, (z1.b) obj);
            }
        });
    }

    @Override // n2.u1
    public List b(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?";
        return (List) androidx.room.util.a.c(this.f15832a, true, false, new m8.l() { // from class: n2.w1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return y1.i(str, id, (z1.b) obj);
            }
        });
    }

    @Override // n2.u1
    public void d(final String id) {
        kotlin.jvm.internal.j.f(id, "id");
        final String str = "DELETE FROM worktag WHERE work_spec_id=?";
        androidx.room.util.a.c(this.f15832a, false, true, new m8.l() { // from class: n2.x1
            @Override // m8.l
            public final Object invoke(Object obj) {
                return y1.h(str, id, (z1.b) obj);
            }
        });
    }
}
