package k3;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p3.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f14333a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.a f14334b = new androidx.collection.a();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        j jVar = (j) this.f14333a.getAndSet(null);
        if (jVar == null) {
            jVar = new j(cls, cls2, cls3);
        } else {
            jVar.a(cls, cls2, cls3);
        }
        synchronized (this.f14334b) {
            list = (List) this.f14334b.get(jVar);
        }
        this.f14333a.set(jVar);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f14334b) {
            this.f14334b.put(new j(cls, cls2, cls3), list);
        }
    }
}
