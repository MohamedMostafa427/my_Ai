package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1376a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1377c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1378e;

    public k(int i10) {
        this.f1376a = i10;
    }

    protected abstract Object b(int i10);

    protected abstract void c(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1377c < this.f1376a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = b(this.f1377c);
        this.f1377c++;
        this.f1378e = true;
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f1378e) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f1377c - 1;
        this.f1377c = i10;
        c(i10);
        this.f1376a--;
        this.f1378e = false;
    }
}
