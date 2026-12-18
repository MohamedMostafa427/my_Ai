package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class RegularImmutableList<E> extends ImmutableList<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final ImmutableList f11336i = new RegularImmutableList(new Object[0], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f11337e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f11338h;

    RegularImmutableList(Object[] objArr, int i10) {
        this.f11337e = objArr;
        this.f11338h = i10;
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    int e(Object[] objArr, int i10) {
        System.arraycopy(this.f11337e, 0, objArr, i10, this.f11338h);
        return i10 + this.f11338h;
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object[] f() {
        return this.f11337e;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int g() {
        return this.f11338h;
    }

    @Override // java.util.List
    public Object get(int i10) {
        com.google.common.base.j.h(i10, this.f11338h);
        Object obj = this.f11337e[i10];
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
        return this.f11338h;
    }
}
