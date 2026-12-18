package x2;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f18125a = p3.l.g(20);

    c() {
    }

    abstract l a();

    l b() {
        l lVar = (l) this.f18125a.poll();
        return lVar == null ? a() : lVar;
    }

    public void c(l lVar) {
        if (this.f18125a.size() < 20) {
            this.f18125a.offer(lVar);
        }
    }
}
