package w6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static h f17965b = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17966a = new AtomicReference(new n.b().c());

    h() {
    }

    public static h c() {
        return f17965b;
    }

    public Class a(Class cls) {
        return ((n) this.f17966a.get()).c(cls);
    }

    public Object b(p6.f fVar, Class cls) {
        return ((n) this.f17966a.get()).d(fVar, cls);
    }

    public synchronized void d(l lVar) {
        this.f17966a.set(new n.b((n) this.f17966a.get()).d(lVar).c());
    }

    public synchronized void e(p6.o oVar) {
        this.f17966a.set(new n.b((n) this.f17966a.get()).e(oVar).c());
    }

    public Object f(com.google.crypto.tink.g gVar, Class cls) {
        return ((n) this.f17966a.get()).e(gVar, cls);
    }
}
