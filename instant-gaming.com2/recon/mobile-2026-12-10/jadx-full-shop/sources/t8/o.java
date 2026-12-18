package t8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f17561b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17562a;

        a() {
            this.f17562a = o.this.f17560a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17562a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return o.this.f17561b.invoke(this.f17562a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public o(f sequence, m8.l transformer) {
        kotlin.jvm.internal.j.f(sequence, "sequence");
        kotlin.jvm.internal.j.f(transformer, "transformer");
        this.f17560a = sequence;
        this.f17561b = transformer;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
