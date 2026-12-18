package a3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f189b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f190a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0.d f191c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f192e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Priority f193h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a f194i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f195j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f196k;

        a(List list, p0.d dVar) {
            this.f191c = dVar;
            p3.k.d(list);
            this.f190a = list;
            this.f192e = 0;
        }

        private void g() {
            if (this.f196k) {
                return;
            }
            if (this.f192e < this.f190a.size() - 1) {
                this.f192e++;
                e(this.f193h, this.f194i);
            } else {
                p3.k.e(this.f195j);
                this.f194i.c(new GlideException("Fetch failed", new ArrayList(this.f195j)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return ((com.bumptech.glide.load.data.d) this.f190a.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List list = this.f195j;
            if (list != null) {
                this.f191c.a(list);
            }
            this.f195j = null;
            Iterator it = this.f190a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) p3.k.e(this.f195j)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f196k = true;
            Iterator it = this.f190a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return ((com.bumptech.glide.load.data.d) this.f190a.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            this.f193h = priority;
            this.f194i = aVar;
            this.f195j = (List) this.f191c.b();
            ((com.bumptech.glide.load.data.d) this.f190a.get(this.f192e)).e(priority, this);
            if (this.f196k) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (obj != null) {
                this.f194i.f(obj);
            } else {
                g();
            }
        }
    }

    q(List list, p0.d dVar) {
        this.f188a = list;
        this.f189b = dVar;
    }

    @Override // a3.n
    public boolean a(Object obj) {
        Iterator it = this.f188a.iterator();
        while (it.hasNext()) {
            if (((n) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // a3.n
    public n.a b(Object obj, int i10, int i11, u2.d dVar) {
        n.a aVarB;
        int size = this.f188a.size();
        ArrayList arrayList = new ArrayList(size);
        u2.b bVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n nVar = (n) this.f188a.get(i12);
            if (nVar.a(obj) && (aVarB = nVar.b(obj, i10, i11, dVar)) != null) {
                bVar = aVarB.f181a;
                arrayList.add(aVarB.f183c);
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new n.a(bVar, new a(arrayList, this.f189b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f188a.toArray()) + '}';
    }
}
