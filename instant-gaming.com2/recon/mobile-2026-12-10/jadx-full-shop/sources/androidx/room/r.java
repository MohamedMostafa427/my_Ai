package androidx.room;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends androidx.room.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f4723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f4724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f4725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.room.coroutines.b f4726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a2.c f4727h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends y {
        public a() {
            super(-1, "", "");
        }

        @Override // androidx.room.y
        public void a(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void b(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void f(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void g(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void h(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void i(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public y.a j(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class b extends a2.d.a {
        public b(int i10) {
            super(i10);
        }

        @Override // a2.d.a
        public void d(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            r.this.x(new androidx.room.driver.a(db));
        }

        @Override // a2.d.a
        public void e(a2.c db, int i10, int i11) {
            kotlin.jvm.internal.j.f(db, "db");
            g(db, i10, i11);
        }

        @Override // a2.d.a
        public void f(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            r.this.z(new androidx.room.driver.a(db));
            r.this.f4727h = db;
        }

        @Override // a2.d.a
        public void g(a2.c db, int i10, int i11) {
            kotlin.jvm.internal.j.f(db, "db");
            r.this.y(new androidx.room.driver.a(db), i10, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends RoomDatabase.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m8.l f4729a;

        c(m8.l lVar) {
            this.f4729a = lVar;
        }

        @Override // androidx.room.RoomDatabase.b
        public void e(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
            this.f4729a.invoke(db);
        }
    }

    public r(d config, y openDelegate) {
        kotlin.jvm.internal.j.f(config, "config");
        kotlin.jvm.internal.j.f(openDelegate, "openDelegate");
        this.f4723d = config;
        this.f4724e = openDelegate;
        List list = config.f4651e;
        this.f4725f = list == null ? kotlin.collections.k.l() : list;
        z1.c cVar = config.f4666t;
        if (cVar != null) {
            this.f4726g = config.f4648b == null ? androidx.room.coroutines.f.b(new androidx.room.a.b(this, cVar), ":memory:") : androidx.room.coroutines.f.a(new androidx.room.a.b(this, cVar), config.f4648b, p(config.f4653g), q(config.f4653g));
        } else {
            if (config.f4649c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.f4726g = new androidx.room.driver.b(new androidx.room.driver.c(config.f4649c.a(a2.d.b.f106f.a(config.f4647a).d(config.f4648b).c(new b(openDelegate.e())).b())));
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m D(r rVar, a2.c db) {
        kotlin.jvm.internal.j.f(db, "db");
        rVar.f4727h = db;
        return z7.m.f18844a;
    }

    private final void H() {
        boolean z10 = o().f4653g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        a2.d dVarG = G();
        if (dVarG != null) {
            dVarG.setWriteAheadLoggingEnabled(z10);
        }
    }

    private final d I(d dVar, m8.l lVar) {
        List listL = dVar.f4651e;
        if (listL == null) {
            listL = kotlin.collections.k.l();
        }
        return d.b(dVar, null, null, null, null, kotlin.collections.k.a0(listL, new c(lVar)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // androidx.room.a
    public String A(String fileName) {
        kotlin.jvm.internal.j.f(fileName, "fileName");
        if (kotlin.jvm.internal.j.a(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = o().f4647a.getDatabasePath(fileName).getAbsolutePath();
        kotlin.jvm.internal.j.c(absolutePath);
        return absolutePath;
    }

    public final void F() {
        this.f4726g.close();
    }

    public final a2.d G() {
        androidx.room.driver.c cVarB;
        androidx.room.coroutines.b bVar = this.f4726g;
        androidx.room.driver.b bVar2 = bVar instanceof androidx.room.driver.b ? (androidx.room.driver.b) bVar : null;
        if (bVar2 == null || (cVarB = bVar2.b()) == null) {
            return null;
        }
        return cVarB.b();
    }

    public final boolean J() {
        a2.c cVar = this.f4727h;
        if (cVar != null) {
            return cVar.isOpen();
        }
        return false;
    }

    public Object K(boolean z10, m8.p pVar, e8.c cVar) {
        return this.f4726g.g0(z10, pVar, cVar);
    }

    @Override // androidx.room.a
    protected List n() {
        return this.f4725f;
    }

    @Override // androidx.room.a
    protected d o() {
        return this.f4723d;
    }

    @Override // androidx.room.a
    protected y r() {
        return this.f4724e;
    }

    public r(d config, m8.l supportOpenHelperFactory) {
        kotlin.jvm.internal.j.f(config, "config");
        kotlin.jvm.internal.j.f(supportOpenHelperFactory, "supportOpenHelperFactory");
        this.f4723d = config;
        this.f4724e = new a();
        List list = config.f4651e;
        this.f4725f = list == null ? kotlin.collections.k.l() : list;
        this.f4726g = new androidx.room.driver.b(new androidx.room.driver.c((a2.d) supportOpenHelperFactory.invoke(I(config, new m8.l() { // from class: androidx.room.q
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r.D(this.f4722a, (a2.c) obj);
            }
        }))));
        H();
    }
}
