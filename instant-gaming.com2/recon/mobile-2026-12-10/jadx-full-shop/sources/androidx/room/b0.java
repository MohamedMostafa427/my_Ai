package androidx.room;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f4598b;

    public b0(String sql, final m8.l onBindStatement) {
        kotlin.jvm.internal.j.f(sql, "sql");
        kotlin.jvm.internal.j.f(onBindStatement, "onBindStatement");
        this.f4597a = sql;
        this.f4598b = new m8.l() { // from class: androidx.room.a0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return b0.b(onBindStatement, (z1.d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m b(m8.l lVar, z1.d it) {
        kotlin.jvm.internal.j.f(it, "it");
        lVar.invoke(new c(it));
        return z7.m.f18844a;
    }

    public final m8.l c() {
        return this.f4598b;
    }

    public final String d() {
        return this.f4597a;
    }
}
