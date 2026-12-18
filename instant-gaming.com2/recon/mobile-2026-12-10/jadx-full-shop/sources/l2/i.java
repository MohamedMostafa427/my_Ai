package l2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConnectivityManager f15462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f15463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f15464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f15465i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z10) {
            kotlin.jvm.internal.j.f(network, "network");
            if (kotlin.jvm.internal.j.a(network, i.this.f15462f.getActiveNetwork())) {
                t.e().a(j.f15467a, "Network blocked status changed: " + z10);
                androidx.work.impl.constraints.g gVar = (androidx.work.impl.constraints.g) i.this.e();
                Object obj = i.this.f15463g;
                i iVar = i.this;
                synchronized (obj) {
                    if (iVar.f15464h == z10) {
                        return;
                    }
                    iVar.f15464h = z10;
                    z7.m mVar = z7.m.f18844a;
                    i.this.h(androidx.work.impl.constraints.g.b(gVar, false, false, false, false, z10, 15, null));
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            kotlin.jvm.internal.j.f(network, "network");
            kotlin.jvm.internal.j.f(capabilities, "capabilities");
            t.e().a(j.f15467a, "Network capabilities changed: " + capabilities);
            i iVar = i.this;
            iVar.h(Build.VERSION.SDK_INT >= 28 ? j.d(capabilities, iVar.f15464h) : j.c(iVar.f15462f, i.this.f15464h));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            kotlin.jvm.internal.j.f(network, "network");
            t.e().a(j.f15467a, "Network connection lost");
            i.this.h(new androidx.work.impl.constraints.g(false, false, false, false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, o2.b taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(taskExecutor, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        kotlin.jvm.internal.j.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f15462f = (ConnectivityManager) systemService;
        this.f15463g = new Object();
        this.f15465i = new a();
    }

    @Override // l2.g
    public void i() {
        try {
            t.e().a(j.f15467a, "Registering network callback");
            androidx.work.impl.utils.t.a(this.f15462f, this.f15465i);
        } catch (IllegalArgumentException e10) {
            t.e().d(j.f15467a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            t.e().d(j.f15467a, "Received exception while registering network callback", e11);
        }
    }

    @Override // l2.g
    public void j() {
        try {
            t.e().a(j.f15467a, "Unregistering network callback");
            this.f15462f.unregisterNetworkCallback(this.f15465i);
        } catch (IllegalArgumentException e10) {
            t.e().d(j.f15467a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            t.e().d(j.f15467a, "Received exception while unregistering network callback", e11);
        }
    }

    @Override // l2.g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public androidx.work.impl.constraints.g f() {
        if (Build.VERSION.SDK_INT >= 28) {
            ConnectivityManager connectivityManager = this.f15462f;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return j.d(networkCapabilities, this.f15464h);
            }
        }
        return j.c(this.f15462f, this.f15464h);
    }
}
