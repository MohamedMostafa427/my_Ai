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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y4.d f13144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f5.d f13145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f13146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f13147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g5.a f13148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h5.a f13149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h5.a f13150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f5.c f13151i;

    public o(Context context, y4.d dVar, f5.d dVar2, u uVar, Executor executor, g5.a aVar, h5.a aVar2, h5.a aVar3, f5.c cVar) {
        this.f13143a = context;
        this.f13144b = dVar;
        this.f13145c = dVar2;
        this.f13146d = uVar;
        this.f13147e = executor;
        this.f13148f = aVar;
        this.f13149g = aVar2;
        this.f13150h = aVar3;
        this.f13151i = cVar;
    }

    public static /* synthetic */ Object b(o oVar, Iterable iterable, x4.p pVar, long j10) {
        oVar.f13145c.x0(iterable);
        oVar.f13145c.D(pVar, oVar.f13149g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object c(o oVar) {
        oVar.f13151i.a();
        return null;
    }

    public static /* synthetic */ Object e(o oVar, Iterable iterable) {
        oVar.f13145c.s(iterable);
        return null;
    }

    public static /* synthetic */ Object f(o oVar, x4.p pVar, int i10) {
        oVar.f13146d.a(pVar, i10 + 1);
        return null;
    }

    public static /* synthetic */ Object g(o oVar, x4.p pVar, long j10) {
        oVar.f13145c.D(pVar, oVar.f13149g.a() + j10);
        return null;
    }

    public static /* synthetic */ Object h(o oVar, Map map) {
        oVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            oVar.f13151i.d(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final o oVar, final x4.p pVar, final int i10, Runnable runnable) {
        oVar.getClass();
        try {
            g5.a aVar = oVar.f13148f;
            final f5.d dVar = oVar.f13145c;
            Objects.requireNonNull(dVar);
            aVar.e(new g5.a.InterfaceC0171a() { // from class: e5.n
                @Override // g5.a.InterfaceC0171a
                public final Object c() {
                    return Integer.valueOf(dVar.r());
                }
            });
            if (oVar.k()) {
                oVar.l(pVar, i10);
            } else {
                oVar.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.e
                    @Override // g5.a.InterfaceC0171a
                    public final Object c() {
                        return o.f(this.f13120a, pVar, i10);
                    }
                });
            }
        } catch (SynchronizationException unused) {
            oVar.f13146d.a(pVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }

    public x4.i j(y4.k kVar) {
        g5.a aVar = this.f13148f;
        final f5.c cVar = this.f13151i;
        Objects.requireNonNull(cVar);
        return kVar.b(x4.i.a().i(this.f13149g.a()).o(this.f13150h.a()).n("GDT_CLIENT_METRICS").h(new x4.h(v4.c.b("proto"), ((a5.a) aVar.e(new g5.a.InterfaceC0171a() { // from class: e5.m
            @Override // g5.a.InterfaceC0171a
            public final Object c() {
                return cVar.b();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f13143a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public BackendResponse l(final x4.p pVar, int i10) {
        BackendResponse backendResponseA;
        y4.k kVarA = this.f13144b.a(pVar.b());
        BackendResponse backendResponseE = BackendResponse.e(0L);
        final long j10 = 0;
        while (((Boolean) this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.d
            @Override // g5.a.InterfaceC0171a
            public final Object c() {
                return Boolean.valueOf(this.f13118a.f13145c.l0(pVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.f
                @Override // g5.a.InterfaceC0171a
                public final Object c() {
                    return this.f13123a.f13145c.W(pVar);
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
                this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.g
                    @Override // g5.a.InterfaceC0171a
                    public final Object c() {
                        return o.b(this.f13125a, iterable, pVar2, j10);
                    }
                });
                this.f13146d.b(pVar2, i10 + 1, true);
                return backendResponseE;
            }
            x4.p pVar3 = pVar;
            this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.h
                @Override // g5.a.InterfaceC0171a
                public final Object c() {
                    return o.e(this.f13129a, iterable);
                }
            });
            if (backendResponseE.c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j10, backendResponseE.b());
                if (pVar3.e()) {
                    this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.i
                        @Override // g5.a.InterfaceC0171a
                        public final Object c() {
                            return o.c(this.f13131a);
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
                this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.j
                    @Override // g5.a.InterfaceC0171a
                    public final Object c() {
                        return o.h(this.f13132a, map);
                    }
                });
            }
            pVar = pVar3;
        }
        final x4.p pVar4 = pVar;
        this.f13148f.e(new g5.a.InterfaceC0171a() { // from class: e5.k
            @Override // g5.a.InterfaceC0171a
            public final Object c() {
                return o.g(this.f13134a, pVar4, j10);
            }
        });
        return backendResponseE;
    }

    public void m(final x4.p pVar, final int i10, final Runnable runnable) {
        this.f13147e.execute(new Runnable() { // from class: e5.l
            @Override // java.lang.Runnable
            public final void run() {
                o.i(this.f13137a, pVar, i10, runnable);
            }
        });
    }
}
