package n2;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15680c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15682b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, a0 entity) {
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

    public e0(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15681a = __db;
        this.f15682b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(String str, String str2, z1.b _connection) {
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
    public static final z7.m f(e0 e0Var, a0 a0Var, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        e0Var.f15682b.c(_connection, a0Var);
        return z7.m.f18844a;
    }

    @Override // n2.b0
    public void a(final a0 workName) {
        kotlin.jvm.internal.j.f(workName, "workName");
        androidx.room.util.a.c(this.f15681a, false, true, new m8.l() { // from class: n2.c0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return e0.f(this.f15667a, workName, (z1.b) obj);
            }
        });
    }

    @Override // n2.b0
    public List b(final String workSpecId) {
        kotlin.jvm.internal.j.f(workSpecId, "workSpecId");
        final String str = "SELECT name FROM workname WHERE work_spec_id=?";
        return (List) androidx.room.util.a.c(this.f15681a, true, false, new m8.l() { // from class: n2.d0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return e0.e(str, workSpecId, (z1.b) obj);
            }
        });
    }
}
