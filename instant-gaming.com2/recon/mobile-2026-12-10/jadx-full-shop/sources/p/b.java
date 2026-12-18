package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f16551a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f16552c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakHashMap f16553e = new WeakHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16554h = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c c(c cVar) {
            return cVar.f16558h;
        }

        @Override // p.b.e
        c d(c cVar) {
            return cVar.f16557e;
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0222b extends e {
        C0222b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c c(c cVar) {
            return cVar.f16557e;
        }

        @Override // p.b.e
        c d(c cVar) {
            return cVar.f16558h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f16555a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f16556c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c f16557e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f16558h;

        c(Object obj, Object obj2) {
            this.f16555a = obj;
            this.f16556c = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f16555a.equals(cVar.f16555a) && this.f16556c.equals(cVar.f16556c);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f16555a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f16556c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f16555a.hashCode() ^ this.f16556c.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f16555a + "=" + this.f16556c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f16559a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f16560c = true;

        d() {
        }

        @Override // p.b.f
        void b(c cVar) {
            c cVar2 = this.f16559a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f16558h;
                this.f16559a = cVar3;
                this.f16560c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f16560c) {
                this.f16560c = false;
                this.f16559a = b.this.f16551a;
            } else {
                c cVar = this.f16559a;
                this.f16559a = cVar != null ? cVar.f16557e : null;
            }
            return this.f16559a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f16560c) {
                return b.this.f16551a != null;
            }
            c cVar = this.f16559a;
            return (cVar == null || cVar.f16557e == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f16562a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f16563c;

        e(c cVar, c cVar2) {
            this.f16562a = cVar2;
            this.f16563c = cVar;
        }

        private c f() {
            c cVar = this.f16563c;
            c cVar2 = this.f16562a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // p.b.f
        public void b(c cVar) {
            if (this.f16562a == cVar && cVar == this.f16563c) {
                this.f16563c = null;
                this.f16562a = null;
            }
            c cVar2 = this.f16562a;
            if (cVar2 == cVar) {
                this.f16562a = c(cVar2);
            }
            if (this.f16563c == cVar) {
                this.f16563c = f();
            }
        }

        abstract c c(c cVar);

        abstract c d(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f16563c;
            this.f16563c = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16563c != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class f {
        abstract void b(c cVar);
    }

    public Map.Entry c() {
        return this.f16551a;
    }

    public Iterator descendingIterator() {
        C0222b c0222b = new C0222b(this.f16552c, this.f16551a);
        this.f16553e.put(c0222b, Boolean.FALSE);
        return c0222b;
    }

    protected c e(Object obj) {
        c cVar = this.f16551a;
        while (cVar != null && !cVar.f16555a.equals(obj)) {
            cVar = cVar.f16557e;
        }
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public d f() {
        d dVar = new d();
        this.f16553e.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry g() {
        return this.f16552c;
    }

    c h(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f16554h++;
        c cVar2 = this.f16552c;
        if (cVar2 == null) {
            this.f16551a = cVar;
            this.f16552c = cVar;
            return cVar;
        }
        cVar2.f16557e = cVar;
        cVar.f16558h = cVar2;
        this.f16552c = cVar;
        return cVar;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public Object i(Object obj, Object obj2) {
        c cVarE = e(obj);
        if (cVarE != null) {
            return cVarE.f16556c;
        }
        h(obj, obj2);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f16551a, this.f16552c);
        this.f16553e.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Object j(Object obj) {
        c cVarE = e(obj);
        if (cVarE == null) {
            return null;
        }
        this.f16554h--;
        if (!this.f16553e.isEmpty()) {
            Iterator it = this.f16553e.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(cVarE);
            }
        }
        c cVar = cVarE.f16558h;
        if (cVar != null) {
            cVar.f16557e = cVarE.f16557e;
        } else {
            this.f16551a = cVarE.f16557e;
        }
        c cVar2 = cVarE.f16557e;
        if (cVar2 != null) {
            cVar2.f16558h = cVar;
        } else {
            this.f16552c = cVar;
        }
        cVarE.f16557e = null;
        cVarE.f16558h = null;
        return cVarE.f16556c;
    }

    public int size() {
        return this.f16554h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
