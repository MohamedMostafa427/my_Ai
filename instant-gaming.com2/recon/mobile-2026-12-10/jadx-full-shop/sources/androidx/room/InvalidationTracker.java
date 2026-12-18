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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class InvalidationTracker {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f4467o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RoomDatabase f4468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f4470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f4471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TriggerBasedInvalidationTracker f4472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReentrantLock f4474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCloser f4475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.a f4476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m8.a f4477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f4478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Intent f4479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MultiInstanceInvalidationClient f4480m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f4481n;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f4482a;

        public b(String[] tables) {
            kotlin.jvm.internal.j.f(tables, "tables");
            this.f4482a = tables;
        }

        public final String[] a() {
            return this.f4482a;
        }

        public abstract boolean b();

        public abstract void c(Set set);
    }

    public InvalidationTracker(RoomDatabase database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        kotlin.jvm.internal.j.f(database, "database");
        kotlin.jvm.internal.j.f(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.j.f(viewTables, "viewTables");
        kotlin.jvm.internal.j.f(tableNames, "tableNames");
        this.f4468a = database;
        this.f4469b = shadowTablesMap;
        this.f4470c = viewTables;
        this.f4471d = tableNames;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(database, shadowTablesMap, viewTables, tableNames, database.D(), new InvalidationTracker$implementation$1(this));
        this.f4472e = triggerBasedInvalidationTracker;
        this.f4473f = new LinkedHashMap();
        this.f4474g = new ReentrantLock();
        this.f4476i = new m8.a() { // from class: androidx.room.k
            @Override // m8.a
            public final Object invoke() {
                return InvalidationTracker.t(this.f4714a);
            }
        };
        this.f4477j = new m8.a() { // from class: androidx.room.l
            @Override // m8.a
            public final Object invoke() {
                return InvalidationTracker.s(this.f4715a);
            }
        };
        this.f4478k = new j(database);
        this.f4481n = new Object();
        triggerBasedInvalidationTracker.u(new m8.a() { // from class: androidx.room.m
            @Override // m8.a
            public final Object invoke() {
                return Boolean.valueOf(InvalidationTracker.d(this.f4716a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(InvalidationTracker invalidationTracker) {
        return !invalidationTracker.f4468a.E() || invalidationTracker.f4468a.L();
    }

    private final boolean h(b bVar) {
        Pair pairY = this.f4472e.y(bVar.a());
        String[] strArr = (String[]) pairY.a();
        int[] iArr = (int[]) pairY.b();
        n nVar = new n(bVar, iArr, strArr);
        ReentrantLock reentrantLock = this.f4474g;
        reentrantLock.lock();
        try {
            n nVar2 = this.f4473f.containsKey(bVar) ? (n) kotlin.collections.w.i(this.f4473f, bVar) : (n) this.f4473f.put(bVar, nVar);
            reentrantLock.unlock();
            return nVar2 == null && this.f4472e.p(iArr);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    private final List k() {
        ReentrantLock reentrantLock = this.f4474g;
        reentrantLock.lock();
        try {
            return kotlin.collections.k.k0(this.f4473f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(Set set) {
        ReentrantLock reentrantLock = this.f4474g;
        reentrantLock.lock();
        try {
            List listK0 = kotlin.collections.k.k0(this.f4473f.values());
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
        synchronized (this.f4481n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4480m;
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
                this.f4472e.s();
                z7.m mVar = z7.m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m s(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f4475h;
        if (autoCloser != null) {
            autoCloser.g();
        }
        return z7.m.f18844a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m t(InvalidationTracker invalidationTracker) {
        AutoCloser autoCloser = invalidationTracker.f4475h;
        if (autoCloser != null) {
            autoCloser.j();
        }
        return z7.m.f18844a;
    }

    private final boolean x(b bVar) {
        ReentrantLock reentrantLock = this.f4474g;
        reentrantLock.lock();
        try {
            n nVar = (n) this.f4473f.remove(bVar);
            reentrantLock.unlock();
            return nVar != null && this.f4472e.q(nVar.b());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final Object A(e8.c cVar) throws Throwable {
        if (this.f4468a.E() && !this.f4468a.L()) {
            return z7.m.f18844a;
        }
        Object objX = this.f4472e.x(cVar);
        return objX == kotlin.coroutines.intrinsics.a.f() ? objX : z7.m.f18844a;
    }

    public final void B() {
        RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$syncBlocking$1(this, null));
    }

    public final void i(b observer) {
        kotlin.jvm.internal.j.f(observer, "observer");
        if (!observer.b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        h(observer);
    }

    public final kotlinx.coroutines.flow.b j(String[] tables, boolean z10) {
        kotlin.jvm.internal.j.f(tables, "tables");
        Pair pairY = this.f4472e.y(tables);
        String[] strArr = (String[]) pairY.a();
        kotlinx.coroutines.flow.b bVarM = this.f4472e.m(strArr, (int[]) pairY.b(), z10);
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4480m;
        kotlinx.coroutines.flow.b bVarH = multiInstanceInvalidationClient != null ? multiInstanceInvalidationClient.h(strArr) : null;
        return bVarH != null ? kotlinx.coroutines.flow.d.s(bVarM, bVarH) : bVarM;
    }

    public final RoomDatabase l() {
        return this.f4468a;
    }

    public final String[] m() {
        return this.f4471d;
    }

    public final void n(Context context, String name, Intent serviceIntent) {
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(serviceIntent, "serviceIntent");
        this.f4479l = serviceIntent;
        this.f4480m = new MultiInstanceInvalidationClient(context, name, this);
    }

    public final void o(z1.b connection) {
        kotlin.jvm.internal.j.f(connection, "connection");
        this.f4472e.l(connection);
        synchronized (this.f4481n) {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4480m;
                if (multiInstanceInvalidationClient != null) {
                    Intent intent = this.f4479l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    multiInstanceInvalidationClient.k(intent);
                    z7.m mVar = z7.m.f18844a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Set tables) {
        kotlin.jvm.internal.j.f(tables, "tables");
        ReentrantLock reentrantLock = this.f4474g;
        reentrantLock.lock();
        try {
            List<n> listK0 = kotlin.collections.k.k0(this.f4473f.values());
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
        this.f4472e.r(this.f4476i, this.f4477j);
    }

    public void v() {
        this.f4472e.r(this.f4476i, this.f4477j);
    }

    public void w(b observer) {
        kotlin.jvm.internal.j.f(observer, "observer");
        if (x(observer)) {
            RunBlockingUninterruptible_androidKt.a(new InvalidationTracker$removeObserver$1(this, null));
        }
    }

    public final void y(AutoCloser autoCloser) {
        kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
        this.f4475h = autoCloser;
        autoCloser.m(new InvalidationTracker$setAutoCloser$1(this));
    }

    public final void z() {
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.f4480m;
        if (multiInstanceInvalidationClient != null) {
            multiInstanceInvalidationClient.l();
        }
    }
}
