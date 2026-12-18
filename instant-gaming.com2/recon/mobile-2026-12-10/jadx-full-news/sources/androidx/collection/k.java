package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Iterator, n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1381a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1382c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1383e;

    public k(int i10) {
        this.f1381a = i10;
    }

    protected abstract Object b(int i10);

    protected abstract void c(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1382c < this.f1381a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = b(this.f1382c);
        this.f1382c++;
        this.f1383e = true;
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f1383e) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f1382c - 1;
        this.f1382c = i10;
        c(i10);
        this.f1381a--;
        this.f1383e = false;
    }
}
