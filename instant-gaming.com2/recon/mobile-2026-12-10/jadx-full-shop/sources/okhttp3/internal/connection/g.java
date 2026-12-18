package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.j;
import okhttp3.b0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f16201a = new LinkedHashSet();

    public final synchronized void a(b0 route) {
        j.f(route, "route");
        this.f16201a.remove(route);
    }

    public final synchronized void b(b0 failedRoute) {
        j.f(failedRoute, "failedRoute");
        this.f16201a.add(failedRoute);
    }

    public final synchronized boolean c(b0 route) {
        j.f(route, "route");
        return this.f16201a.contains(route);
    }
}
