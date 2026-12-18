package i3;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k implements j, androidx.lifecycle.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13720a = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lifecycle f13721c;

    k(Lifecycle lifecycle) {
        this.f13721c = lifecycle;
        lifecycle.a(this);
    }

    @Override // i3.j
    public void c(l lVar) {
        this.f13720a.add(lVar);
        if (this.f13721c.b() == Lifecycle.State.DESTROYED) {
            lVar.onDestroy();
        } else if (this.f13721c.b().b(Lifecycle.State.STARTED)) {
            lVar.onStart();
        } else {
            lVar.onStop();
        }
    }

    @Override // i3.j
    public void f(l lVar) {
        this.f13720a.remove(lVar);
    }

    @x(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13720a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onDestroy();
        }
        nVar.getLifecycle().c(this);
    }

    @x(Lifecycle.Event.ON_START)
    public void onStart(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13720a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStart();
        }
    }

    @x(Lifecycle.Event.ON_STOP)
    public void onStop(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13720a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStop();
        }
    }
}
