package x2;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f18141a = p3.l.g(20);

    c() {
    }

    abstract l a();

    l b() {
        l lVar = (l) this.f18141a.poll();
        return lVar == null ? a() : lVar;
    }

    public void c(l lVar) {
        if (this.f18141a.size() < 20) {
            this.f18141a.offer(lVar);
        }
    }
}
