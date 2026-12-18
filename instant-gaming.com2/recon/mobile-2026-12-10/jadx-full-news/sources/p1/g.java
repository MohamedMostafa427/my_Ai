package p1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16555a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16556b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f16557c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f16558d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                d.a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void d(String key, AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        k.f(key, "key");
        k.f(closeable, "closeable");
        if (this.f16558d) {
            f(closeable);
            return;
        }
        synchronized (this.f16555a) {
            autoCloseable = (AutoCloseable) this.f16556b.put(key, closeable);
        }
        f(autoCloseable);
    }

    public final void e() {
        if (this.f16558d) {
            return;
        }
        this.f16558d = true;
        synchronized (this.f16555a) {
            try {
                Iterator it = this.f16556b.values().iterator();
                while (it.hasNext()) {
                    f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f16557c.iterator();
                while (it2.hasNext()) {
                    f((AutoCloseable) it2.next());
                }
                this.f16557c.clear();
                m mVar = m.f18828a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable g(String key) {
        AutoCloseable autoCloseable;
        k.f(key, "key");
        synchronized (this.f16555a) {
            autoCloseable = (AutoCloseable) this.f16556b.get(key);
        }
        return autoCloseable;
    }
}
