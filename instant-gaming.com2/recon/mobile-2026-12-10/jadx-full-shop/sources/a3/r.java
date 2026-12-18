package a3;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f193e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n f194f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.d f198d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o f201c;

        public b(Class cls, Class cls2, o oVar) {
            this.f199a = cls;
            this.f200b = cls2;
            this.f201c = oVar;
        }

        public boolean a(Class cls) {
            return this.f199a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.f200b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c {
        c() {
        }

        public q a(List list, p0.d dVar) {
            return new q(list, dVar);
        }
    }

    public r(p0.d dVar) {
        this(dVar, f193e);
    }

    private void a(Class cls, Class cls2, o oVar, boolean z10) {
        b bVar = new b(cls, cls2, oVar);
        List list = this.f195a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private n c(b bVar) {
        return (n) p3.k.e(bVar.f201c.d(this));
    }

    private static n f() {
        return f194f;
    }

    synchronized void b(Class cls, Class cls2, o oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized n d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b bVar : this.f195a) {
                if (this.f197c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f197c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f197c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f196b.a(arrayList, this.f198d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f197c.clear();
            throw th;
        }
    }

    synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f195a) {
                if (!this.f197c.contains(bVar) && bVar.a(cls)) {
                    this.f197c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f197c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f197c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f195a) {
            if (!arrayList.contains(bVar.f200b) && bVar.a(cls)) {
                arrayList.add(bVar.f200b);
            }
        }
        return arrayList;
    }

    r(p0.d dVar, c cVar) {
        this.f195a = new ArrayList();
        this.f197c = new HashSet();
        this.f198d = dVar;
        this.f196b = cVar;
    }
}
