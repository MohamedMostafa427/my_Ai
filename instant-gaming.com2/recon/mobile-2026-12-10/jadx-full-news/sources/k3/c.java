package k3;

import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.o;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p3.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f14313c = new o(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new h3.g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.collection.a f14314a = new androidx.collection.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f14315b = new AtomicReference();

    private j b(Class cls, Class cls2, Class cls3) {
        j jVar = (j) this.f14315b.getAndSet(null);
        if (jVar == null) {
            jVar = new j();
        }
        jVar.a(cls, cls2, cls3);
        return jVar;
    }

    public o a(Class cls, Class cls2, Class cls3) {
        o oVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f14314a) {
            oVar = (o) this.f14314a.get(jVarB);
        }
        this.f14315b.set(jVarB);
        return oVar;
    }

    public boolean c(o oVar) {
        return f14313c.equals(oVar);
    }

    public void d(Class cls, Class cls2, Class cls3, o oVar) {
        synchronized (this.f14314a) {
            androidx.collection.a aVar = this.f14314a;
            j jVar = new j(cls, cls2, cls3);
            if (oVar == null) {
                oVar = f14313c;
            }
            aVar.put(jVar, oVar);
        }
    }
}
