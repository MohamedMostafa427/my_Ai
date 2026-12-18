package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class b1 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12613a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f12614c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f12615e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile g f12617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f12618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile c f12619k;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends b1 {
        a(int i10) {
            super(i10, null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.s((Comparable) obj, obj2);
        }

        @Override // com.google.protobuf.b1
        public void q() {
            if (!p()) {
                for (int i10 = 0; i10 < l(); i10++) {
                    Map.Entry entryK = k(i10);
                    if (((r.b) entryK.getKey()).e()) {
                        entryK.setValue(Collections.unmodifiableList((List) entryK.getValue()));
                    }
                }
                for (Map.Entry entry : n()) {
                    if (((r.b) entry.getKey()).e()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.q();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c extends g {
        private c() {
            super(b1.this, null);
        }

        @Override // com.google.protobuf.b1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(b1.this, null);
        }

        /* synthetic */ c(b1 b1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f12624a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f12625b = new b();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class b implements Iterable {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return d.f12624a;
            }
        }

        static Iterable b() {
            return f12625b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class e implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f12626a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f12627c;

        e(b1 b1Var, Map.Entry entry) {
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
        public int compareTo(e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f12626a;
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
            return b(this.f12626a, entry.getKey()) && b(this.f12627c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f12627c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f12626a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f12627c;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            b1.this.h();
            Object obj2 = this.f12627c;
            this.f12627c = obj;
            return obj2;
        }

        public String toString() {
            return this.f12626a + "=" + this.f12627c;
        }

        e(Comparable comparable, Object obj) {
            this.f12626a = comparable;
            this.f12627c = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class g extends AbstractSet {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            b1.this.s((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = b1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new f(b1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            b1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b1.this.size();
        }

        /* synthetic */ g(b1 b1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ b1(int i10, a aVar) {
        this(i10);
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
        int size = this.f12614c.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((e) this.f12614c.get(i12)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((e) this.f12614c.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((e) this.f12614c.get(i12)).getKey());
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
        if (this.f12616h) {
            throw new UnsupportedOperationException();
        }
    }

    private void j() {
        h();
        if (!this.f12614c.isEmpty() || (this.f12614c instanceof ArrayList)) {
            return;
        }
        this.f12614c = new ArrayList(this.f12613a);
    }

    private SortedMap o() {
        h();
        if (this.f12615e.isEmpty() && !(this.f12615e instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f12615e = treeMap;
            this.f12618j = treeMap.descendingMap();
        }
        return (SortedMap) this.f12615e;
    }

    static b1 r(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object t(int i10) {
        h();
        Object value = ((e) this.f12614c.remove(i10)).getValue();
        if (!this.f12615e.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            this.f12614c.add(new e(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f12614c.isEmpty()) {
            this.f12614c.clear();
        }
        if (this.f12615e.isEmpty()) {
            return;
        }
        this.f12615e.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return g(comparable) >= 0 || this.f12615e.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f12617i == null) {
            this.f12617i = new g(this, null);
        }
        return this.f12617i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return super.equals(obj);
        }
        b1 b1Var = (b1) obj;
        int size = size();
        if (size != b1Var.size()) {
            return false;
        }
        int iL = l();
        if (iL != b1Var.l()) {
            return entrySet().equals(b1Var.entrySet());
        }
        for (int i10 = 0; i10 < iL; i10++) {
            if (!k(i10).equals(b1Var.k(i10))) {
                return false;
            }
        }
        if (iL != size) {
            return this.f12615e.equals(b1Var.f12615e);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        return iG >= 0 ? ((e) this.f12614c.get(iG)).getValue() : this.f12615e.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iL; i10++) {
            iHashCode += ((e) this.f12614c.get(i10)).hashCode();
        }
        return m() > 0 ? iHashCode + this.f12615e.hashCode() : iHashCode;
    }

    Set i() {
        if (this.f12619k == null) {
            this.f12619k = new c(this, null);
        }
        return this.f12619k;
    }

    public Map.Entry k(int i10) {
        return (Map.Entry) this.f12614c.get(i10);
    }

    public int l() {
        return this.f12614c.size();
    }

    public int m() {
        return this.f12615e.size();
    }

    public Iterable n() {
        return this.f12615e.isEmpty() ? d.b() : this.f12615e.entrySet();
    }

    public boolean p() {
        return this.f12616h;
    }

    public void q() {
        if (this.f12616h) {
            return;
        }
        this.f12615e = this.f12615e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f12615e);
        this.f12618j = this.f12618j.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f12618j);
        this.f12616h = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iG = g(comparable);
        if (iG >= 0) {
            return t(iG);
        }
        if (this.f12615e.isEmpty()) {
            return null;
        }
        return this.f12615e.remove(comparable);
    }

    public Object s(Comparable comparable, Object obj) {
        h();
        int iG = g(comparable);
        if (iG >= 0) {
            return ((e) this.f12614c.get(iG)).setValue(obj);
        }
        j();
        int i10 = -(iG + 1);
        if (i10 >= this.f12613a) {
            return o().put(comparable, obj);
        }
        int size = this.f12614c.size();
        int i11 = this.f12613a;
        if (size == i11) {
            e eVar = (e) this.f12614c.remove(i11 - 1);
            o().put(eVar.getKey(), eVar.getValue());
        }
        this.f12614c.add(i10, new e(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12614c.size() + this.f12615e.size();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12620a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f12621c;

        private b() {
            this.f12620a = b1.this.f12614c.size();
        }

        private Iterator b() {
            if (this.f12621c == null) {
                this.f12621c = b1.this.f12618j.entrySet().iterator();
            }
            return this.f12621c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (b().hasNext()) {
                return (Map.Entry) b().next();
            }
            List list = b1.this.f12614c;
            int i10 = this.f12620a - 1;
            this.f12620a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f12620a;
            return (i10 > 0 && i10 <= b1.this.f12614c.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(b1 b1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12629a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12630c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Iterator f12631e;

        private f() {
            this.f12629a = -1;
        }

        private Iterator b() {
            if (this.f12631e == null) {
                this.f12631e = b1.this.f12615e.entrySet().iterator();
            }
            return this.f12631e;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f12630c = true;
            int i10 = this.f12629a + 1;
            this.f12629a = i10;
            return i10 < b1.this.f12614c.size() ? (Map.Entry) b1.this.f12614c.get(this.f12629a) : (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12629a + 1 < b1.this.f12614c.size() || (!b1.this.f12615e.isEmpty() && b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f12630c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f12630c = false;
            b1.this.h();
            if (this.f12629a >= b1.this.f12614c.size()) {
                b().remove();
                return;
            }
            b1 b1Var = b1.this;
            int i10 = this.f12629a;
            this.f12629a = i10 - 1;
            b1Var.t(i10);
        }

        /* synthetic */ f(b1 b1Var, a aVar) {
            this();
        }
    }

    private b1(int i10) {
        this.f12613a = i10;
        this.f12614c = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f12615e = map;
        this.f12618j = map;
    }
}
