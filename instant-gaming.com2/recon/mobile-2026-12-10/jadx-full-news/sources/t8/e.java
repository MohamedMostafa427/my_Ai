package t8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m8.a f17537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.l f17538b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f17539a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17540c = -2;

        a() {
        }

        private final void b() {
            Object objInvoke;
            if (this.f17540c == -2) {
                objInvoke = e.this.f17537a.invoke();
            } else {
                m8.l lVar = e.this.f17538b;
                Object obj = this.f17539a;
                kotlin.jvm.internal.k.c(obj);
                objInvoke = lVar.invoke(obj);
            }
            this.f17539a = objInvoke;
            this.f17540c = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f17540c < 0) {
                b();
            }
            return this.f17540c == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f17540c < 0) {
                b();
            }
            if (this.f17540c == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f17539a;
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f17540c = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(m8.a getInitialValue, m8.l getNextValue) {
        kotlin.jvm.internal.k.f(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.k.f(getNextValue, "getNextValue");
        this.f17537a = getInitialValue;
        this.f17538b = getNextValue;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
