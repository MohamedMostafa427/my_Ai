package e5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y4.d f13161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f5.d f13162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f13163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f13164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g5.a f13165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h5.a f13166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h5.a f13167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f5.c f13168i;

    public o(Context context, y4.d dVar, f5.d dVar2, u uVar, Executor executor, g5.a aVar, h5.a aVar2, h5.a aVar3, f5.c cVar) {
        this.f13160a = context;
        this.f13161b = dVar;
        this.f13162c = dVar2;
        this.f13163d = uVar;
        this.f13164e = executor;
        this.f13165f = aVar;
        this.f13166g = aVar2;
        this.f13167h = aVar3;
        this.f13168i = cVar;
    }

    public static /* synthetic */ Object b(o oVar, Iterable iterable, x4.p pVar, long j10) {
        oVar.f13162c.x0(iterable);
        oVar.f13162c.D(pVar, oVar.f13166g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(o oVar) {
        oVar.f13168i.a();
        return null;
    }

    public static /* synthetic */ Object e(o oVar, Iterable iterable) {
        oVar.f13162c.s(iterable);
        return null;
    }

    public static /* synthetic */ Object f(o oVar, x4.p pVar, int i10) {
        oVar.f13163d.a(pVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(o oVar, x4.p pVar, long j10) {
        oVar.f13162c.D(pVar, oVar.f13166g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(o oVar, Map map) {
        oVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            oVar.f13168i.d(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final o oVar, final x4.p pVar, final int i10, Runnable runnable) {
        oVar.getClass();
        try {
            g5.a aVar = oVar.f13165f;
            final f5.d dVar = oVar.f13162c;
            Objects.requireNonNull(dVar);
            aVar.e(new g5.a.InterfaceC0172a() { // from class: e5.n
                @Override // g5.a.InterfaceC0172a
                public final Object c() {
                    return Integer.valueOf(dVar.r());
                }
            });
            if (oVar.k()) {
                oVar.l(pVar, i10);
            } else {
                oVar.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.e
                    @Override // g5.a.InterfaceC0172a
                    public final Object c() {
                        return o.f(this.f13137a, pVar, i10);
                    }
                });
            }
        } catch (SynchronizationException unused) {
            oVar.f13163d.a(pVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public x4.i j(y4.k kVar) {
        g5.a aVar = this.f13165f;
        final f5.c cVar = this.f13168i;
        Objects.requireNonNull(cVar);
        return kVar.b(x4.i.a().i(this.f13166g.a()).o(this.f13167h.a()).n("GDT_CLIENT_METRICS").h(new x4.h(v4.c.b("proto"), ((a5.a) aVar.e(new g5.a.InterfaceC0172a() { // from class: e5.m
            @Override // g5.a.InterfaceC0172a
            public final Object c() {
                return cVar.b();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f13160a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public BackendResponse l(final x4.p pVar, int i10) {
        BackendResponse backendResponseA;
        y4.k kVarA = this.f13161b.a(pVar.b());
        BackendResponse backendResponseE = BackendResponse.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.d
            @Override // g5.a.InterfaceC0172a
            public final Object c() {
                return Boolean.valueOf(this.f13135a.f13162c.l0(pVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.f
                @Override // g5.a.InterfaceC0172a
                public final Object c() {
                    return this.f13140a.f13162c.W(pVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseE;
            }
            if (kVarA == null) {
                b5.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                backendResponseA = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((f5.k) it.next()).b());
                }
                if (pVar.e()) {
                    arrayList.add(j(kVarA));
                }
                backendResponseA = kVarA.a(y4.e.a().b(arrayList).c(pVar.c()).a());
            }
            backendResponseE = backendResponseA;
            if (backendResponseE.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                final x4.p pVar2 = pVar;
                this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.g
                    @Override // g5.a.InterfaceC0172a
                    public final Object c() {
                        return o.b(this.f13142a, iterable, pVar2, j10);
                    }
                });
                this.f13163d.b(pVar2, i10 + 1, true);
                return backendResponseE;
            }
            x4.p pVar3 = pVar;
            this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.h
                @Override // g5.a.InterfaceC0172a
                public final Object c() {
                    return o.e(this.f13146a, iterable);
                }
            });
            if (backendResponseE.c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j10, backendResponseE.b());
                if (pVar3.e()) {
                    this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.i
                        @Override // g5.a.InterfaceC0172a
                        public final Object c() {
                            return o.c(this.f13148a);
                        }
                    });
                }
                j10 = jMax;
            } else if (backendResponseE.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strN = ((f5.k) it2.next()).b().n();
                    if (map.containsKey(strN)) {
                        map.put(strN, Integer.valueOf(((Integer) map.get(strN)).intValue() + 1));
                    } else {
                        map.put(strN, 1);
                    }
                }
                this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.j
                    @Override // g5.a.InterfaceC0172a
                    public final Object c() {
                        return o.h(this.f13149a, map);
                    }
                });
            }
            pVar = pVar3;
        }
        final x4.p pVar4 = pVar;
        this.f13165f.e(new g5.a.InterfaceC0172a() { // from class: e5.k
            @Override // g5.a.InterfaceC0172a
            public final Object c() {
                return o.g(this.f13151a, pVar4, j10);
            }
        });
        return backendResponseE;
    }

    public void m(final x4.p pVar, final int i10, final Runnable runnable) {
        this.f13164e.execute(new Runnable() { // from class: e5.l
            @Override // java.lang.Runnable
            public final void run() {
                o.i(this.f13154a, pVar, i10, runnable);
            }
        });
    }
}
