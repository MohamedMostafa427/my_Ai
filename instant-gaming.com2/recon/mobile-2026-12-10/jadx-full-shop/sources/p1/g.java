package p1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16571a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16572b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f16573c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f16574d;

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
        j.f(key, "key");
        j.f(closeable, "closeable");
        if (this.f16574d) {
            f(closeable);
            return;
        }
        synchronized (this.f16571a) {
            autoCloseable = (AutoCloseable) this.f16572b.put(key, closeable);
        }
        f(autoCloseable);
    }

    public final void e() {
        if (this.f16574d) {
            return;
        }
        this.f16574d = true;
        synchronized (this.f16571a) {
            try {
                Iterator it = this.f16572b.values().iterator();
                while (it.hasNext()) {
                    f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f16573c.iterator();
                while (it2.hasNext()) {
                    f((AutoCloseable) it2.next());
                }
                this.f16573c.clear();
                m mVar = m.f18844a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable g(String key) {
        AutoCloseable autoCloseable;
        j.f(key, "key");
        synchronized (this.f16571a) {
            autoCloseable = (AutoCloseable) this.f16572b.get(key);
        }
        return autoCloseable;
    }
}
