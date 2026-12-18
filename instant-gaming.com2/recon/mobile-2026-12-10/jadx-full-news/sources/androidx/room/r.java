package androidx.room;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends androidx.room.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f4728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f4729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f4730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.room.coroutines.b f4731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a2.c f4732h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends y {
        public a() {
            super(-1, "", "");
        }

        @Override // androidx.room.y
        public void a(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void b(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void f(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void g(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void h(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public void i(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.y
        public y.a j(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class b extends a2.d.a {
        public b(int i10) {
            super(i10);
        }

        @Override // a2.d.a
        public void d(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
            r.this.x(new androidx.room.driver.a(db));
        }

        @Override // a2.d.a
        public void e(a2.c db, int i10, int i11) {
            kotlin.jvm.internal.k.f(db, "db");
            g(db, i10, i11);
        }

        @Override // a2.d.a
        public void f(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
            r.this.z(new androidx.room.driver.a(db));
            r.this.f4732h = db;
        }

        @Override // a2.d.a
        public void g(a2.c db, int i10, int i11) {
            kotlin.jvm.internal.k.f(db, "db");
            r.this.y(new androidx.room.driver.a(db), i10, i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c extends RoomDatabase.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m8.l f4734a;

        c(m8.l lVar) {
            this.f4734a = lVar;
        }

        @Override // androidx.room.RoomDatabase.b
        public void e(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
            this.f4734a.invoke(db);
        }
    }

    public r(d config, y openDelegate) {
        kotlin.jvm.internal.k.f(config, "config");
        kotlin.jvm.internal.k.f(openDelegate, "openDelegate");
        this.f4728d = config;
        this.f4729e = openDelegate;
        List list = config.f4656e;
        this.f4730f = list == null ? kotlin.collections.k.l() : list;
        z1.c cVar = config.f4671t;
        if (cVar != null) {
            this.f4731g = config.f4653b == null ? androidx.room.coroutines.f.b(new androidx.room.a.b(this, cVar), ":memory:") : androidx.room.coroutines.f.a(new androidx.room.a.b(this, cVar), config.f4653b, p(config.f4658g), q(config.f4658g));
        } else {
            if (config.f4654c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            this.f4731g = new androidx.room.driver.b(new androidx.room.driver.c(config.f4654c.a(a2.d.b.f110f.a(config.f4652a).d(config.f4653b).c(new b(openDelegate.e())).b())));
        }
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m D(r rVar, a2.c db) {
        kotlin.jvm.internal.k.f(db, "db");
        rVar.f4732h = db;
        return z7.m.f18828a;
    }

    private final void H() {
        boolean z10 = o().f4658g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
        a2.d dVarG = G();
        if (dVarG != null) {
            dVarG.setWriteAheadLoggingEnabled(z10);
        }
    }

    private final d I(d dVar, m8.l lVar) {
        List listL = dVar.f4656e;
        if (listL == null) {
            listL = kotlin.collections.k.l();
        }
        return d.b(dVar, null, null, null, null, kotlin.collections.k.a0(listL, new c(lVar)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // androidx.room.a
    public String A(String fileName) {
        kotlin.jvm.internal.k.f(fileName, "fileName");
        if (kotlin.jvm.internal.k.a(fileName, ":memory:")) {
            return fileName;
        }
        String absolutePath = o().f4652a.getDatabasePath(fileName).getAbsolutePath();
        kotlin.jvm.internal.k.c(absolutePath);
        return absolutePath;
    }

    public final void F() {
        this.f4731g.close();
    }

    public final a2.d G() {
        androidx.room.driver.c cVarB;
        androidx.room.coroutines.b bVar = this.f4731g;
        androidx.room.driver.b bVar2 = bVar instanceof androidx.room.driver.b ? (androidx.room.driver.b) bVar : null;
        if (bVar2 == null || (cVarB = bVar2.b()) == null) {
            return null;
        }
        return cVarB.b();
    }

    public final boolean J() {
        a2.c cVar = this.f4732h;
        if (cVar != null) {
            return cVar.isOpen();
        }
        return false;
    }

    public Object K(boolean z10, m8.p pVar, e8.c cVar) {
        return this.f4731g.g0(z10, pVar, cVar);
    }

    @Override // androidx.room.a
    protected List n() {
        return this.f4730f;
    }

    @Override // androidx.room.a
    protected d o() {
        return this.f4728d;
    }

    @Override // androidx.room.a
    protected y r() {
        return this.f4729e;
    }

    public r(d config, m8.l supportOpenHelperFactory) {
        kotlin.jvm.internal.k.f(config, "config");
        kotlin.jvm.internal.k.f(supportOpenHelperFactory, "supportOpenHelperFactory");
        this.f4728d = config;
        this.f4729e = new a();
        List list = config.f4656e;
        this.f4730f = list == null ? kotlin.collections.k.l() : list;
        this.f4731g = new androidx.room.driver.b(new androidx.room.driver.c((a2.d) supportOpenHelperFactory.invoke(I(config, new m8.l() { // from class: androidx.room.q
            @Override // m8.l
            public final Object invoke(Object obj) {
                return r.D(this.f4727a, (a2.c) obj);
            }
        }))));
        H();
    }
}
