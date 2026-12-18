package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.k;
import okhttp3.b0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f16185a = new LinkedHashSet();

    public final synchronized void a(b0 route) {
        k.f(route, "route");
        this.f16185a.remove(route);
    }

    public final synchronized void b(b0 failedRoute) {
        k.f(failedRoute, "failedRoute");
        this.f16185a.add(failedRoute);
    }

    public final synchronized boolean c(b0 route) {
        k.f(route, "route");
        return this.f16185a.contains(route);
    }
}
