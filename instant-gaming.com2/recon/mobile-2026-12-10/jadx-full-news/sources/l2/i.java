package l2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.work.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConnectivityManager f15446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f15447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f15448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f15449i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z10) {
            kotlin.jvm.internal.k.f(network, "network");
            if (kotlin.jvm.internal.k.a(network, i.this.f15446f.getActiveNetwork())) {
                t.e().a(j.f15451a, "Network blocked status changed: " + z10);
                androidx.work.impl.constraints.g gVar = (androidx.work.impl.constraints.g) i.this.e();
                Object obj = i.this.f15447g;
                i iVar = i.this;
                synchronized (obj) {
                    if (iVar.f15448h == z10) {
                        return;
                    }
                    iVar.f15448h = z10;
                    z7.m mVar = z7.m.f18828a;
                    i.this.h(androidx.work.impl.constraints.g.b(gVar, false, false, false, false, z10, 15, null));
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            kotlin.jvm.internal.k.f(network, "network");
            kotlin.jvm.internal.k.f(capabilities, "capabilities");
            t.e().a(j.f15451a, "Network capabilities changed: " + capabilities);
            i iVar = i.this;
            iVar.h(Build.VERSION.SDK_INT >= 28 ? j.d(capabilities, iVar.f15448h) : j.c(iVar.f15446f, i.this.f15448h));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            kotlin.jvm.internal.k.f(network, "network");
            t.e().a(j.f15451a, "Network connection lost");
            i.this.h(new androidx.work.impl.constraints.g(false, false, false, false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, o2.b taskExecutor) {
        super(context, taskExecutor);
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(taskExecutor, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f15446f = (ConnectivityManager) systemService;
        this.f15447g = new Object();
        this.f15449i = new a();
    }

    @Override // l2.g
    public void i() {
        try {
            t.e().a(j.f15451a, "Registering network callback");
            androidx.work.impl.utils.t.a(this.f15446f, this.f15449i);
        } catch (IllegalArgumentException e10) {
            t.e().d(j.f15451a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            t.e().d(j.f15451a, "Received exception while registering network callback", e11);
        }
    }

    @Override // l2.g
    public void j() {
        try {
            t.e().a(j.f15451a, "Unregistering network callback");
            this.f15446f.unregisterNetworkCallback(this.f15449i);
        } catch (IllegalArgumentException e10) {
            t.e().d(j.f15451a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            t.e().d(j.f15451a, "Received exception while unregistering network callback", e11);
        }
    }

    @Override // l2.g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public androidx.work.impl.constraints.g f() {
        if (Build.VERSION.SDK_INT >= 28) {
            ConnectivityManager connectivityManager = this.f15446f;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return j.d(networkCapabilities, this.f15448h);
            }
        }
        return j.c(this.f15446f, this.f15448h);
    }
}
