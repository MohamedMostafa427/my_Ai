package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11348a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11349c;

    protected a(int i10, int i11) {
        com.google.common.base.j.m(i11, i10);
        this.f11348a = i10;
        this.f11349c = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f11349c < this.f11348a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11349c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f11349c;
        this.f11349c = i10 + 1;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11349c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f11349c - 1;
        this.f11349c = i10;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11349c - 1;
    }
}
