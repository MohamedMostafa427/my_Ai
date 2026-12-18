package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.t;
import kotlin.jvm.internal.Ref$BooleanRef;
import m8.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5631b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f5632a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m c(Ref$BooleanRef ref$BooleanRef, ConnectivityManager connectivityManager, d dVar) {
            if (ref$BooleanRef.element) {
                t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController unregister callback");
                connectivityManager.unregisterNetworkCallback(dVar);
            }
            return m.f18844a;
        }

        public final m8.a b(final ConnectivityManager connManager, NetworkRequest networkRequest, l onConstraintState) {
            kotlin.jvm.internal.j.f(connManager, "connManager");
            kotlin.jvm.internal.j.f(networkRequest, "networkRequest");
            kotlin.jvm.internal.j.f(onConstraintState, "onConstraintState");
            final d dVar = new d(onConstraintState, null);
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            try {
                t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController register callback");
                connManager.registerNetworkCallback(networkRequest, dVar);
                ref$BooleanRef.element = true;
            } catch (RuntimeException e10) {
                String name = e10.getClass().getName();
                kotlin.jvm.internal.j.e(name, "getName(...)");
                if (!kotlin.text.f.z(name, "TooManyRequestsException", false, 2, null)) {
                    throw e10;
                }
                t.e().b(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController couldn't register callback", e10);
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
        kotlin.jvm.internal.j.f(network, "network");
        kotlin.jvm.internal.j.f(networkCapabilities, "networkCapabilities");
        t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.f5632a.invoke(b.a.f5610a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.j.f(network, "network");
        t.e().a(WorkConstraintsTrackerKt.f5607a, "NetworkRequestConstraintController onLost callback");
        this.f5632a.invoke(new b.C0078b(7));
    }

    private d(l lVar) {
        this.f5632a = lVar;
    }
}
