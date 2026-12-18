package i3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13751a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f13752b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13753c;

    public boolean a(l3.b bVar) {
        boolean z10 = true;
        if (bVar == null) {
            return true;
        }
        boolean zRemove = this.f13751a.remove(bVar);
        if (!this.f13752b.remove(bVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            bVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = p3.l.k(this.f13751a).iterator();
        while (it.hasNext()) {
            a((l3.b) it.next());
        }
        this.f13752b.clear();
    }

    public void c() {
        this.f13753c = true;
        for (l3.b bVar : p3.l.k(this.f13751a)) {
            if (bVar.isRunning() || bVar.j()) {
                bVar.clear();
                this.f13752b.add(bVar);
            }
        }
    }

    public void d() {
        this.f13753c = true;
        for (l3.b bVar : p3.l.k(this.f13751a)) {
            if (bVar.isRunning()) {
                bVar.pause();
                this.f13752b.add(bVar);
            }
        }
    }

    public void e() {
        for (l3.b bVar : p3.l.k(this.f13751a)) {
            if (!bVar.j() && !bVar.g()) {
                bVar.clear();
                if (this.f13753c) {
                    this.f13752b.add(bVar);
                } else {
                    bVar.h();
                }
            }
        }
    }

    public void f() {
        this.f13753c = false;
        for (l3.b bVar : p3.l.k(this.f13751a)) {
            if (!bVar.j() && !bVar.isRunning()) {
                bVar.h();
            }
        }
        this.f13752b.clear();
    }

    public void g(l3.b bVar) {
        this.f13751a.add(bVar);
        if (!this.f13753c) {
            bVar.h();
        } else {
            bVar.clear();
            this.f13752b.add(bVar);
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f13751a.size() + ", isPaused=" + this.f13753c + "}";
    }
}
