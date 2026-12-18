package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final ImmutableList f11322i = new RegularImmutableList(new Object[0], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f11323e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f11324h;

    RegularImmutableList(Object[] objArr, int i10) {
        this.f11323e = objArr;
        this.f11324h = i10;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    int e(Object[] objArr, int i10) {
        System.arraycopy(this.f11323e, 0, objArr, i10, this.f11324h);
        return i10 + this.f11324h;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] f() {
        return this.f11323e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f11324h;
    }

    @Override // java.util.List
    public Object get(int i10) {
        com.google.common.base.j.h(i10, this.f11324h);
        Object obj = this.f11323e[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int h() {
        return 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11324h;
    }
}
