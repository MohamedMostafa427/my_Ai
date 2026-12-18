package w6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f17950b = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17951a = new AtomicReference(new n.b().c());

    h() {
    }

    public static h c() {
        return f17950b;
    }

    public Class a(Class cls) {
        return ((n) this.f17951a.get()).c(cls);
    }

    public Object b(p6.f fVar, Class cls) {
        return ((n) this.f17951a.get()).d(fVar, cls);
    }

    public synchronized void d(l lVar) {
        this.f17951a.set(new n.b((n) this.f17951a.get()).d(lVar).c());
    }

    public synchronized void e(p6.o oVar) {
        this.f17951a.set(new n.b((n) this.f17951a.get()).e(oVar).c());
    }

    public Object f(com.google.crypto.tink.g gVar, Class cls) {
        return ((n) this.f17951a.get()).e(gVar, cls);
    }
}
