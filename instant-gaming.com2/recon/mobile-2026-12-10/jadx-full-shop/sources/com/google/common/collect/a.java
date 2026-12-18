package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11362a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11363c;

    protected a(int i10, int i11) {
        com.google.common.base.j.m(i11, i10);
        this.f11362a = i10;
        this.f11363c = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11363c < this.f11362a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11363c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f11363c;
        this.f11363c = i10 + 1;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11363c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f11363c - 1;
        this.f11363c = i10;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11363c - 1;
    }
}
