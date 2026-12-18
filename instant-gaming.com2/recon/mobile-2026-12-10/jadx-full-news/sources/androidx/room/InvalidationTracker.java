package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.support.AutoCloser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class InvalidationTracker {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f4472o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f4473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f4476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TriggerBasedInvalidationTracker f4477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReentrantLock f4479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCloser f4480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.a f4481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m8.a f4482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f4483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Intent f4484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MultiInstanceInvalidationClient f4485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f4486n;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f4487a;

        public b(String[] tables) {
            kotlin.jvm.internal.k.f(tables, "tables");
            this.f4487a = tables;
        }

        public final String[] a() {
            return this.f4487a;
        }

        public abstract boolean b();

        public abstract void c(Set set);
    }

    public InvalidationTracker(RoomDatabase database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        kotlin.jvm.internal.k.f(database, "database");
        kotlin.jvm.internal.k.f(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.k.f(viewTables, "viewTables");
        kotlin.jvm.internal.k.f(tableNames, "tableNames");
        this.f4473a = database;
        this.f4474b = shadowTablesMap;
        this.f4475c = viewTables;
        this.f4476d = tableNames;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(database, shadowTablesMap, viewTables, tableNames, database.D(), new InvalidationTracker$implementation$1(this));
        this.f4477e = triggerBasedInvalidationTracker;
        this.f4478f = new LinkedHashMap();
        this.f4479g = new ReentrantLock();
        this.f4481i = new m8.a() { // from class: androidx.room.k
            @Override // m8.a
            public final Object invoke() {
                return InvalidationTracker.t(this.f4719a);
            }
        };
        this.f4482j = new m8.a() { // from class: androidx.room.l
            @Override // m8.a
            public final Object invoke() {
                return InvalidationTracker.s(this.f4720a);
            }
        };
        this.f4483k = new j(database);
        this.f4486n = new Object();
        triggerBasedInvalidationTracker.u(new m8.a() { // from class: androidx.room.m
            @Override // m8.a
            public final Object invoke() {
                return Boolean.valueOf(InvalidationTracker.d(this.f4721a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(InvalidationTracker invalidationTracker) {
        return !invalidationTracker.f4473a.E() || invalidationTracker.f4473a.L();
    }

    private final boolean h(b bVar) {
        Pair pairY = this.f4477e.y(bVar.a());
        String[] strArr = (String[]) pairY.a();
        int[] iArr = (int[]) pairY.b();
        n nVar = new n(bVar, iArr, strArr);
        ReentrantLock reentrantLock = this.f4479g;
        reentrantLock.lock();
        try {
            n nVar2 = this.f4478f.containsKey(bVar) ? (n) kotlin.collections.w.i(this.f4478f, bVar) : (n) this.f4478f.put(bVar, nVar);
            reentrantLock.unlock();
            return nVar2 == null && this.f4477e.p(iArr);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    private final List k() {
        ReentrantLock reentrantLock = this.f4479g;
        reentrantLock.lock();
        try {
            return kotlin.collections.k.k0(this.f4478f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(Set set) {
        ReentrantLock reentrantLock = this.f4479g;
        reentrantLock.lock();
        try {
            List listK0 = kotlin.collections.k.k0(this.f4478f.values());
            reentrantLock.unlock();
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                ((n) it.next()).c(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        synchronized (this.f4486n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4485m;
                if (multiInstanceInvalidationClient != null) {
                    List listK = k();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listK) {
                        if (!((b) obj).b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        multiInstanceInvalidationClient.l();
                    }
                }
                this.f4477e.s();
                z7.m mVar = z7.m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m s(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f4480h;
        if (autoCloser != null) {
            autoCloser.g();
        }
        return z7.m.f18828a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m t(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f4480h;
        if (autoCloser != null) {
            autoCloser.j();
        }
        return z7.m.f18828a;
    }

    private final boolean x(b bVar) {
        ReentrantLock reentrantLock = this.f4479g;
        reentrantLock.lock();
        try {
            n nVar = (n) this.f4478f.remove(bVar);
            reentrantLock.unlock();
            return nVar != null && this.f4477e.q(nVar.b());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object A(e8.c cVar) throws Throwable {
        if (this.f4473a.E() && !this.f4473a.L()) {
            return z7.m.f18828a;
        }
        Object objX = this.f4477e.x(cVar);
        return objX == kotlin.coroutines.intrinsics.a.f() ? objX : z7.m.f18828a;
    }

    public final void B() {
        RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$syncBlocking$1(this, null));
    }

    public final void i(b observer) {
        kotlin.jvm.internal.k.f(observer, "observer");
        if (!observer.b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        h(observer);
    }

    public final kotlinx.coroutines.flow.b j(String[] tables, boolean z10) {
        kotlin.jvm.internal.k.f(tables, "tables");
        Pair pairY = this.f4477e.y(tables);
        String[] strArr = (String[]) pairY.a();
        kotlinx.coroutines.flow.b bVarM = this.f4477e.m(strArr, (int[]) pairY.b(), z10);
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4485m;
        kotlinx.coroutines.flow.b bVarH = multiInstanceInvalidationClient != null ? multiInstanceInvalidationClient.h(strArr) : null;
        return bVarH != null ? kotlinx.coroutines.flow.d.s(bVarM, bVarH) : bVarM;
    }

    public final RoomDatabase l() {
        return this.f4473a;
    }

    public final String[] m() {
        return this.f4476d;
    }

    public final void n(Context context, String name, Intent serviceIntent) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(serviceIntent, "serviceIntent");
        this.f4484l = serviceIntent;
        this.f4485m = new MultiInstanceInvalidationClient(context, name, this);
    }

    public final void o(z1.b connection) {
        kotlin.jvm.internal.k.f(connection, "connection");
        this.f4477e.l(connection);
        synchronized (this.f4486n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4485m;
                if (multiInstanceInvalidationClient != null) {
                    Intent intent = this.f4484l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    multiInstanceInvalidationClient.k(intent);
                    z7.m mVar = z7.m.f18828a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Set tables) {
        kotlin.jvm.internal.k.f(tables, "tables");
        ReentrantLock reentrantLock = this.f4479g;
        reentrantLock.lock();
        try {
            List<n> listK0 = kotlin.collections.k.k0(this.f4478f.values());
            reentrantLock.unlock();
            for (n nVar : listK0) {
                if (!nVar.a().b()) {
                    nVar.d(tables);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void u() {
        this.f4477e.r(this.f4481i, this.f4482j);
    }

    public void v() {
        this.f4477e.r(this.f4481i, this.f4482j);
    }

    public void w(b observer) {
        kotlin.jvm.internal.k.f(observer, "observer");
        if (x(observer)) {
            RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$removeObserver$1(this, null));
        }
    }

    public final void y(AutoCloser autoCloser) {
        kotlin.jvm.internal.k.f(autoCloser, "autoCloser");
        this.f4480h = autoCloser;
        autoCloser.m(new InvalidationTracker$setAutoCloser$1(this));
    }

    public final void z() {
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4485m;
        if (multiInstanceInvalidationClient != null) {
            multiInstanceInvalidationClient.l();
        }
    }
}
