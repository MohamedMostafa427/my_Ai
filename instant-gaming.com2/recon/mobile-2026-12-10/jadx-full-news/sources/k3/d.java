package k3;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p3.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f14316a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.a f14317b = new androidx.collection.a();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        j jVar = (j) this.f14316a.getAndSet(null);
        if (jVar == null) {
            jVar = new j(cls, cls2, cls3);
        } else {
            jVar.a(cls, cls2, cls3);
        }
        synchronized (this.f14317b) {
            list = (List) this.f14317b.get(jVar);
        }
        this.f14316a.set(jVar);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f14317b) {
            this.f14317b.put(new j(cls, cls2, cls3), list);
        }
    }
}
