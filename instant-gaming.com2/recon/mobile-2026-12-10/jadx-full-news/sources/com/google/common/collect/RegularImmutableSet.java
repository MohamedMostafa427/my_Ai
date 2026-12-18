package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableSet<E> extends ImmutableSet<E> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object[] f11338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final RegularImmutableSet f11339m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f11340e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f11341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final transient Object[] f11342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient int f11343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient int f11344k;

    static {
        Object[] objArr = new Object[0];
        f11338l = objArr;
        f11339m = new RegularImmutableSet(objArr, 0, objArr, 0, 0);
    }

    RegularImmutableSet(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f11340e = objArr;
        this.f11341h = i10;
        this.f11342i = objArr2;
        this.f11343j = i11;
        this.f11344k = i12;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f11342i;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iB = e.b(obj);
        while (true) {
            int i10 = iB & this.f11343j;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i10 + 1;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    int e(Object[] objArr, int i10) {
        System.arraycopy(this.f11340e, 0, objArr, i10, this.f11344k);
        return i10 + this.f11344k;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] f() {
        return this.f11340e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f11344k;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f11341h;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: j */
    public q iterator() {
        return c().iterator();
    }

    @Override // com.google.common.collect.ImmutableSet
    ImmutableList r() {
        return ImmutableList.m(this.f11340e, this.f11344k);
    }

    @Override // com.google.common.collect.ImmutableSet
    boolean s() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f11344k;
    }
}
