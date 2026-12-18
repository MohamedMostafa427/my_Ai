package f9;

import java.util.Iterator;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13403a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f13404c;

        a(d dVar) {
            this.f13404c = dVar;
            this.f13403a = dVar.f();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d next() {
            d dVar = this.f13404c;
            int iF = dVar.f();
            int i10 = this.f13403a;
            this.f13403a = i10 - 1;
            return dVar.i(iF - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13403a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Iterable, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f13405a;

        public b(d dVar) {
            this.f13405a = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f13405a);
        }
    }

    public static final Iterable a(d dVar) {
        k.f(dVar, "<this>");
        return new b(dVar);
    }
}
