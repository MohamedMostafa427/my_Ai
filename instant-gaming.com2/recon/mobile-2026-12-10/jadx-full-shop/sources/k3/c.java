package k3;

import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.o;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p3.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f14330c = new o(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new h3.g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.a f14331a = new androidx.collection.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f14332b = new AtomicReference();

    private j b(Class cls, Class cls2, Class cls3) {
        j jVar = (j) this.f14332b.getAndSet(null);
        if (jVar == null) {
            jVar = new j();
        }
        jVar.a(cls, cls2, cls3);
        return jVar;
    }

    public o a(Class cls, Class cls2, Class cls3) {
        o oVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f14331a) {
            oVar = (o) this.f14331a.get(jVarB);
        }
        this.f14332b.set(jVarB);
        return oVar;
    }

    public boolean c(o oVar) {
        return f14330c.equals(oVar);
    }

    public void d(Class cls, Class cls2, Class cls3, o oVar) {
        synchronized (this.f14331a) {
            androidx.collection.a aVar = this.f14331a;
            j jVar = new j(cls, cls2, cls3);
            if (oVar == null) {
                oVar = f14330c;
            }
            aVar.put(jVar, oVar);
        }
    }
}
