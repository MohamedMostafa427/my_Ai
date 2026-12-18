package k3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14323a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f14324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u2.f f14325b;

        a(Class cls, u2.f fVar) {
            this.f14324a = cls;
            this.f14325b = fVar;
        }

        boolean a(Class cls) {
            return this.f14324a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, u2.f fVar) {
        this.f14323a.add(new a(cls, fVar));
    }

    public synchronized u2.f b(Class cls) {
        int size = this.f14323a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f14323a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f14325b;
            }
        }
        return null;
    }
}
