package a3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f197e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n f198f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.d f202d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a implements n {
        a() {
        }

        @Override // a3.n
        public boolean a(Object obj) {
            return false;
        }

        @Override // a3.n
        public n.a b(Object obj, int i10, int i11, u2.d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o f205c;

        public b(Class cls, Class cls2, o oVar) {
            this.f203a = cls;
            this.f204b = cls2;
            this.f205c = oVar;
        }

        public boolean a(Class cls) {
            return this.f203a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.f204b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c {
        c() {
        }

        public q a(List list, p0.d dVar) {
            return new q(list, dVar);
        }
    }

    public r(p0.d dVar) {
        this(dVar, f197e);
    }

    private void a(Class cls, Class cls2, o oVar, boolean z10) {
        b bVar = new b(cls, cls2, oVar);
        List list = this.f199a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private n c(b bVar) {
        return (n) p3.k.e(bVar.f205c.d(this));
    }

    private static n f() {
        return f198f;
    }

    synchronized void b(Class cls, Class cls2, o oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized n d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b bVar : this.f199a) {
                if (this.f201c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f201c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f201c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f200b.a(arrayList, this.f202d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f201c.clear();
            throw th;
        }
    }

    synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f199a) {
                if (!this.f201c.contains(bVar) && bVar.a(cls)) {
                    this.f201c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f201c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f201c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f199a) {
            if (!arrayList.contains(bVar.f204b) && bVar.a(cls)) {
                arrayList.add(bVar.f204b);
            }
        }
        return arrayList;
    }

    r(p0.d dVar, c cVar) {
        this.f199a = new ArrayList();
        this.f201c = new HashSet();
        this.f202d = dVar;
        this.f200b = cVar;
    }
}
