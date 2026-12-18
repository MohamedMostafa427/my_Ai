package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableList f11326c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        Object readResolve() {
            return ImmutableSet.q(this.elements);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a extends ImmutableCollection.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f11327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11328e;

        public a() {
            super(4);
        }

        private void j(Object obj) {
            Objects.requireNonNull(this.f11327d);
            int length = this.f11327d.length - 1;
            int iHashCode = obj.hashCode();
            int iA = e.a(iHashCode);
            while (true) {
                int i10 = iA & length;
                Object[] objArr = this.f11327d;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.f11328e += iHashCode;
                    super.d(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iA = i10 + 1;
                }
            }
        }

        public a h(Object obj) {
            com.google.common.base.j.j(obj);
            if (this.f11327d != null && ImmutableSet.l(this.f11307b) <= this.f11327d.length) {
                j(obj);
                return this;
            }
            this.f11327d = null;
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            if (this.f11327d == null) {
                super.e(objArr);
                return this;
            }
            for (Object obj : objArr) {
                h(obj);
            }
            return this;
        }
    }

    ImmutableSet() {
    }

    private static boolean A(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    static int l(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            com.google.common.base.j.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private static ImmutableSet m(int i10, Object... objArr) {
        if (i10 == 0) {
            return t();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return u(obj);
        }
        int iL = l(i10);
        Object[] objArr2 = new Object[iL];
        int i11 = iL - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = j.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iA = e.a(iHashCode);
            while (true) {
                int i15 = iA & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (l(i13) < iL / 2) {
            return m(i13, objArr);
        }
        if (A(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new RegularImmutableSet(objArr, i12, objArr2, i11, i13);
    }

    public static ImmutableSet p(Collection collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet immutableSet = (ImmutableSet) collection;
            if (!immutableSet.i()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return m(array.length, array);
    }

    public static ImmutableSet q(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m(objArr.length, (Object[]) objArr.clone()) : u(objArr[0]);
        }
        return t();
    }

    public static ImmutableSet t() {
        return RegularImmutableSet.f11353m;
    }

    public static ImmutableSet u(Object obj) {
        return new SingletonImmutableSet(obj);
    }

    public static ImmutableSet v(Object obj, Object obj2) {
        return m(2, obj, obj2);
    }

    public static ImmutableSet w(Object obj, Object obj2, Object obj3) {
        return m(3, obj, obj2, obj3);
    }

    public static ImmutableSet x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m(5, obj, obj2, obj3, obj4, obj5);
    }

    public static ImmutableSet y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        com.google.common.base.j.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return m(length, objArr2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList c() {
        ImmutableList immutableList = this.f11326c;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListR = r();
        this.f11326c = immutableListR;
        return immutableListR;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && s() && ((ImmutableSet) obj).s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return m.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return m.b(this);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    public abstract q iterator();

    ImmutableList r() {
        return ImmutableList.l(toArray());
    }

    boolean s() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }
}
