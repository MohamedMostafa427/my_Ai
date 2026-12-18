package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class d implements t8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f15041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.p f15044d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15045a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15046c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f15047e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r8.f f15048h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f15049i;

        a() {
            int iG = r8.g.g(d.this.f15042b, 0, d.this.f15041a.length());
            this.f15046c = iG;
            this.f15047e = iG;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        private final void b() {
            Pair pair;
            if (this.f15047e < 0) {
                this.f15045a = 0;
                this.f15048h = null;
                return;
            }
            if (d.this.f15043c > 0) {
                int i10 = this.f15049i + 1;
                this.f15049i = i10;
                if (i10 >= d.this.f15043c) {
                    this.f15048h = new r8.f(this.f15046c, u.V(d.this.f15041a));
                    this.f15047e = -1;
                } else if (this.f15047e > d.this.f15041a.length() && (pair = (Pair) d.this.f15044d.invoke(d.this.f15041a, Integer.valueOf(this.f15047e))) != null) {
                    int iIntValue = ((Number) pair.a()).intValue();
                    int iIntValue2 = ((Number) pair.b()).intValue();
                    this.f15048h = r8.g.k(this.f15046c, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f15046c = i11;
                    this.f15047e = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f15048h = new r8.f(this.f15046c, u.V(d.this.f15041a));
                    this.f15047e = -1;
                }
            } else if (this.f15047e > d.this.f15041a.length()) {
                this.f15048h = new r8.f(this.f15046c, u.V(d.this.f15041a));
                this.f15047e = -1;
            } else {
                int iIntValue3 = ((Number) pair.a()).intValue();
                int iIntValue4 = ((Number) pair.b()).intValue();
                this.f15048h = r8.g.k(this.f15046c, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f15046c = i12;
                this.f15047e = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f15045a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public r8.f next() {
            if (this.f15045a == -1) {
                b();
            }
            if (this.f15045a == 0) {
                throw new NoSuchElementException();
            }
            r8.f fVar = this.f15048h;
            kotlin.jvm.internal.j.d(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f15048h = null;
            this.f15045a = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f15045a == -1) {
                b();
            }
            return this.f15045a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(CharSequence input, int i10, int i11, m8.p getNextMatch) {
        kotlin.jvm.internal.j.f(input, "input");
        kotlin.jvm.internal.j.f(getNextMatch, "getNextMatch");
        this.f15041a = input;
        this.f15042b = i10;
        this.f15043c = i11;
        this.f15044d = getNextMatch;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
