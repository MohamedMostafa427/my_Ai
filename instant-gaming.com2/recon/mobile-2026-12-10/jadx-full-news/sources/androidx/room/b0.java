package androidx.room;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f4603b;

    public b0(String sql, final m8.l onBindStatement) {
        kotlin.jvm.internal.k.f(sql, "sql");
        kotlin.jvm.internal.k.f(onBindStatement, "onBindStatement");
        this.f4602a = sql;
        this.f4603b = new m8.l() { // from class: androidx.room.a0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return b0.b(onBindStatement, (z1.d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m b(m8.l lVar, z1.d it) {
        kotlin.jvm.internal.k.f(it, "it");
        lVar.invoke(new c(it));
        return z7.m.f18828a;
    }

    public final m8.l c() {
        return this.f4603b;
    }

    public final String d() {
        return this.f4602a;
    }
}
