package a3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.d f185b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f186a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p0.d f187c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f188e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Priority f189h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a f190i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f191j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f192k;

        a(List list, p0.d dVar) {
            this.f187c = dVar;
            p3.k.d(list);
            this.f186a = list;
            this.f188e = 0;
        }

        private void g() {
            if (this.f192k) {
                return;
            }
            if (this.f188e < this.f186a.size() - 1) {
                this.f188e++;
                e(this.f189h, this.f190i);
            } else {
                p3.k.e(this.f191j);
                this.f190i.c(new GlideException("Fetch failed", new ArrayList(this.f191j)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return ((com.bumptech.glide.load.data.d) this.f186a.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List list = this.f191j;
            if (list != null) {
                this.f187c.a(list);
            }
            this.f191j = null;
            Iterator it = this.f186a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) p3.k.e(this.f191j)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f192k = true;
            Iterator it = this.f186a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public DataSource d() {
            return ((com.bumptech.glide.load.data.d) this.f186a.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(Priority priority, com.bumptech.glide.load.data.d.a aVar) {
            this.f189h = priority;
            this.f190i = aVar;
            this.f191j = (List) this.f187c.b();
            ((com.bumptech.glide.load.data.d) this.f186a.get(this.f188e)).e(priority, this);
            if (this.f192k) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (obj != null) {
                this.f190i.f(obj);
            } else {
                g();
            }
        }
    }

    q(List list, p0.d dVar) {
        this.f184a = list;
        this.f185b = dVar;
    }

    @Override // a3.n
    public boolean a(Object obj) {
        Iterator it = this.f184a.iterator();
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
        int size = this.f184a.size();
        ArrayList arrayList = new ArrayList(size);
        u2.b bVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n nVar = (n) this.f184a.get(i12);
            if (nVar.a(obj) && (aVarB = nVar.b(obj, i10, i11, dVar)) != null) {
                bVar = aVarB.f177a;
                arrayList.add(aVarB.f179c);
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new n.a(bVar, new a(arrayList, this.f185b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f184a.toArray()) + '}';
    }
}
