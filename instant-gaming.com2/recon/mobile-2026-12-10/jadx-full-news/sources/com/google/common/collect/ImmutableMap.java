package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Map.Entry[] f11300h = new Map.Entry[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient ImmutableSet f11301a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableSet f11302c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient ImmutableCollection f11303e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        SerializedForm(ImmutableMap immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            q it = immutableMap.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i10] = entry.getKey();
                objArr2[i10] = entry.getValue();
                i10++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        final Object a() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            a aVarB = b(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                aVarB.f(objArr[i10], objArr2[i10]);
            }
            return aVarB.c();
        }

        a b(int i10) {
            return new a(i10);
        }

        final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return a();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            ImmutableCollection immutableCollection = (ImmutableCollection) this.values;
            a aVarB = b(immutableSet.size());
            q it = immutableSet.iterator();
            q it2 = immutableCollection.iterator();
            while (it.hasNext()) {
                aVarB.f(it.next(), it2.next());
            }
            return aVarB.c();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator f11304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f11305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11307d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0137a f11308e;

        /* JADX INFO: renamed from: com.google.common.collect.ImmutableMap$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static final class C0137a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f11309a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f11310b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f11311c;

            C0137a(Object obj, Object obj2, Object obj3) {
                this.f11309a = obj;
                this.f11310b = obj2;
                this.f11311c = obj3;
            }

            IllegalArgumentException a() {
                String strValueOf = String.valueOf(this.f11309a);
                String strValueOf2 = String.valueOf(this.f11310b);
                String strValueOf3 = String.valueOf(this.f11309a);
                String strValueOf4 = String.valueOf(this.f11311c);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 39 + strValueOf2.length() + strValueOf3.length() + strValueOf4.length());
                sb.append("Multiple entries with same key: ");
                sb.append(strValueOf);
                sb.append("=");
                sb.append(strValueOf2);
                sb.append(" and ");
                sb.append(strValueOf3);
                sb.append("=");
                sb.append(strValueOf4);
                return new IllegalArgumentException(sb.toString());
            }
        }

        public a() {
            this(4);
        }

        private ImmutableMap a(boolean z10) {
            Object[] objArrE;
            C0137a c0137a;
            C0137a c0137a2;
            if (z10 && (c0137a2 = this.f11308e) != null) {
                throw c0137a2.a();
            }
            int length = this.f11306c;
            if (this.f11304a == null) {
                objArrE = this.f11305b;
            } else {
                if (this.f11307d) {
                    this.f11305b = Arrays.copyOf(this.f11305b, length * 2);
                }
                objArrE = this.f11305b;
                if (!z10) {
                    objArrE = e(objArrE, this.f11306c);
                    if (objArrE.length < this.f11305b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                j(objArrE, length, this.f11304a);
            }
            this.f11307d = true;
            RegularImmutableMap regularImmutableMapO = RegularImmutableMap.o(length, objArrE, this);
            if (!z10 || (c0137a = this.f11308e) == null) {
                return regularImmutableMapO;
            }
            throw c0137a.a();
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f11305b;
            if (i11 > objArr.length) {
                this.f11305b = Arrays.copyOf(objArr, ImmutableCollection.b.c(objArr.length, i11));
                this.f11307d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static void j(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, k.a(comparator).c(Maps.e()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public ImmutableMap b() {
            return a(false);
        }

        public ImmutableMap c() {
            return a(true);
        }

        public a f(Object obj, Object obj2) {
            d(this.f11306c + 1);
            b.a(obj, obj2);
            Object[] objArr = this.f11305b;
            int i10 = this.f11306c;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.f11306c = i10 + 1;
            return this;
        }

        public a g(Map.Entry entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a h(Iterable iterable) {
            if (iterable instanceof Collection) {
                d(this.f11306c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                g((Map.Entry) it.next());
            }
            return this;
        }

        public a i(Map map) {
            return h(map.entrySet());
        }

        a(int i10) {
            this.f11305b = new Object[i10 * 2];
            this.f11306c = 0;
            this.f11307d = false;
        }
    }

    ImmutableMap() {
    }

    public static a a() {
        return new a();
    }

    public static a b(int i10) {
        b.b(i10, "expectedSize");
        return new a(i10);
    }

    public static ImmutableMap i() {
        return RegularImmutableMap.f11325l;
    }

    public static ImmutableMap j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        b.a(obj, obj2);
        b.a(obj3, obj4);
        b.a(obj5, obj6);
        b.a(obj7, obj8);
        return RegularImmutableMap.n(4, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8});
    }

    public static ImmutableMap k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        b.a(obj, obj2);
        b.a(obj3, obj4);
        b.a(obj5, obj6);
        b.a(obj7, obj8);
        b.a(obj9, obj10);
        return RegularImmutableMap.n(5, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10});
    }

    public static ImmutableMap l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        b.a(obj, obj2);
        b.a(obj3, obj4);
        b.a(obj5, obj6);
        b.a(obj7, obj8);
        b.a(obj9, obj10);
        b.a(obj11, obj12);
        b.a(obj13, obj14);
        return RegularImmutableMap.n(7, new Object[]{obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14});
    }

    abstract ImmutableSet c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract ImmutableSet d();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return Maps.b(this, obj);
    }

    abstract ImmutableCollection f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ImmutableSet entrySet() {
        ImmutableSet immutableSet = this.f11301a;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetC = c();
        this.f11301a = immutableSetC;
        return immutableSetC;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ImmutableSet keySet() {
        ImmutableSet immutableSet = this.f11302c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetD = d();
        this.f11302c = immutableSetD;
        return immutableSetD;
    }

    @Override // java.util.Map
    public int hashCode() {
        return m.b(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection values() {
        ImmutableCollection immutableCollection = this.f11303e;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection immutableCollectionF = f();
        this.f11303e = immutableCollectionF;
        return immutableCollectionF;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return Maps.d(this);
    }

    Object writeReplace() {
        return new SerializedForm(this);
    }
}
