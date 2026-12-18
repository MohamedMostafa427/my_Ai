package t8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.a f17552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f17553b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f17554a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17555c = -2;

        a() {
        }

        private final void b() {
            Object objInvoke;
            if (this.f17555c == -2) {
                objInvoke = e.this.f17552a.invoke();
            } else {
                m8.l lVar = e.this.f17553b;
                Object obj = this.f17554a;
                kotlin.jvm.internal.j.c(obj);
                objInvoke = lVar.invoke(obj);
            }
            this.f17554a = objInvoke;
            this.f17555c = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f17555c < 0) {
                b();
            }
            return this.f17555c == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f17555c < 0) {
                b();
            }
            if (this.f17555c == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f17554a;
            kotlin.jvm.internal.j.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f17555c = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(m8.a getInitialValue, m8.l getNextValue) {
        kotlin.jvm.internal.j.f(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.j.f(getNextValue, "getNextValue");
        this.f17552a = getInitialValue;
        this.f17553b = getNextValue;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
