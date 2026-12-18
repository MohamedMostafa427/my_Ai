package i3;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k implements j, androidx.lifecycle.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13737a = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lifecycle f13738c;

    k(Lifecycle lifecycle) {
        this.f13738c = lifecycle;
        lifecycle.a(this);
    }

    @Override // i3.j
    public void c(l lVar) {
        this.f13737a.add(lVar);
        if (this.f13738c.b() == Lifecycle.State.DESTROYED) {
            lVar.onDestroy();
        } else if (this.f13738c.b().b(Lifecycle.State.STARTED)) {
            lVar.onStart();
        } else {
            lVar.onStop();
        }
    }

    @Override // i3.j
    public void f(l lVar) {
        this.f13737a.remove(lVar);
    }

    @x(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13737a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onDestroy();
        }
        nVar.getLifecycle().c(this);
    }

    @x(Lifecycle.Event.ON_START)
    public void onStart(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13737a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStart();
        }
    }

    @x(Lifecycle.Event.ON_STOP)
    public void onStop(androidx.lifecycle.n nVar) {
        Iterator it = p3.l.k(this.f13737a).iterator();
        while (it.hasNext()) {
            ((l) it.next()).onStop();
        }
    }
}
