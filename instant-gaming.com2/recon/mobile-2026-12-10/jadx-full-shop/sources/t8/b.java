package t8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements f, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17542b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17543a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17544c;

        a(b bVar) {
            this.f17543a = bVar.f17541a.iterator();
            this.f17544c = bVar.f17542b;
        }

        private final void b() {
            while (this.f17544c > 0 && this.f17543a.hasNext()) {
                this.f17543a.next();
                this.f17544c--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f17543a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            return this.f17543a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(f sequence, int i10) {
        kotlin.jvm.internal.j.f(sequence, "sequence");
        this.f17541a = sequence;
        this.f17542b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // t8.c
    public f a(int i10) {
        int i11 = this.f17542b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f17541a, i11);
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a(this);
    }
}
