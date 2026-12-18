package t8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f17545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m8.l f17547c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f17548a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17549c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f17550e;

        a() {
            this.f17548a = d.this.f17545a.iterator();
        }

        private final void b() {
            while (this.f17548a.hasNext()) {
                Object next = this.f17548a.next();
                if (((Boolean) d.this.f17547c.invoke(next)).booleanValue() == d.this.f17546b) {
                    this.f17550e = next;
                    this.f17549c = 1;
                    return;
                }
            }
            this.f17549c = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f17549c == -1) {
                b();
            }
            return this.f17549c == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f17549c == -1) {
                b();
            }
            if (this.f17549c == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f17550e;
            this.f17550e = null;
            this.f17549c = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(f sequence, boolean z10, m8.l predicate) {
        kotlin.jvm.internal.j.f(sequence, "sequence");
        kotlin.jvm.internal.j.f(predicate, "predicate");
        this.f17545a = sequence;
        this.f17546b = z10;
        this.f17547c = predicate;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
