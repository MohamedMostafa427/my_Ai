package n2;

import androidx.room.RoomDatabase;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15718c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.room.g f15720b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends androidx.room.g {
        a() {
        }

        @Override // androidx.room.g
        protected String b() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(z1.d statement, h entity) {
            kotlin.jvm.internal.j.f(statement, "statement");
            kotlin.jvm.internal.j.f(entity, "entity");
            statement.L(1, entity.a());
            Long lB = entity.b();
            if (lB == null) {
                statement.m(2);
            } else {
                statement.j(2, lB.longValue());
            }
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

    public l(RoomDatabase __db) {
        kotlin.jvm.internal.j.f(__db, "__db");
        this.f15719a = __db;
        this.f15720b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long e(String str, String str2, z1.b _connection) {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        z1.d dVarE0 = _connection.E0(str);
        try {
            dVarE0.L(1, str2);
            Long lValueOf = null;
            if (dVarE0.A0() && !dVarE0.isNull(0)) {
                lValueOf = Long.valueOf(dVarE0.getLong(0));
            }
            return lValueOf;
        } finally {
            dVarE0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m f(l lVar, h hVar, z1.b _connection) throws Exception {
        kotlin.jvm.internal.j.f(_connection, "_connection");
        lVar.f15720b.c(_connection, hVar);
        return z7.m.f18844a;
    }

    @Override // n2.i
    public void a(final h preference) {
        kotlin.jvm.internal.j.f(preference, "preference");
        androidx.room.util.a.c(this.f15719a, false, true, new m8.l() { // from class: n2.j
            @Override // m8.l
            public final Object invoke(Object obj) {
                return l.f(this.f15705a, preference, (z1.b) obj);
            }
        });
    }

    @Override // n2.i
    public Long b(final String key) {
        kotlin.jvm.internal.j.f(key, "key");
        final String str = "SELECT long_value FROM Preference where `key`=?";
        return (Long) androidx.room.util.a.c(this.f15719a, true, false, new m8.l() { // from class: n2.k
            @Override // m8.l
            public final Object invoke(Object obj) {
                return l.e(str, key, (z1.b) obj);
            }
        });
    }
}
