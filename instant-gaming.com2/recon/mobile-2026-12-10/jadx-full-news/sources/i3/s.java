package i3;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13751a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f13751a.clear();
    }

    public List f() {
        return p3.l.k(this.f13751a);
    }

    public void k(m3.d dVar) {
        this.f13751a.add(dVar);
    }

    public void l(m3.d dVar) {
        this.f13751a.remove(dVar);
    }

    @Override // i3.l
    public void onDestroy() {
        Iterator it = p3.l.k(this.f13751a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onDestroy();
        }
    }

    @Override // i3.l
    public void onStart() {
        Iterator it = p3.l.k(this.f13751a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onStart();
        }
    }

    @Override // i3.l
    public void onStop() {
        Iterator it = p3.l.k(this.f13751a).iterator();
        while (it.hasNext()) {
            ((m3.d) it.next()).onStop();
        }
    }
}
