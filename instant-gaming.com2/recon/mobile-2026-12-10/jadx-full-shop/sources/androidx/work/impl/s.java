package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s implements m2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f5749l = androidx.work.t.i("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f5751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.b f5752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o2.b f5753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f5754e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f5756g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f5755f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set f5758i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f5759j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f5750a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f5760k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f5757h = new HashMap();

    public s(Context context, androidx.work.b bVar, o2.b bVar2, WorkDatabase workDatabase) {
        this.f5751b = context;
        this.f5752c = bVar;
        this.f5753d = bVar2;
        this.f5754e = workDatabase;
    }

    public static /* synthetic */ n2.m0 b(s sVar, ArrayList arrayList, String str) {
        arrayList.addAll(sVar.f5754e.Y().b(str));
        return sVar.f5754e.X().t(str);
    }

    public static /* synthetic */ void c(s sVar, n2.z zVar, boolean z10) {
        synchronized (sVar.f5760k) {
            try {
                Iterator it = sVar.f5759j.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).c(zVar, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void d(s sVar, ListenableFuture listenableFuture, WorkerWrapper workerWrapper) {
        boolean zBooleanValue;
        sVar.getClass();
        try {
            zBooleanValue = ((Boolean) listenableFuture.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        sVar.l(workerWrapper, zBooleanValue);
    }

    private WorkerWrapper f(String str) {
        WorkerWrapper workerWrapper = (WorkerWrapper) this.f5755f.remove(str);
        boolean z10 = workerWrapper != null;
        if (!z10) {
            workerWrapper = (WorkerWrapper) this.f5756g.remove(str);
        }
        this.f5757h.remove(str);
        if (z10) {
            q();
        }
        return workerWrapper;
    }

    private WorkerWrapper h(String str) {
        WorkerWrapper workerWrapper = (WorkerWrapper) this.f5755f.get(str);
        return workerWrapper == null ? (WorkerWrapper) this.f5756g.get(str) : workerWrapper;
    }

    private static boolean i(String str, WorkerWrapper workerWrapper, int i10) {
        if (workerWrapper == null) {
            androidx.work.t.e().a(f5749l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        workerWrapper.o(i10);
        androidx.work.t.e().a(f5749l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    private void l(WorkerWrapper workerWrapper, boolean z10) {
        synchronized (this.f5760k) {
            try {
                n2.z zVarL = workerWrapper.l();
                String strB = zVarL.b();
                if (h(strB) == workerWrapper) {
                    f(strB);
                }
                androidx.work.t.e().a(f5749l, getClass().getSimpleName() + " " + strB + " executed; reschedule = " + z10);
                Iterator it = this.f5759j.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).c(zVarL, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n(final n2.z zVar, final boolean z10) {
        this.f5753d.b().execute(new Runnable() { // from class: androidx.work.impl.r
            @Override // java.lang.Runnable
            public final void run() {
                s.c(this.f5746a, zVar, z10);
            }
        });
    }

    private void q() {
        synchronized (this.f5760k) {
            try {
                if (this.f5755f.isEmpty()) {
                    try {
                        this.f5751b.startService(androidx.work.impl.foreground.a.g(this.f5751b));
                    } catch (Throwable th) {
                        androidx.work.t.e().d(f5749l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f5750a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f5750a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m2.a
    public void a(String str, androidx.work.i iVar) {
        synchronized (this.f5760k) {
            try {
                androidx.work.t.e().f(f5749l, "Moving WorkSpec (" + str + ") to the foreground");
                WorkerWrapper workerWrapper = (WorkerWrapper) this.f5756g.remove(str);
                if (workerWrapper != null) {
                    if (this.f5750a == null) {
                        PowerManager.WakeLock wakeLockA = androidx.work.impl.utils.n0.a(this.f5751b, "ProcessorForegroundLck");
                        this.f5750a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f5755f.put(str, workerWrapper);
                    d0.a.q(this.f5751b, androidx.work.impl.foreground.a.f(this.f5751b, workerWrapper.l(), iVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(e eVar) {
        synchronized (this.f5760k) {
            this.f5759j.add(eVar);
        }
    }

    public n2.m0 g(String str) {
        synchronized (this.f5760k) {
            try {
                WorkerWrapper workerWrapperH = h(str);
                if (workerWrapperH == null) {
                    return null;
                }
                return workerWrapperH.m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j(String str) {
        boolean zContains;
        synchronized (this.f5760k) {
            zContains = this.f5758i.contains(str);
        }
        return zContains;
    }

    public boolean k(String str) {
        boolean z10;
        synchronized (this.f5760k) {
            z10 = h(str) != null;
        }
        return z10;
    }

    public void m(e eVar) {
        synchronized (this.f5760k) {
            this.f5759j.remove(eVar);
        }
    }

    public boolean o(y yVar, WorkerParameters.a aVar) throws Throwable {
        Throwable th;
        n2.z zVarA = yVar.a();
        final String strB = zVarA.b();
        final ArrayList arrayList = new ArrayList();
        n2.m0 m0Var = (n2.m0) this.f5754e.N(new Callable() { // from class: androidx.work.impl.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return s.b(this.f5735a, arrayList, strB);
            }
        });
        if (m0Var == null) {
            androidx.work.t.e().k(f5749l, "Didn't find WorkSpec for id " + zVarA);
            n(zVarA, false);
            return false;
        }
        synchronized (this.f5760k) {
            try {
                try {
                    try {
                        if (k(strB)) {
                            Set set = (Set) this.f5757h.get(strB);
                            if (((y) set.iterator().next()).a().a() == zVarA.a()) {
                                set.add(yVar);
                                androidx.work.t.e().a(f5749l, "Work " + zVarA + " is already enqueued for processing");
                            } else {
                                n(zVarA, false);
                            }
                            return false;
                        }
                        if (m0Var.g() != zVarA.a()) {
                            n(zVarA, false);
                            return false;
                        }
                        final WorkerWrapper workerWrapperA = new WorkerWrapper.a(this.f5751b, this.f5752c, this.f5753d, this, this.f5754e, m0Var, arrayList).k(aVar).a();
                        final ListenableFuture listenableFutureQ = workerWrapperA.q();
                        listenableFutureQ.addListener(new Runnable() { // from class: androidx.work.impl.q
                            @Override // java.lang.Runnable
                            public final void run() {
                                s.d(this.f5740a, listenableFutureQ, workerWrapperA);
                            }
                        }, this.f5753d.b());
                        this.f5756g.put(strB, workerWrapperA);
                        HashSet hashSet = new HashSet();
                        hashSet.add(yVar);
                        this.f5757h.put(strB, hashSet);
                        androidx.work.t.e().a(f5749l, getClass().getSimpleName() + ": processing " + zVarA);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
            throw th;
        }
    }

    public boolean p(String str, int i10) {
        WorkerWrapper workerWrapperF;
        synchronized (this.f5760k) {
            androidx.work.t.e().a(f5749l, "Processor cancelling " + str);
            this.f5758i.add(str);
            workerWrapperF = f(str);
        }
        return i(str, workerWrapperF, i10);
    }

    public boolean r(y yVar, int i10) {
        WorkerWrapper workerWrapperF;
        String strB = yVar.a().b();
        synchronized (this.f5760k) {
            workerWrapperF = f(strB);
        }
        return i(strB, workerWrapperF, i10);
    }

    public boolean s(y yVar, int i10) {
        String strB = yVar.a().b();
        synchronized (this.f5760k) {
            try {
                if (this.f5755f.get(strB) == null) {
                    Set set = (Set) this.f5757h.get(strB);
                    if (set != null && set.contains(yVar)) {
                        return i(strB, f(strB), i10);
                    }
                    return false;
                }
                androidx.work.t.e().a(f5749l, "Ignored stopWork. WorkerWrapper " + strB + " is in foreground");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
