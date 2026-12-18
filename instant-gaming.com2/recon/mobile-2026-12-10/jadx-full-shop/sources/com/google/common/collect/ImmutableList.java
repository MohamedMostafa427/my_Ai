package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f11309c = new b(RegularImmutableList.f11336i, 0);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class ReverseImmutableList<E> extends ImmutableList<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient ImmutableList f11310e;

        ReverseImmutableList(ImmutableList immutableList) {
            this.f11310e = immutableList;
        }

        private int K(int i10) {
            return (size() - 1) - i10;
        }

        private int L(int i10) {
            return size() - i10;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList H() {
            return this.f11310e;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public ImmutableList subList(int i10, int i11) {
            com.google.common.base.j.o(i10, i11, size());
            return this.f11310e.subList(L(i11), L(i10)).H();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f11310e.contains(obj);
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.j.h(i10, size());
            return this.f11310e.get(K(i10));
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean i() {
            return this.f11310e.i();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.f11310e.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return K(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.f11310e.indexOf(obj);
            if (iIndexOf >= 0) {
                return K(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f11310e.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        Object readResolve() {
            return ImmutableList.v(this.elements);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class SubList extends ImmutableList<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final transient int f11311e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final transient int f11312h;

        SubList(int i10, int i11) {
            this.f11311e = i10;
            this.f11312h = i11;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* JADX INFO: renamed from: I */
        public ImmutableList subList(int i10, int i11) {
            com.google.common.base.j.o(i10, i11, this.f11312h);
            ImmutableList immutableList = ImmutableList.this;
            int i12 = this.f11311e;
            return immutableList.subList(i10 + i12, i11 + i12);
        }

        @Override // com.google.common.collect.ImmutableCollection
        Object[] f() {
            return ImmutableList.this.f();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int g() {
            return ImmutableList.this.h() + this.f11311e + this.f11312h;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.j.h(i10, this.f11312h);
            return ImmutableList.this.get(i10 + this.f11311e);
        }

        @Override // com.google.common.collect.ImmutableCollection
        int h() {
            return ImmutableList.this.h() + this.f11311e;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean i() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f11312h;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends ImmutableCollection.a {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            super.e(objArr);
            return this;
        }

        public a j(Iterator it) {
            super.b(it);
            return this;
        }

        public ImmutableList k() {
            this.f11308c = true;
            return ImmutableList.m(this.f11306a, this.f11307b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b extends com.google.common.collect.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ImmutableList f11313e;

        b(ImmutableList immutableList, int i10) {
            super(immutableList.size(), i10);
            this.f11313e = immutableList;
        }

        @Override // com.google.common.collect.a
        protected Object b(int i10) {
            return this.f11313e.get(i10);
        }
    }

    ImmutableList() {
    }

    public static ImmutableList A(Object obj) {
        return r(obj);
    }

    public static ImmutableList B(Object obj, Object obj2) {
        return r(obj, obj2);
    }

    public static ImmutableList C(Object obj, Object obj2, Object obj3) {
        return r(obj, obj2, obj3);
    }

    public static ImmutableList D(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return r(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public static ImmutableList G(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        com.google.common.base.j.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return r(objArr2);
    }

    static ImmutableList l(Object[] objArr) {
        return m(objArr, objArr.length);
    }

    static ImmutableList m(Object[] objArr, int i10) {
        return i10 == 0 ? y() : new RegularImmutableList(objArr, i10);
    }

    public static a p() {
        return new a();
    }

    public static a q(int i10) {
        com.google.common.collect.b.b(i10, "expectedSize");
        return new a(i10);
    }

    private static ImmutableList r(Object... objArr) {
        return l(j.b(objArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableList s(Iterable iterable) {
        com.google.common.base.j.j(iterable);
        return iterable instanceof Collection ? t((Collection) iterable) : u(iterable.iterator());
    }

    public static ImmutableList t(Collection collection) {
        if (!(collection instanceof ImmutableCollection)) {
            return r(collection.toArray());
        }
        ImmutableList immutableListC = ((ImmutableCollection) collection).c();
        return immutableListC.i() ? l(immutableListC.toArray()) : immutableListC;
    }

    public static ImmutableList u(Iterator it) {
        if (!it.hasNext()) {
            return y();
        }
        Object next = it.next();
        return !it.hasNext() ? A(next) : new a().a(next).j(it).k();
    }

    public static ImmutableList v(Object[] objArr) {
        return objArr.length == 0 ? y() : r((Object[]) objArr.clone());
    }

    public static ImmutableList y() {
        return RegularImmutableList.f11336i;
    }

    public ImmutableList H() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: I */
    public ImmutableList subList(int i10, int i11) {
        com.google.common.base.j.o(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? y() : J(i10, i11);
    }

    ImmutableList J(int i10, int i11) {
        return new SubList(i10, i11 - i10);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int e(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return h.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return h.b(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public q iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return h.d(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public r listIterator() {
        return listIterator(0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public r listIterator(int i10) {
        com.google.common.base.j.m(i10, size());
        return isEmpty() ? f11309c : new b(this, i10);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList c() {
        return this;
    }
}
