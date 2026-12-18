package a8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f316a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f317c;

    private final boolean f() {
        this.f316a = 3;
        b();
        return this.f316a == 1;
    }

    protected abstract void b();

    protected final void c() {
        this.f316a = 2;
    }

    protected final void d(Object obj) {
        this.f317c = obj;
        this.f316a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f316a;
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
        int i10 = this.f316a;
        if (i10 == 1) {
            this.f316a = 0;
            return this.f317c;
        }
        if (i10 == 2 || !f()) {
            throw new NoSuchElementException();
        }
        this.f316a = 0;
        return this.f317c;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
