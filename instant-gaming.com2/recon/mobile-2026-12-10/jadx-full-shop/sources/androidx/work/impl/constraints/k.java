package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f5643a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5644b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f5645c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static NetworkCapabilities f5646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5648f;

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(l lVar, ConnectivityManager connectivityManager) {
        synchronized (f5644b) {
            Map map = f5645c;
            map.remove(lVar);
            if (map.isEmpty()) {
                t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController unregister shared callback");
                connectivityManager.unregisterNetworkCallback(f5643a);
                f5648f = false;
                f5646d = null;
                f5647e = false;
            }
        }
        return m.f18844a;
    }

    private final boolean d(NetworkRequest networkRequest, NetworkCapabilities networkCapabilities) {
        return !f5648f && networkRequest.canBeSatisfiedBy(networkCapabilities);
    }

    private final void e() {
        ArrayList arrayList = new ArrayList();
        synchronized (f5644b) {
            try {
                for (Map.Entry entry : f5645c.entrySet()) {
                    arrayList.add(z7.g.a((l) entry.getKey(), f5643a.d((NetworkRequest) entry.getValue(), f5646d) ? b.a.f5610a : new b.C0078b(7)));
                }
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Pair pair = (Pair) obj;
            ((l) pair.a()).invoke((b) pair.b());
        }
    }

    public final m8.a b(final ConnectivityManager connManager, NetworkRequest networkRequest, final l onConstraintState) {
        kotlin.jvm.internal.j.f(connManager, "connManager");
        kotlin.jvm.internal.j.f(networkRequest, "networkRequest");
        kotlin.jvm.internal.j.f(onConstraintState, "onConstraintState");
        synchronized (f5644b) {
            try {
                Map map = f5645c;
                boolean zIsEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (zIsEmpty) {
                    t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController register shared callback");
                    connManager.registerDefaultNetworkCallback(f5643a);
                }
                t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController send initial capabilities");
                k kVar = f5643a;
                onConstraintState.invoke(kVar.d(networkRequest, kVar.f(connManager)) ? b.a.f5610a : new b.C0078b(7));
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new m8.a() { // from class: androidx.work.impl.constraints.j
            @Override // m8.a
            public final Object invoke() {
                return k.c(onConstraintState, connManager);
            }
        };
    }

    public final NetworkCapabilities f(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.j.f(connectivityManager, "<this>");
        if (f5647e) {
            return f5646d;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        f5646d = networkCapabilities;
        f5647e = true;
        return networkCapabilities;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z10) {
        kotlin.jvm.internal.j.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController onBlockedStatusChanged callback");
        synchronized (f5644b) {
            if (f5648f == z10) {
                return;
            }
            f5648f = z10;
            m mVar = m.f18844a;
            e();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.j.f(network, "network");
        kotlin.jvm.internal.j.f(networkCapabilities, "networkCapabilities");
        t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f5644b) {
            f5646d = networkCapabilities;
            m mVar = m.f18844a;
        }
        e();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.j.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController onLost callback");
        synchronized (f5644b) {
            try {
                f5646d = null;
                Iterator it = f5645c.keySet().iterator();
                while (it.hasNext()) {
                    ((l) it.next()).invoke(new b.C0078b(7));
                }
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
