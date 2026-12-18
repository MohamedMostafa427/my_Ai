package i3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f13734a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f13735b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13736c;

    public boolean a(l3.b bVar) {
        boolean z10 = true;
        if (bVar == null) {
            return true;
        }
        boolean zRemove = this.f13734a.remove(bVar);
        if (!this.f13735b.remove(bVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            bVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = p3.l.k(this.f13734a).iterator();
        while (it.hasNext()) {
            a((l3.b) it.next());
        }
        this.f13735b.clear();
    }

    public void c() {
        this.f13736c = true;
        for (l3.b bVar : p3.l.k(this.f13734a)) {
            if (bVar.isRunning() || bVar.j()) {
                bVar.clear();
                this.f13735b.add(bVar);
            }
        }
    }

    public void d() {
        this.f13736c = true;
        for (l3.b bVar : p3.l.k(this.f13734a)) {
            if (bVar.isRunning()) {
                bVar.pause();
                this.f13735b.add(bVar);
            }
        }
    }

    public void e() {
        for (l3.b bVar : p3.l.k(this.f13734a)) {
            if (!bVar.j() && !bVar.g()) {
                bVar.clear();
                if (this.f13736c) {
                    this.f13735b.add(bVar);
                } else {
                    bVar.h();
                }
            }
        }
    }

    public void f() {
        this.f13736c = false;
        for (l3.b bVar : p3.l.k(this.f13734a)) {
            if (!bVar.j() && !bVar.isRunning()) {
                bVar.h();
            }
        }
        this.f13735b.clear();
    }

    public void g(l3.b bVar) {
        this.f13734a.add(bVar);
        if (!this.f13736c) {
            bVar.h();
        } else {
            bVar.clear();
            this.f13735b.add(bVar);
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f13734a.size() + ", isPaused=" + this.f13736c + "}";
    }
}
