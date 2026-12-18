package a8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f311a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f312c;

    private final boolean f() {
        this.f311a = 3;
        b();
        return this.f311a == 1;
    }

    protected abstract void b();

    protected final void c() {
        this.f311a = 2;
    }

    protected final void d(Object obj) {
        this.f312c = obj;
        this.f311a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f311a;
        if (i10 == 0) {
            return f();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f311a;
        if (i10 == 1) {
            this.f311a = 0;
            return this.f312c;
        }
        if (i10 == 2 || !f()) {
            throw new NoSuchElementException();
        }
        this.f311a = 0;
        return this.f312c;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
