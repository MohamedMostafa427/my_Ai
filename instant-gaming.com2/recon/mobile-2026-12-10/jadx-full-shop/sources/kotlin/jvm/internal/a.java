package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class a implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f15019a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15020c;

    public a(Object[] array) {
        j.f(array, "array");
        this.f15019a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15020c < this.f15019a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f15019a;
            int i10 = this.f15020c;
            this.f15020c = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f15020c--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
