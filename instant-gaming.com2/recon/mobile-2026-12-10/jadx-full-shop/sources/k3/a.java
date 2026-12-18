package k3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14326a = new ArrayList();

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0191a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f14327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u2.a f14328b;

        C0191a(Class cls, u2.a aVar) {
            this.f14327a = cls;
            this.f14328b = aVar;
        }

        boolean a(Class cls) {
            return this.f14327a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, u2.a aVar) {
        this.f14326a.add(new C0191a(cls, aVar));
    }

    public synchronized u2.a b(Class cls) {
        for (C0191a c0191a : this.f14326a) {
            if (c0191a.a(cls)) {
                return c0191a.f14328b;
            }
        }
        return null;
    }
}
