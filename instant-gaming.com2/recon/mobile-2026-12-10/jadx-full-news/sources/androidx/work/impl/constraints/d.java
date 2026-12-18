package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.t;
import kotlin.jvm.internal.Ref$BooleanRef;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5636b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f5637a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m c(Ref$BooleanRef ref$BooleanRef, ConnectivityManager connectivityManager, d dVar) {
            if (ref$BooleanRef.element) {
                t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController unregister callback");
                connectivityManager.unregisterNetworkCallback(dVar);
            }
            return m.f18828a;
        }

        public final m8.a b(final ConnectivityManager connManager, NetworkRequest networkRequest, l onConstraintState) {
            kotlin.jvm.internal.k.f(connManager, "connManager");
            kotlin.jvm.internal.k.f(networkRequest, "networkRequest");
            kotlin.jvm.internal.k.f(onConstraintState, "onConstraintState");
            final d dVar = new d(onConstraintState, null);
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            try {
                t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController register callback");
                connManager.registerNetworkCallback(networkRequest, dVar);
                ref$BooleanRef.element = true;
            } catch (RuntimeException e10) {
                String name = e10.getClass().getName();
                kotlin.jvm.internal.k.e(name, "getName(...)");
                if (!kotlin.text.f.z(name, "TooManyRequestsException", false, 2, null)) {
                    throw e10;
                }
                t.e().b(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController couldn't register callback", e10);
                onConstraintState.invoke(new b.C0078b(7));
            }
            return new m8.a() { // from class: androidx.work.impl.constraints.c
                @Override // m8.a
                public final Object invoke() {
                    return d.a.c(ref$BooleanRef, connManager, dVar);
                }
            };
        }

        private a() {
        }
    }

    public /* synthetic */ d(l lVar, kotlin.jvm.internal.f fVar) {
        this(lVar);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.k.f(network, "network");
        kotlin.jvm.internal.k.f(networkCapabilities, "networkCapabilities");
        t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.f5637a.invoke(b.a.f5615a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.k.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5612a, "NetworkRequestConstraintController onLost callback");
        this.f5637a.invoke(new b.C0078b(7));
    }

    private d(l lVar) {
        this.f5637a = lVar;
    }
}
