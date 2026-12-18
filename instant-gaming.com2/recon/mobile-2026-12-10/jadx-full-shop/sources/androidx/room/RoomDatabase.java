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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f4517m = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private kotlinx.coroutines.l0 f4518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private kotlin.coroutines.d f4519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f4520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f4521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f4522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InvalidationTracker f4523f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AutoCloser f4526i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u1.a f4524g = new u1.a(new RoomDatabase$closeBarrier$1(this));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ThreadLocal f4527j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f4528k = new LinkedHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4529l = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4534i = kotlin.enums.a.a(a());

        public final JournalMode b(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {
        private boolean A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s8.c f4535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f4536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f4537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m8.a f4538d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f4539e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f4540f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Executor f4541g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Executor f4542h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private a2.d.c f4543i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f4544j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private JournalMode f4545k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Intent f4546l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f4547m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private TimeUnit f4548n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final d f4549o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Set f4550p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Set f4551q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List f4552r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f4553s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f4554t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f4555u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private String f4556v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private File f4557w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Callable f4558x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private z1.c f4559y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private kotlin.coroutines.d f4560z;

        public a(Context context, Class klass, String str) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(klass, "klass");
            this.f4539e = new ArrayList();
            this.f4540f = new ArrayList();
            this.f4545k = JournalMode.AUTOMATIC;
            this.f4547m = -1L;
            this.f4549o = new d();
            this.f4550p = new LinkedHashSet();
            this.f4551q = new LinkedHashSet();
            this.f4552r = new ArrayList();
            this.f4553s = true;
            this.A = true;
            this.f4535a = l8.a.c(klass);
            this.f4536b = context;
            this.f4537c = str;
            this.f4538d = null;
        }

        public a a(b callback) {
            kotlin.jvm.internal.j.f(callback, "callback");
            this.f4539e.add(callback);
            return this;
        }

        public a b(v1.b... migrations) {
            kotlin.jvm.internal.j.f(migrations, "migrations");
            for (v1.b bVar : migrations) {
                this.f4551q.add(Integer.valueOf(bVar.f17695a));
                this.f4551q.add(Integer.valueOf(bVar.f17696b));
            }
            this.f4549o.b((v1.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a c() {
            this.f4544j = true;
            return this;
        }

        public RoomDatabase d() {
            a2.d.c kVar;
            a2.d.c cVar;
            RoomDatabase roomDatabase;
            Executor executor = this.f4541g;
            if (executor == null && this.f4542h == null) {
                Executor executorF = o.c.f();
                this.f4542h = executorF;
                this.f4541g = executorF;
            } else if (executor != null && this.f4542h == null) {
                this.f4542h = executor;
            } else if (executor == null) {
                this.f4541g = this.f4542h;
            }
            v.b(this.f4551q, this.f4550p);
            z1.c cVar2 = this.f4559y;
            if (cVar2 == null && this.f4543i == null) {
                kVar = new b2.g();
            } else if (cVar2 == null) {
                kVar = this.f4543i;
            } else {
                if (this.f4543i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                kVar = null;
            }
            boolean z10 = this.f4547m > 0;
            boolean z11 = (this.f4556v == null && this.f4557w == null && this.f4558x == null) ? false : true;
            if (kVar != null) {
                if (z10) {
                    if (this.f4537c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.f4547m;
                    TimeUnit timeUnit = this.f4548n;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    kVar = new androidx.room.support.i(kVar, new AutoCloser(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.f4537c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.f4556v;
                    int i10 = str == null ? 0 : 1;
                    File file = this.f4557w;
                    int i11 = file == null ? 0 : 1;
                    Callable callable = this.f4558x;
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
            Context context = this.f4536b;
            String str2 = this.f4537c;
            d dVar = this.f4549o;
            List list = this.f4539e;
            boolean z12 = this.f4544j;
            JournalMode journalModeB = this.f4545k.b(context);
            Executor executor2 = this.f4541g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f4542h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.room.d dVar2 = new androidx.room.d(context, str2, cVar, dVar, list, z12, journalModeB, executor2, executor3, this.f4546l, this.f4553s, this.f4554t, this.f4550p, this.f4556v, this.f4557w, this.f4558x, null, this.f4540f, this.f4552r, this.f4555u, this.f4559y, this.f4560z);
            dVar2.f(this.A);
            m8.a aVar = this.f4538d;
            if (aVar == null || (roomDatabase = (RoomDatabase) aVar.invoke()) == null) {
                roomDatabase = (RoomDatabase) androidx.room.util.e.b(l8.a.a(this.f4535a), null, 2, null);
            }
            roomDatabase.G(dVar2);
            return roomDatabase;
        }

        public final a e(boolean z10) {
            this.f4553s = false;
            this.f4554t = true;
            this.f4555u = z10;
            return this;
        }

        public a f(a2.d.c cVar) {
            this.f4543i = cVar;
            return this;
        }

        public a g(Executor executor) {
            kotlin.jvm.internal.j.f(executor, "executor");
            if (this.f4560z != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f4541g = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class b {
        public void a(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
        }

        public void b(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                a(((androidx.room.driver.a) connection).a());
            }
        }

        public void c(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
        }

        public void d(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                c(((androidx.room.driver.a) connection).a());
            }
        }

        public void e(a2.c db) {
            kotlin.jvm.internal.j.f(db, "db");
        }

        public void f(z1.b connection) {
            kotlin.jvm.internal.j.f(connection, "connection");
            if (connection instanceof androidx.room.driver.a) {
                e(((androidx.room.driver.a) connection).a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f4561a = new LinkedHashMap();

        public final void a(v1.b migration) {
            kotlin.jvm.internal.j.f(migration, "migration");
            int i10 = migration.f17695a;
            int i11 = migration.f17696b;
            Map map = this.f4561a;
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
            kotlin.jvm.internal.j.f(migrations, "migrations");
            for (v1.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int i10, int i11) {
            return androidx.room.util.f.a(this, i10, i11);
        }

        public Map d() {
            return this.f4561a;
        }

        public final Pair e(int i10) {
            TreeMap treeMap = (TreeMap) this.f4561a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return z7.g.a(treeMap, treeMap.descendingKeySet());
        }

        public final Pair f(int i10) {
            TreeMap treeMap = (TreeMap) this.f4561a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return z7.g.a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        kotlinx.coroutines.l0 l0Var = this.f4518a;
        r rVar = null;
        if (l0Var == null) {
            kotlin.jvm.internal.j.u("coroutineScope");
            l0Var = null;
        }
        m0.d(l0Var, null, 1, null);
        u().z();
        r rVar2 = this.f4522e;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.u("connectionManager");
        } else {
            rVar = rVar2;
        }
        rVar.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m i(RoomDatabase roomDatabase, a2.c it) {
        kotlin.jvm.internal.j.f(it, "it");
        roomDatabase.H();
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2.d k(RoomDatabase roomDatabase, androidx.room.d config) {
        kotlin.jvm.internal.j.f(config, "config");
        return roomDatabase.o(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m q(RoomDatabase roomDatabase, a2.c it) {
        kotlin.jvm.internal.j.f(it, "it");
        roomDatabase.I();
        return z7.m.f18844a;
    }

    public final Map A() {
        return z();
    }

    protected Map B() {
        return kotlin.collections.w.h();
    }

    public final kotlin.coroutines.d C() {
        kotlin.coroutines.d dVar = this.f4519b;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.j.u("transactionContext");
        return null;
    }

    public final boolean D() {
        return this.f4529l;
    }

    public final boolean E() {
        r rVar = this.f4522e;
        if (rVar == null) {
            kotlin.jvm.internal.j.u("connectionManager");
            rVar = null;
        }
        return rVar.G() != null;
    }

    public boolean F() {
        return L() && v().T().p0();
    }

    public void G(androidx.room.d configuration) {
        kotlin.coroutines.d dVarQ;
        kotlin.jvm.internal.j.f(configuration, "configuration");
        this.f4529l = configuration.d();
        this.f4522e = l(configuration);
        this.f4523f = m();
        v.a(this, configuration);
        v.c(this, configuration);
        kotlin.coroutines.d dVar = configuration.f4667u;
        kotlinx.coroutines.l0 l0Var = null;
        if (dVar != null) {
            kotlin.coroutines.d.b bVarA = dVar.a(kotlin.coroutines.c.f14998b);
            kotlin.jvm.internal.j.d(bVarA, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            kotlinx.coroutines.h0 h0Var = (kotlinx.coroutines.h0) bVarA;
            Executor executorA = n1.a(h0Var);
            this.f4520c = executorA;
            if (executorA == null) {
                kotlin.jvm.internal.j.u("internalQueryExecutor");
                executorA = null;
            }
            this.f4521d = new g0(executorA);
            this.f4518a = m0.a(configuration.f4667u.f(m2.a((u1) configuration.f4667u.a(u1.f15361f))));
            if (E()) {
                kotlinx.coroutines.l0 l0Var2 = this.f4518a;
                if (l0Var2 == null) {
                    kotlin.jvm.internal.j.u("coroutineScope");
                    l0Var2 = null;
                }
                dVarQ = l0Var2.q().f(h0Var.G0(1));
            } else {
                kotlinx.coroutines.l0 l0Var3 = this.f4518a;
                if (l0Var3 == null) {
                    kotlin.jvm.internal.j.u("coroutineScope");
                    l0Var3 = null;
                }
                dVarQ = l0Var3.q();
            }
            this.f4519b = dVarQ;
        } else {
            this.f4520c = configuration.f4654h;
            this.f4521d = new g0(configuration.f4655i);
            Executor executor = this.f4520c;
            if (executor == null) {
                kotlin.jvm.internal.j.u("internalQueryExecutor");
                executor = null;
            }
            kotlinx.coroutines.l0 l0VarA = m0.a(n1.b(executor).f(m2.b(null, 1, null)));
            this.f4518a = l0VarA;
            if (l0VarA == null) {
                kotlin.jvm.internal.j.u("coroutineScope");
                l0VarA = null;
            }
            kotlin.coroutines.d dVarQ2 = l0VarA.q();
            Executor executor2 = this.f4521d;
            if (executor2 == null) {
                kotlin.jvm.internal.j.u("internalTransactionExecutor");
                executor2 = null;
            }
            this.f4519b = dVarQ2.f(n1.b(executor2));
        }
        this.f4525h = configuration.f4652f;
        r rVar = this.f4522e;
        if (rVar == null) {
            kotlin.jvm.internal.j.u("connectionManager");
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
        r rVar2 = this.f4522e;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.u("connectionManager");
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
            this.f4526i = autoClosingRoomOpenHelper.b();
            AutoCloser autoCloserB = autoClosingRoomOpenHelper.b();
            kotlinx.coroutines.l0 l0Var4 = this.f4518a;
            if (l0Var4 == null) {
                kotlin.jvm.internal.j.u("coroutineScope");
            } else {
                l0Var = l0Var4;
            }
            autoCloserB.k(l0Var);
            u().y(autoClosingRoomOpenHelper.b());
        }
        if (configuration.f4656j != null) {
            if (configuration.f4648b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            u().n(configuration.f4647a, configuration.f4648b, configuration.f4656j);
        }
    }

    protected final void J(z1.b connection) {
        kotlin.jvm.internal.j.f(connection, "connection");
        u().o(connection);
    }

    public final boolean K() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean L() {
        r rVar = this.f4522e;
        if (rVar == null) {
            kotlin.jvm.internal.j.u("connectionManager");
            rVar = null;
        }
        return rVar.J();
    }

    public Object N(Callable body) {
        kotlin.jvm.internal.j.f(body, "body");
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
        kotlin.jvm.internal.j.f(body, "body");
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
        r rVar = this.f4522e;
        if (rVar == null) {
            kotlin.jvm.internal.j.u("connectionManager");
            rVar = null;
        }
        return rVar.K(z10, pVar, cVar);
    }

    public final void e(s8.c kclass, Object converter) {
        kotlin.jvm.internal.j.f(kclass, "kclass");
        kotlin.jvm.internal.j.f(converter, "converter");
        this.f4528k.put(kclass, converter);
    }

    public void f() {
        if (!this.f4525h && K()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void g() {
        if (E() && !F() && this.f4527j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void h() {
        f();
        AutoCloser autoCloser = this.f4526i;
        if (autoCloser == null) {
            H();
        } else {
            autoCloser.h(new m8.l() { // from class: androidx.room.t
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return RoomDatabase.i(this.f4785a, (a2.c) obj);
                }
            });
        }
    }

    public List j(Map autoMigrationSpecs) {
        kotlin.jvm.internal.j.f(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.w.e(autoMigrationSpecs.size()));
        for (Map.Entry entry : autoMigrationSpecs.entrySet()) {
            linkedHashMap.put(l8.a.a((s8.c) entry.getKey()), entry.getValue());
        }
        return r(linkedHashMap);
    }

    public final r l(androidx.room.d configuration) {
        y yVar;
        kotlin.jvm.internal.j.f(configuration, "configuration");
        try {
            z zVarN = n();
            kotlin.jvm.internal.j.d(zVarN, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            yVar = (y) zVarN;
        } catch (NotImplementedError unused) {
            yVar = null;
        }
        return yVar == null ? new r(configuration, new m8.l() { // from class: androidx.room.u
            @Override // m8.l
            public final Object invoke(Object obj) {
                return RoomDatabase.k(this.f4786a, (d) obj);
            }
        }) : new r(configuration, yVar);
    }

    protected abstract InvalidationTracker m();

    protected z n() {
        throw new NotImplementedError(null, 1, null);
    }

    protected a2.d o(androidx.room.d config) {
        kotlin.jvm.internal.j.f(config, "config");
        throw new NotImplementedError(null, 1, null);
    }

    public void p() {
        AutoCloser autoCloser = this.f4526i;
        if (autoCloser == null) {
            I();
        } else {
            autoCloser.h(new m8.l() { // from class: androidx.room.s
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return RoomDatabase.q(this.f4730a, (a2.c) obj);
                }
            });
        }
    }

    public List r(Map autoMigrationSpecs) {
        kotlin.jvm.internal.j.f(autoMigrationSpecs, "autoMigrationSpecs");
        return kotlin.collections.k.l();
    }

    public final u1.a s() {
        return this.f4524g;
    }

    public final kotlinx.coroutines.l0 t() {
        kotlinx.coroutines.l0 l0Var = this.f4518a;
        if (l0Var != null) {
            return l0Var;
        }
        kotlin.jvm.internal.j.u("coroutineScope");
        return null;
    }

    public InvalidationTracker u() {
        InvalidationTracker invalidationTracker = this.f4523f;
        if (invalidationTracker != null) {
            return invalidationTracker;
        }
        kotlin.jvm.internal.j.u("internalTracker");
        return null;
    }

    public a2.d v() {
        r rVar = this.f4522e;
        if (rVar == null) {
            kotlin.jvm.internal.j.u("connectionManager");
            rVar = null;
        }
        a2.d dVarG = rVar.G();
        if (dVarG != null) {
            return dVarG;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final kotlin.coroutines.d w() {
        kotlinx.coroutines.l0 l0Var = this.f4518a;
        if (l0Var == null) {
            kotlin.jvm.internal.j.u("coroutineScope");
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
