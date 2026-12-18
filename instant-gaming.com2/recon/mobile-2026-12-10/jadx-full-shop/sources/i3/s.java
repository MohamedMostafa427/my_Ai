package i3;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13768a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f13768a.clear();
    }

    public List f() {
        return p3.l.k(this.f13768a);
    }

    public void k(m3.d dVar) {
        this.f13768a.add(dVar);
    }

    public void l(m3.d dVar) {
        this.f13768a.remove(dVar);
    }

    @Override // i3.l
    public void onDestroy() {
        Iterator it = p3.l.k(this.f13768a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onDestroy();
        }
    }

    @Override // i3.l
    public void onStart() {
        Iterator it = p3.l.k(this.f13768a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onStart();
        }
    }

    @Override // i3.l
    public void onStop() {
        Iterator it = p3.l.k(this.f13768a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onStop();
        }
    }
}
