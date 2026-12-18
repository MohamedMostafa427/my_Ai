package n2;

import androidx.room.RoomDatabase;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15712c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15714b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, f0 entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.b());
            statement.l(2, androidx.work.f.f5525b.e(entity.a()));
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

    public k0(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15713a = __db;
        this.f15714b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m g(String str, String str2, z1.b _connection) {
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
    public static final z7.m h(String str, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.A0();
            return z7.m.f18844a;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m i(k0 k0Var, f0 f0Var, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        k0Var.f15714b.c(_connection, f0Var);
        return z7.m.f18844a;
    }

    @Override // n2.g0
    public void a(final String workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        final String str = "DELETE from WorkProgress where work_spec_id=?";
        androidx.room.util.a.c(this.f15713a, false, true, new m8.l() { // from class: n2.j0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k0.g(str, workSpecId, (z1.b) obj);
            }
        });
    }

    @Override // n2.g0
    public void b(final f0 progress) {
        kotlin.jvm.internal.j.f(progress, "progress");
        androidx.room.util.a.c(this.f15713a, false, true, new m8.l() { // from class: n2.i0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k0.i(this.f15701a, progress, (z1.b) obj);
            }
        });
    }

    @Override // n2.g0
    public void c() {
        final String str = "DELETE FROM WorkProgress";
        androidx.room.util.a.c(this.f15713a, false, true, new m8.l() { // from class: n2.h0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k0.h(str, (z1.b) obj);
            }
        });
    }
}
