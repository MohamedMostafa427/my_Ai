package t8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f17546b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17547a;

        a() {
            this.f17547a = o.this.f17545a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17547a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return o.this.f17546b.invoke(this.f17547a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public o(f sequence, m8.l transformer) {
        kotlin.jvm.internal.k.f(sequence, "sequence");
        kotlin.jvm.internal.k.f(transformer, "transformer");
        this.f17545a = sequence;
        this.f17546b = transformer;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
