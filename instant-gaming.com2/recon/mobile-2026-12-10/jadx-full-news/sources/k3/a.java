package k3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f14309a = new ArrayList();

    /* JADX INFO: renamed from: k3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0190a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f14310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u2.a f14311b;

        C0190a(Class cls, u2.a aVar) {
            this.f14310a = cls;
            this.f14311b = aVar;
        }

        boolean a(Class cls) {
            return this.f14310a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, u2.a aVar) {
        this.f14309a.add(new C0190a(cls, aVar));
    }

    public synchronized u2.a b(Class cls) {
        for (C0190a c0190a : this.f14309a) {
            if (c0190a.a(cls)) {
                return c0190a.f14311b;
            }
        }
        return null;
    }
}
