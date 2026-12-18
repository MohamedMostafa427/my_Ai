package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import androidx.room.support.AutoCloser;
import androidx.room.support.AutoClosingRoomOpenHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f4522m = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private kotlinx.coroutines.l0 f4523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private kotlin.coroutines.d f4524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f4525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f4526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f4527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InvalidationTracker f4528f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AutoCloser f4531i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u1.a f4529g = new u1.a(new RoomDatabase$closeBarrier$1(this));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ThreadLocal f4532j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f4533k = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4534l = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4539i = kotlin.enums.a.a(a());

        public final JournalMode b(Context context) {
            kotlin.jvm.internal.k.f(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {
        private boolean A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s8.c f4540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f4541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f4542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m8.a f4543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f4544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f4545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Executor f4546g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Executor f4547h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private a2.d.c f4548i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f4549j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private JournalMode f4550k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Intent f4551l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f4552m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private TimeUnit f4553n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final d f4554o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Set f4555p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Set f4556q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List f4557r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f4558s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f4559t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f4560u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private String f4561v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private File f4562w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Callable f4563x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private z1.c f4564y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private kotlin.coroutines.d f4565z;

        public a(Context context, Class klass, String str) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(klass, "klass");
            this.f4544e = new ArrayList();
            this.f4545f = new ArrayList();
            this.f4550k = JournalMode.AUTOMATIC;
            this.f4552m = -1L;
            this.f4554o = new d();
            this.f4555p = new LinkedHashSet();
            this.f4556q = new LinkedHashSet();
            this.f4557r = new ArrayList();
            this.f4558s = true;
            this.A = true;
            this.f4540a = l8.a.c(klass);
            this.f4541b = context;
            this.f4542c = str;
            this.f4543d = null;
        }

        public a a(b callback) {
            kotlin.jvm.internal.k.f(callback, "callback");
            this.f4544e.add(callback);
            return this;
        }

        public a b(v1.b... migrations) {
            kotlin.jvm.internal.k.f(migrations, "migrations");
            for (v1.b bVar : migrations) {
                this.f4556q.add(Integer.valueOf(bVar.f17680a));
                this.f4556q.add(Integer.valueOf(bVar.f17681b));
            }
            this.f4554o.b((v1.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a c() {
            this.f4549j = true;
            return this;
        }

        public RoomDatabase d() {
            a2.d.c kVar;
            a2.d.c cVar;
            RoomDatabase roomDatabase;
            Executor executor = this.f4546g;
            if (executor == null && this.f4547h == null) {
                Executor executorF = o.c.f();
                this.f4547h = executorF;
                this.f4546g = executorF;
            } else if (executor != null && this.f4547h == null) {
                this.f4547h = executor;
            } else if (executor == null) {
                this.f4546g = this.f4547h;
            }
            v.b(this.f4556q, this.f4555p);
            z1.c cVar2 = this.f4564y;
            if (cVar2 == null && this.f4548i == null) {
                kVar = new b2.g();
            } else if (cVar2 == null) {
                kVar = this.f4548i;
            } else {
                if (this.f4548i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                kVar = null;
            }
            boolean z10 = this.f4552m > 0;
            boolean z11 = (this.f4561v == null && this.f4562w == null && this.f4563x == null) ? false : true;
            if (kVar != null) {
                if (z10) {
                    if (this.f4542c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.f4552m;
                    TimeUnit timeUnit = this.f4553n;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    kVar = new androidx.room.support.i(kVar, new AutoCloser(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.f4542c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.f4561v;
                    int i10 = str == null ? 0 : 1;
                    File file = this.f4562w;
                    int i11 = file == null ? 0 : 1;
                    Callable callable = this.f4563x;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    kVar = new androidx.room.support.k(str, file, callable, kVar);
                }
                cVar = kVar;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z10) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z11) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.f4541b;
            String str2 = this.f4542c;
            d dVar = this.f4554o;
            List list = this.f4544e;
            boolean z12 = this.f4549j;
            JournalMode journalModeB = this.f4550k.b(context);
            Executor executor2 = this.f4546g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f4547h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.room.d dVar2 = new androidx.room.d(context, str2, cVar, dVar, list, z12, journalModeB, executor2, executor3, this.f4551l, this.f4558s, this.f4559t, this.f4555p, this.f4561v, this.f4562w, this.f4563x, null, this.f4545f, this.f4557r, this.f4560u, this.f4564y, this.f4565z);
            dVar2.f(this.A);
            m8.a aVar = this.f4543d;
            if (aVar == null || (roomDatabase = (RoomDatabase) aVar.invoke()) == null) {
                roomDatabase = (RoomDatabase) androidx.room.util.e.b(l8.a.a(this.f4540a), null, 2, null);
            }
            roomDatabase.G(dVar2);
            return roomDatabase;
        }

        public final a e(boolean z10) {
            this.f4558s = false;
            this.f4559t = true;
            this.f4560u = z10;
            return this;
        }

        public a f(a2.d.c cVar) {
            this.f4548i = cVar;
            return this;
        }

        public a g(Executor executor) {
            kotlin.jvm.internal.k.f(executor, "executor");
            if (this.f4565z != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f4546g = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class b {
        public void a(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
        }

        public void b(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                a(((androidx.room.driver.a) connection).a());
            }
        }

        public void c(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
        }

        public void d(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                c(((androidx.room.driver.a) connection).a());
            }
        }

        public void e(a2.c db) {
            kotlin.jvm.internal.k.f(db, "db");
        }

        public void f(z1.b connection) {
            kotlin.jvm.internal.k.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                e(((androidx.room.driver.a) connection).a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f4566a = new LinkedHashMap();

        public final void a(v1.b migration) {
            kotlin.jvm.internal.k.f(migration, "migration");
            int i10 = migration.f17680a;
            int i11 = migration.f17681b;
            Map map = this.f4566a;
            Integer numValueOf = Integer.valueOf(i10);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i11)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i11), migration);
        }

        public void b(v1.b... migrations) {
            kotlin.jvm.internal.k.f(migrations, "migrations");
            for (v1.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int i10, int i11) {
            return androidx.room.util.f.a(this, i10, i11);
        }

        public Map d() {
            return this.f4566a;
        }

        public final Pair e(int i10) {
            TreeMap treeMap = (TreeMap) this.f4566a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return z7.g.a(treeMap, treeMap.descendingKeySet());
        }

        public final Pair f(int i10) {
            TreeMap treeMap = (TreeMap) this.f4566a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return z7.g.a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class e {
    }

    private final void H() {
        f();
        a2.c cVarT = v().T();
        if (!cVarT.p0()) {
            u().B();
        }
        if (cVarT.v0()) {
            cVarT.P();
        } else {
            cVarT.q();
        }
    }

    private final void I() {
        v().T().Y();
        if (F()) {
            return;
        }
        u().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        kotlinx.coroutines.l0 l0Var = this.f4523a;
        r rVar = null;
        if (l0Var == null) {
            kotlin.jvm.internal.k.u("coroutineScope");
            l0Var = null;
        }
        m0.d(l0Var, null, 1, null);
        u().z();
        r rVar2 = this.f4527e;
        if (rVar2 == null) {
            kotlin.jvm.internal.k.u("connectionManager");
        } else {
            rVar = rVar2;
        }
        rVar.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m i(RoomDatabase roomDatabase, a2.c it) {
        kotlin.jvm.internal.k.f(it, "it");
        roomDatabase.H();
        return z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2.d k(RoomDatabase roomDatabase, androidx.room.d config) {
        kotlin.jvm.internal.k.f(config, "config");
        return roomDatabase.o(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m q(RoomDatabase roomDatabase, a2.c it) {
        kotlin.jvm.internal.k.f(it, "it");
        roomDatabase.I();
        return z7.m.f18828a;
    }

    public final Map A() {
        return z();
    }

    protected Map B() {
        return kotlin.collections.w.h();
    }

    public final kotlin.coroutines.d C() {
        kotlin.coroutines.d dVar = this.f4524b;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.k.u("transactionContext");
        return null;
    }

    public final boolean D() {
        return this.f4534l;
    }

    public final boolean E() {
        r rVar = this.f4527e;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar = null;
        }
        return rVar.G() != null;
    }

    public boolean F() {
        return L() && v().T().p0();
    }

    public void G(androidx.room.d configuration) {
        kotlin.coroutines.d dVarQ;
        kotlin.jvm.internal.k.f(configuration, "configuration");
        this.f4534l = configuration.d();
        this.f4527e = l(configuration);
        this.f4528f = m();
        v.a(this, configuration);
        v.c(this, configuration);
        kotlin.coroutines.d dVar = configuration.f4672u;
        kotlinx.coroutines.l0 l0Var = null;
        if (dVar != null) {
            kotlin.coroutines.d.b bVarA = dVar.a(kotlin.coroutines.c.f14981b);
            kotlin.jvm.internal.k.d(bVarA, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            kotlinx.coroutines.h0 h0Var = (kotlinx.coroutines.h0) bVarA;
            Executor executorA = n1.a(h0Var);
            this.f4525c = executorA;
            if (executorA == null) {
                kotlin.jvm.internal.k.u("internalQueryExecutor");
                executorA = null;
            }
            this.f4526d = new g0(executorA);
            this.f4523a = m0.a(configuration.f4672u.f(m2.a((u1) configuration.f4672u.a(u1.f15345f))));
            if (E()) {
                kotlinx.coroutines.l0 l0Var2 = this.f4523a;
                if (l0Var2 == null) {
                    kotlin.jvm.internal.k.u("coroutineScope");
                    l0Var2 = null;
                }
                dVarQ = l0Var2.q().f(h0Var.G0(1));
            } else {
                kotlinx.coroutines.l0 l0Var3 = this.f4523a;
                if (l0Var3 == null) {
                    kotlin.jvm.internal.k.u("coroutineScope");
                    l0Var3 = null;
                }
                dVarQ = l0Var3.q();
            }
            this.f4524b = dVarQ;
        } else {
            this.f4525c = configuration.f4659h;
            this.f4526d = new g0(configuration.f4660i);
            Executor executor = this.f4525c;
            if (executor == null) {
                kotlin.jvm.internal.k.u("internalQueryExecutor");
                executor = null;
            }
            kotlinx.coroutines.l0 l0VarA = m0.a(n1.b(executor).f(m2.b(null, 1, null)));
            this.f4523a = l0VarA;
            if (l0VarA == null) {
                kotlin.jvm.internal.k.u("coroutineScope");
                l0VarA = null;
            }
            kotlin.coroutines.d dVarQ2 = l0VarA.q();
            Executor executor2 = this.f4526d;
            if (executor2 == null) {
                kotlin.jvm.internal.k.u("internalTransactionExecutor");
                executor2 = null;
            }
            this.f4524b = dVarQ2.f(n1.b(executor2));
        }
        this.f4530h = configuration.f4657f;
        r rVar = this.f4527e;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar = null;
        }
        a2.d dVarG = rVar.G();
        if (dVarG != null) {
            while (!(dVarG instanceof androidx.room.support.j)) {
                if (!(dVarG instanceof androidx.room.e)) {
                    dVarG = null;
                    break;
                }
                dVarG = ((androidx.room.e) dVarG).a();
            }
        } else {
            dVarG = null;
            break;
        }
        androidx.room.support.j jVar = (androidx.room.support.j) dVarG;
        if (jVar != null) {
            jVar.e(configuration);
        }
        r rVar2 = this.f4527e;
        if (rVar2 == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar2 = null;
        }
        a2.d dVarG2 = rVar2.G();
        if (dVarG2 != null) {
            while (!(dVarG2 instanceof AutoClosingRoomOpenHelper)) {
                if (!(dVarG2 instanceof androidx.room.e)) {
                    dVarG2 = null;
                    break;
                }
                dVarG2 = ((androidx.room.e) dVarG2).a();
            }
        } else {
            dVarG2 = null;
            break;
        }
        AutoClosingRoomOpenHelper autoClosingRoomOpenHelper = (AutoClosingRoomOpenHelper) dVarG2;
        if (autoClosingRoomOpenHelper != null) {
            this.f4531i = autoClosingRoomOpenHelper.b();
            AutoCloser autoCloserB = autoClosingRoomOpenHelper.b();
            kotlinx.coroutines.l0 l0Var4 = this.f4523a;
            if (l0Var4 == null) {
                kotlin.jvm.internal.k.u("coroutineScope");
            } else {
                l0Var = l0Var4;
            }
            autoCloserB.k(l0Var);
            u().y(autoClosingRoomOpenHelper.b());
        }
        if (configuration.f4661j != null) {
            if (configuration.f4653b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            u().n(configuration.f4652a, configuration.f4653b, configuration.f4661j);
        }
    }

    protected final void J(z1.b connection) {
        kotlin.jvm.internal.k.f(connection, "connection");
        u().o(connection);
    }

    public final boolean K() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean L() {
        r rVar = this.f4527e;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar = null;
        }
        return rVar.J();
    }

    public Object N(Callable body) {
        kotlin.jvm.internal.k.f(body, "body");
        h();
        try {
            Object objCall = body.call();
            P();
            return objCall;
        } finally {
            p();
        }
    }

    public void O(Runnable body) {
        kotlin.jvm.internal.k.f(body, "body");
        h();
        try {
            body.run();
            P();
        } finally {
            p();
        }
    }

    public void P() {
        v().T().N();
    }

    public final Object Q(boolean z10, m8.p pVar, e8.c cVar) {
        r rVar = this.f4527e;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar = null;
        }
        return rVar.K(z10, pVar, cVar);
    }

    public final void e(s8.c kclass, Object converter) {
        kotlin.jvm.internal.k.f(kclass, "kclass");
        kotlin.jvm.internal.k.f(converter, "converter");
        this.f4533k.put(kclass, converter);
    }

    public void f() {
        if (!this.f4530h && K()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void g() {
        if (E() && !F() && this.f4532j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void h() {
        f();
        AutoCloser autoCloser = this.f4531i;
        if (autoCloser == null) {
            H();
        } else {
            autoCloser.h(new m8.l() { // from class: androidx.room.t
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return RoomDatabase.i(this.f4790a, (a2.c) obj);
                }
            });
        }
    }

    public List j(Map autoMigrationSpecs) {
        kotlin.jvm.internal.k.f(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.w.e(autoMigrationSpecs.size()));
        for (Map.Entry entry : autoMigrationSpecs.entrySet()) {
            linkedHashMap.put(l8.a.a((s8.c) entry.getKey()), entry.getValue());
        }
        return r(linkedHashMap);
    }

    public final r l(androidx.room.d configuration) {
        y yVar;
        kotlin.jvm.internal.k.f(configuration, "configuration");
        try {
            z zVarN = n();
            kotlin.jvm.internal.k.d(zVarN, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            yVar = (y) zVarN;
        } catch (NotImplementedError unused) {
            yVar = null;
        }
        return yVar == null ? new r(configuration, new m8.l() { // from class: androidx.room.u
            @Override // m8.l
            public final Object invoke(Object obj) {
                return RoomDatabase.k(this.f4791a, (d) obj);
            }
        }) : new r(configuration, yVar);
    }

    protected abstract InvalidationTracker m();

    protected z n() {
        throw new NotImplementedError(null, 1, null);
    }

    protected a2.d o(androidx.room.d config) {
        kotlin.jvm.internal.k.f(config, "config");
        throw new NotImplementedError(null, 1, null);
    }

    public void p() {
        AutoCloser autoCloser = this.f4531i;
        if (autoCloser == null) {
            I();
        } else {
            autoCloser.h(new m8.l() { // from class: androidx.room.s
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return RoomDatabase.q(this.f4735a, (a2.c) obj);
                }
            });
        }
    }

    public List r(Map autoMigrationSpecs) {
        kotlin.jvm.internal.k.f(autoMigrationSpecs, "autoMigrationSpecs");
        return kotlin.collections.k.l();
    }

    public final u1.a s() {
        return this.f4529g;
    }

    public final kotlinx.coroutines.l0 t() {
        kotlinx.coroutines.l0 l0Var = this.f4523a;
        if (l0Var != null) {
            return l0Var;
        }
        kotlin.jvm.internal.k.u("coroutineScope");
        return null;
    }

    public InvalidationTracker u() {
        InvalidationTracker invalidationTracker = this.f4528f;
        if (invalidationTracker != null) {
            return invalidationTracker;
        }
        kotlin.jvm.internal.k.u("internalTracker");
        return null;
    }

    public a2.d v() {
        r rVar = this.f4527e;
        if (rVar == null) {
            kotlin.jvm.internal.k.u("connectionManager");
            rVar = null;
        }
        a2.d dVarG = rVar.G();
        if (dVarG != null) {
            return dVarG;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final kotlin.coroutines.d w() {
        kotlinx.coroutines.l0 l0Var = this.f4523a;
        if (l0Var == null) {
            kotlin.jvm.internal.k.u("coroutineScope");
            l0Var = null;
        }
        return l0Var.q();
    }

    public Set x() {
        Set setY = y();
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(setY, 10));
        Iterator it = setY.iterator();
        while (it.hasNext()) {
            arrayList.add(l8.a.c((Class) it.next()));
        }
        return kotlin.collections.k.o0(arrayList);
    }

    public Set y() {
        return kotlin.collections.c0.e();
    }

    protected Map z() {
        Set<Map.Entry> setEntrySet = B().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(r8.g.b(kotlin.collections.w.e(kotlin.collections.k.w(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            s8.c cVarC = l8.a.c(cls);
            ArrayList arrayList = new ArrayList(kotlin.collections.k.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(l8.a.c((Class) it.next()));
            }
            Pair pairA = z7.g.a(cVarC, arrayList);
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return linkedHashMap;
    }
}
