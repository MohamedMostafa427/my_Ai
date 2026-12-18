package p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f16535a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f16536c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakHashMap f16537e = new WeakHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16538h = 0;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c c(c cVar) {
            return cVar.f16542h;
        }

        @Override // p.b.e
        c d(c cVar) {
            return cVar.f16541e;
        }
    }

    /* JADX INFO: renamed from: p.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0221b extends e {
        C0221b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p.b.e
        c c(c cVar) {
            return cVar.f16541e;
        }

        @Override // p.b.e
        c d(c cVar) {
            return cVar.f16542h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f16539a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f16540c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c f16541e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f16542h;

        c(Object obj, Object obj2) {
            this.f16539a = obj;
            this.f16540c = obj2;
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
            return this.f16539a.equals(cVar.f16539a) && this.f16540c.equals(cVar.f16540c);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f16539a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f16540c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f16539a.hashCode() ^ this.f16540c.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f16539a + "=" + this.f16540c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f16543a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f16544c = true;

        d() {
        }

        @Override // p.b.f
        void b(c cVar) {
            c cVar2 = this.f16543a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f16542h;
                this.f16543a = cVar3;
                this.f16544c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f16544c) {
                this.f16544c = false;
                this.f16543a = b.this.f16535a;
            } else {
                c cVar = this.f16543a;
                this.f16543a = cVar != null ? cVar.f16541e : null;
            }
            return this.f16543a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f16544c) {
                return b.this.f16535a != null;
            }
            c cVar = this.f16543a;
            return (cVar == null || cVar.f16541e == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f16546a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f16547c;

        e(c cVar, c cVar2) {
            this.f16546a = cVar2;
            this.f16547c = cVar;
        }

        private c f() {
            c cVar = this.f16547c;
            c cVar2 = this.f16546a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // p.b.f
        public void b(c cVar) {
            if (this.f16546a == cVar && cVar == this.f16547c) {
                this.f16547c = null;
                this.f16546a = null;
            }
            c cVar2 = this.f16546a;
            if (cVar2 == cVar) {
                this.f16546a = c(cVar2);
            }
            if (this.f16547c == cVar) {
                this.f16547c = f();
            }
        }

        abstract c c(c cVar);

        abstract c d(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f16547c;
            this.f16547c = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f16547c != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class f {
        abstract void b(c cVar);
    }

    public Map.Entry c() {
        return this.f16535a;
    }

    public Iterator descendingIterator() {
        C0221b c0221b = new C0221b(this.f16536c, this.f16535a);
        this.f16537e.put(c0221b, Boolean.FALSE);
        return c0221b;
    }

    protected c e(Object obj) {
        c cVar = this.f16535a;
        while (cVar != null && !cVar.f16539a.equals(obj)) {
            cVar = cVar.f16541e;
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
        this.f16537e.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry g() {
        return this.f16536c;
    }

    c h(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f16538h++;
        c cVar2 = this.f16536c;
        if (cVar2 == null) {
            this.f16535a = cVar;
            this.f16536c = cVar;
            return cVar;
        }
        cVar2.f16541e = cVar;
        cVar.f16542h = cVar2;
        this.f16536c = cVar;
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
            return cVarE.f16540c;
        }
        h(obj, obj2);
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f16535a, this.f16536c);
        this.f16537e.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Object j(Object obj) {
        c cVarE = e(obj);
        if (cVarE == null) {
            return null;
        }
        this.f16538h--;
        if (!this.f16537e.isEmpty()) {
            Iterator it = this.f16537e.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(cVarE);
            }
        }
        c cVar = cVarE.f16542h;
        if (cVar != null) {
            cVar.f16541e = cVarE.f16541e;
        } else {
            this.f16535a = cVarE.f16541e;
        }
        c cVar2 = cVarE.f16541e;
        if (cVar2 != null) {
            cVar2.f16542h = cVar;
        } else {
            this.f16536c = cVar;
        }
        cVarE.f16541e = null;
        cVarE.f16542h = null;
        return cVarE.f16540c;
    }

    public int size() {
        return this.f16538h;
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
