package k3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14340a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f14341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u2.f f14342b;

        a(Class cls, u2.f fVar) {
            this.f14341a = cls;
            this.f14342b = fVar;
        }

        boolean a(Class cls) {
            return this.f14341a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, u2.f fVar) {
        this.f14340a.add(new a(cls, fVar));
    }

    public synchronized u2.f b(Class cls) {
        int size = this.f14340a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f14340a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f14342b;
            }
        }
        return null;
    }
}
