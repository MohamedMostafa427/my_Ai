package t8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m8.l f17532c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17533a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17534c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f17535e;

        a() {
            this.f17533a = d.this.f17530a.iterator();
        }

        private final void b() {
            while (this.f17533a.hasNext()) {
                Object next = this.f17533a.next();
                if (((Boolean) d.this.f17532c.invoke(next)).booleanValue() == d.this.f17531b) {
                    this.f17535e = next;
                    this.f17534c = 1;
                    return;
                }
            }
            this.f17534c = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f17534c == -1) {
                b();
            }
            return this.f17534c == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f17534c == -1) {
                b();
            }
            if (this.f17534c == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f17535e;
            this.f17535e = null;
            this.f17534c = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(f sequence, boolean z10, m8.l predicate) {
        kotlin.jvm.internal.k.f(sequence, "sequence");
        kotlin.jvm.internal.k.f(predicate, "predicate");
        this.f17530a = sequence;
        this.f17531b = z10;
        this.f17532c = predicate;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
