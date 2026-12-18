package t8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements f, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17527b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17528a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17529c;

        a(b bVar) {
            this.f17528a = bVar.f17526a.iterator();
            this.f17529c = bVar.f17527b;
        }

        private final void b() {
            while (this.f17529c > 0 && this.f17528a.hasNext()) {
                this.f17528a.next();
                this.f17529c--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f17528a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            return this.f17528a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(f sequence, int i10) {
        kotlin.jvm.internal.k.f(sequence, "sequence");
        this.f17526a = sequence;
        this.f17527b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // t8.c
    public f a(int i10) {
        int i11 = this.f17527b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f17526a, i11);
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a(this);
    }
}
