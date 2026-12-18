package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class a implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f15002a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15003c;

    public a(Object[] array) {
        k.f(array, "array");
        this.f15002a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15003c < this.f15002a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f15002a;
            int i10 = this.f15003c;
            this.f15003c = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f15003c--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
