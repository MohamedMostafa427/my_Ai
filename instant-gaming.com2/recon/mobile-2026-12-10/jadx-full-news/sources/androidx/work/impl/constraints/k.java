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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f5648a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5649b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f5650c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static NetworkCapabilities f5651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5653f;

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(l lVar, ConnectivityManager connectivityManager) {
        synchronized (f5649b) {
            Map map = f5650c;
            map.remove(lVar);
            if (map.isEmpty()) {
                t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController unregister shared callback");
                connectivityManager.unregisterNetworkCallback(f5648a);
                f5653f = false;
                f5651d = null;
                f5652e = false;
            }
        }
        return m.f18828a;
    }

    private final boolean d(NetworkRequest networkRequest, NetworkCapabilities networkCapabilities) {
        return !f5653f && networkRequest.canBeSatisfiedBy(networkCapabilities);
    }

    private final void e() {
        ArrayList arrayList = new ArrayList();
        synchronized (f5649b) {
            try {
                for (Map.Entry entry : f5650c.entrySet()) {
                    arrayList.add(z7.g.a((l) entry.getKey(), f5648a.d((NetworkRequest) entry.getValue(), f5651d) ? b.a.f5615a : new b.C0078b(7)));
                }
                m mVar = m.f18828a;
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
        kotlin.jvm.internal.k.f(connManager, "connManager");
        kotlin.jvm.internal.k.f(networkRequest, "networkRequest");
        kotlin.jvm.internal.k.f(onConstraintState, "onConstraintState");
        synchronized (f5649b) {
            try {
                Map map = f5650c;
                boolean zIsEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (zIsEmpty) {
                    t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController register shared callback");
                    connManager.registerDefaultNetworkCallback(f5648a);
                }
                t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController send initial capabilities");
                k kVar = f5648a;
                onConstraintState.invoke(kVar.d(networkRequest, kVar.f(connManager)) ? b.a.f5615a : new b.C0078b(7));
                m mVar = m.f18828a;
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
        kotlin.jvm.internal.k.f(connectivityManager, "<this>");
        if (f5652e) {
            return f5651d;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        f5651d = networkCapabilities;
        f5652e = true;
        return networkCapabilities;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z10) {
        kotlin.jvm.internal.k.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController onBlockedStatusChanged callback");
        synchronized (f5649b) {
            if (f5653f == z10) {
                return;
            }
            f5653f = z10;
            m mVar = m.f18828a;
            e();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.k.f(network, "network");
        kotlin.jvm.internal.k.f(networkCapabilities, "networkCapabilities");
        t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f5649b) {
            f5651d = networkCapabilities;
            m mVar = m.f18828a;
        }
        e();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.k.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController onLost callback");
        synchronized (f5649b) {
            try {
                f5651d = null;
                Iterator it = f5650c.keySet().iterator();
                while (it.hasNext()) {
                    ((l) it.next()).invoke(new b.C0078b(7));
                }
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
