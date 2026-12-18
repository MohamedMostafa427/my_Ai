package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableSortedSet<E> extends ImmutableSortedSet<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final RegularImmutableSortedSet f11345j = new RegularImmutableSortedSet(ImmutableList.y(), k.b());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final transient ImmutableList f11346i;

    RegularImmutableSortedSet(ImmutableList immutableList, Comparator comparator) {
        super(comparator);
        this.f11346i = immutableList;
    }

    private int Y(Object obj) {
        return Collections.binarySearch(this.f11346i, obj, Z());
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet C() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f11315e);
        return isEmpty() ? ImmutableSortedSet.G(comparatorReverseOrder) : new RegularImmutableSortedSet(this.f11346i.H(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet J(Object obj, boolean z10) {
        return V(0, W(obj, z10));
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet O(Object obj, boolean z10, Object obj2, boolean z11) {
        return R(obj, z10).J(obj2, z11);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    ImmutableSortedSet R(Object obj, boolean z10) {
        return V(X(obj, z10), size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public q descendingIterator() {
        return this.f11346i.H().iterator();
    }

    RegularImmutableSortedSet V(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 < i11 ? new RegularImmutableSortedSet(this.f11346i.subList(i10, i11), this.f11315e) : ImmutableSortedSet.G(this.f11315e);
    }

    int W(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f11346i, com.google.common.base.j.j(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    int X(Object obj, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f11346i, com.google.common.base.j.j(obj), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    Comparator Z() {
        return this.f11315e;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public ImmutableList c() {
        return this.f11346i;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        int iX = X(obj, true);
        if (iX == size()) {
            return null;
        }
        return this.f11346i.get(iX);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Y(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        if (!o.b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        q it = iterator();
        Iterator<E> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        E next = it2.next();
        Object next2 = it.next();
        while (true) {
            try {
                int iS = S(next2, next);
                if (iS < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iS == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iS > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    int e(Object[] objArr, int i10) {
        return this.f11346i.e(objArr, i10);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!o.b(this.f11315e, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            q it2 = iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                E next2 = it.next();
                if (next2 == null || S(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] f() {
        return this.f11346i.f();
    }

    @Override // java.util.SortedSet
    public Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f11346i.get(0);
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        int iW = W(obj, true) - 1;
        if (iW == -1) {
            return null;
        }
        return this.f11346i.get(iW);
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f11346i.g();
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return this.f11346i.h();
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        int iX = X(obj, false);
        if (iX == size()) {
            return null;
        }
        return this.f11346i.get(iX);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean i() {
        return this.f11346i.i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: j */
    public q iterator() {
        return this.f11346i.iterator();
    }

    @Override // java.util.SortedSet
    public Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f11346i.get(size() - 1);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        int iW = W(obj, false) - 1;
        if (iW == -1) {
            return null;
        }
        return this.f11346i.get(iW);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f11346i.size();
    }
}
