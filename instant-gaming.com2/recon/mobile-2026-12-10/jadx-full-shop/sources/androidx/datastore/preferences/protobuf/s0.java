package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class s0 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f3277a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f3278c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3279e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile f f3280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f3281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile c f3282j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends s0 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.s((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        public void q() {
            if (!p()) {
                if (l() > 0) {
                    android.support.v4.media.a.a(k(0).getKey());
                    throw null;
                }
                Iterator it = n().iterator();
                if (it.hasNext()) {
                    android.support.v4.media.a.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.q();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c extends f {
        private c() {
            super(s0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.s0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(s0.this, null);
        }

        /* synthetic */ c(s0 s0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class d implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f3287a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f3288c;

        d(s0 s0Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f3287a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f3287a, entry.getKey()) && b(this.f3288c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f3288c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f3287a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f3288c;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            s0.this.h();
            Object obj2 = this.f3288c;
            this.f3288c = obj;
            return obj2;
        }

        public String toString() {
            return this.f3287a + "=" + this.f3288c;
        }

        d(Comparable comparable, Object obj) {
            this.f3287a = comparable;
            this.f3288c = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            s0.this.s((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = s0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(s0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            s0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s0.this.size();
        }

        /* synthetic */ f(s0 s0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ s0(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int g(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f3277a.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((d) this.f3277a.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((d) this.f3277a.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((d) this.f3277a.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f3279e) {
            throw new UnsupportedOperationException();
        }
    }

    private void j() {
        h();
        if (!this.f3277a.isEmpty() || (this.f3277a instanceof ArrayList)) {
            return;
        }
        this.f3277a = new ArrayList(16);
    }

    private SortedMap o() {
        h();
        if (this.f3278c.isEmpty() && !(this.f3278c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3278c = treeMap;
            this.f3281i = treeMap.descendingMap();
        }
        return (SortedMap) this.f3278c;
    }

    static s0 r() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object t(int i10) {
        h();
        Object value = ((d) this.f3277a.remove(i10)).getValue();
        if (!this.f3278c.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            this.f3277a.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f3277a.isEmpty()) {
            this.f3277a.clear();
        }
        if (this.f3278c.isEmpty()) {
            return;
        }
        this.f3278c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f3278c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f3280h == null) {
            this.f3280h = new f(this, null);
        }
        return this.f3280h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return super.equals(obj);
        }
        s0 s0Var = (s0) obj;
        int size = size();
        if (size != s0Var.size()) {
            return false;
        }
        int iL = l();
        if (iL != s0Var.l()) {
            return entrySet().equals(s0Var.entrySet());
        }
        for (int i10 = 0; i10 < iL; i10++) {
            if (!k(i10).equals(s0Var.k(i10))) {
                return false;
            }
        }
        if (iL != size) {
            return this.f3278c.equals(s0Var.f3278c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? ((d) this.f3277a.get(iG)).getValue() : this.f3278c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iHashCode += ((d) this.f3277a.get(i10)).hashCode();
        }
        return m() > 0 ? iHashCode + this.f3278c.hashCode() : iHashCode;
    }

    Set i() {
        if (this.f3282j == null) {
            this.f3282j = new c(this, null);
        }
        return this.f3282j;
    }

    public Map.Entry k(int i10) {
        return (Map.Entry) this.f3277a.get(i10);
    }

    public int l() {
        return this.f3277a.size();
    }

    public int m() {
        return this.f3278c.size();
    }

    public Iterable n() {
        return this.f3278c.isEmpty() ? Collections.EMPTY_SET : this.f3278c.entrySet();
    }

    public boolean p() {
        return this.f3279e;
    }

    public void q() {
        if (this.f3279e) {
            return;
        }
        this.f3278c = this.f3278c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f3278c);
        this.f3281i = this.f3281i.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f3281i);
        this.f3279e = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return t(iG);
        }
        if (this.f3278c.isEmpty()) {
            return null;
        }
        return this.f3278c.remove(comparable);
    }

    public Object s(Comparable comparable, Object obj) {
        h();
        int iG = g(comparable);
        if (iG >= 0) {
            return ((d) this.f3277a.get(iG)).setValue(obj);
        }
        j();
        int i10 = -(iG + 1);
        if (i10 >= 16) {
            return o().put(comparable, obj);
        }
        if (this.f3277a.size() == 16) {
            d dVar = (d) this.f3277a.remove(15);
            o().put(dVar.getKey(), dVar.getValue());
        }
        this.f3277a.add(i10, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f3277a.size() + this.f3278c.size();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3283a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f3284c;

        private b() {
            this.f3283a = s0.this.f3277a.size();
        }

        private Iterator b() {
            if (this.f3284c == null) {
                this.f3284c = s0.this.f3281i.entrySet().iterator();
            }
            return this.f3284c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (b().hasNext()) {
                return (Map.Entry) b().next();
            }
            List list = s0.this.f3277a;
            int i10 = this.f3283a - 1;
            this.f3283a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f3283a;
            return (i10 > 0 && i10 <= s0.this.f3277a.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(s0 s0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3290a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3291c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Iterator f3292e;

        private e() {
            this.f3290a = -1;
        }

        private Iterator b() {
            if (this.f3292e == null) {
                this.f3292e = s0.this.f3278c.entrySet().iterator();
            }
            return this.f3292e;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f3291c = true;
            int i10 = this.f3290a + 1;
            this.f3290a = i10;
            return i10 < s0.this.f3277a.size() ? (Map.Entry) s0.this.f3277a.get(this.f3290a) : (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3290a + 1 < s0.this.f3277a.size() || (!s0.this.f3278c.isEmpty() && b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3291c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f3291c = false;
            s0.this.h();
            if (this.f3290a >= s0.this.f3277a.size()) {
                b().remove();
                return;
            }
            s0 s0Var = s0.this;
            int i10 = this.f3290a;
            this.f3290a = i10 - 1;
            s0Var.t(i10);
        }

        /* synthetic */ e(s0 s0Var, a aVar) {
            this();
        }
    }

    private s0() {
        this.f3277a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f3278c = map;
        this.f3281i = map;
    }
}
