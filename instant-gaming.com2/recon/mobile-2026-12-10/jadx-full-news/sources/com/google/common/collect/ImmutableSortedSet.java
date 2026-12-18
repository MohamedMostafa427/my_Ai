package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImmutableSortedSet<E> extends ImmutableSortedSetFauxverideShim<E> implements NavigableSet<E>, n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Comparator f11315e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient ImmutableSortedSet f11316h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class SerializedForm<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final Comparator<? super E> comparator;
        final Object[] elements;

        public SerializedForm(Comparator comparator, Object[] objArr) {
            this.comparator = comparator;
            this.elements = objArr;
        }

        Object readResolve() {
            return new a(this.comparator).l(this.elements).m();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends ImmutableSet.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Comparator f11317f;

        public a(Comparator comparator) {
            this.f11317f = (Comparator) com.google.common.base.j.j(comparator);
        }

        @Override // com.google.common.collect.ImmutableSet.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a h(Object obj) {
            super.h(obj);
            return this;
        }

        public a l(Object... objArr) {
            super.i(objArr);
            return this;
        }

        public ImmutableSortedSet m() {
            ImmutableSortedSet immutableSortedSetB = ImmutableSortedSet.B(this.f11317f, this.f11293b, this.f11292a);
            this.f11293b = immutableSortedSetB.size();
            this.f11294c = true;
            return immutableSortedSetB;
        }
    }

    ImmutableSortedSet(Comparator comparator) {
        this.f11315e = comparator;
    }

    static ImmutableSortedSet B(Comparator comparator, int i10, Object... objArr) {
        if (i10 == 0) {
            return G(comparator);
        }
        j.c(objArr, i10);
        Arrays.sort(objArr, 0, i10, comparator);
        int i11 = 1;
        for (int i12 = 1; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (comparator.compare(obj, objArr[i11 - 1]) != 0) {
                objArr[i11] = obj;
                i11++;
            }
        }
        Arrays.fill(objArr, i11, i10, (Object) null);
        if (i11 < objArr.length / 2) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new RegularImmutableSortedSet(ImmutableList.m(objArr, i11), comparator);
    }

    static RegularImmutableSortedSet G(Comparator comparator) {
        return k.b().equals(comparator) ? RegularImmutableSortedSet.f11345j : new RegularImmutableSortedSet(ImmutableList.y(), comparator);
    }

    public static a K() {
        return new a(k.b());
    }

    public static ImmutableSortedSet L() {
        return RegularImmutableSortedSet.f11345j;
    }

    static int T(Comparator comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    abstract ImmutableSortedSet C();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet descendingSet() {
        ImmutableSortedSet immutableSortedSet = this.f11316h;
        if (immutableSortedSet != null) {
            return immutableSortedSet;
        }
        ImmutableSortedSet immutableSortedSetC = C();
        this.f11316h = immutableSortedSetC;
        immutableSortedSetC.f11316h = this;
        return immutableSortedSetC;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet headSet(Object obj, boolean z10) {
        return J(com.google.common.base.j.j(obj), z10);
    }

    abstract ImmutableSortedSet J(Object obj, boolean z10);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
        com.google.common.base.j.j(obj);
        com.google.common.base.j.j(obj2);
        com.google.common.base.j.d(this.f11315e.compare(obj, obj2) <= 0);
        return O(obj, z10, obj2, z11);
    }

    abstract ImmutableSortedSet O(Object obj, boolean z10, Object obj2, boolean z11);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ImmutableSortedSet tailSet(Object obj, boolean z10) {
        return R(com.google.common.base.j.j(obj), z10);
    }

    abstract ImmutableSortedSet R(Object obj, boolean z10);

    int S(Object obj, Object obj2) {
        return T(this.f11315e, obj, obj2);
    }

    @Override // java.util.SortedSet, com.google.common.collect.n
    public Comparator comparator() {
        return this.f11315e;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    public abstract q iterator();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this.f11315e, toArray());
    }
}
