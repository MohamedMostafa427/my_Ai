package f9;

import java.util.Iterator;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13420a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f13421c;

        a(d dVar) {
            this.f13421c = dVar;
            this.f13420a = dVar.f();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d next() {
            d dVar = this.f13421c;
            int iF = dVar.f();
            int i10 = this.f13420a;
            this.f13420a = i10 - 1;
            return dVar.i(iF - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13420a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Iterable, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f13422a;

        public b(d dVar) {
            this.f13422a = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f13422a);
        }
    }

    public static final Iterable a(d dVar) {
        j.f(dVar, "<this>");
        return new b(dVar);
    }
}
