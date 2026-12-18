package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class d implements t8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f15025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.p f15028d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Iterator, n8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f15029a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15030c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f15031e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r8.f f15032h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f15033i;

        a() {
            int iG = r8.g.g(d.this.f15026b, 0, d.this.f15025a.length());
            this.f15030c = iG;
            this.f15031e = iG;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        private final void b() {
            Pair pair;
            if (this.f15031e < 0) {
                this.f15029a = 0;
                this.f15032h = null;
                return;
            }
            if (d.this.f15027c > 0) {
                int i10 = this.f15033i + 1;
                this.f15033i = i10;
                if (i10 >= d.this.f15027c) {
                    this.f15032h = new r8.f(this.f15030c, u.V(d.this.f15025a));
                    this.f15031e = -1;
                } else if (this.f15031e > d.this.f15025a.length() && (pair = (Pair) d.this.f15028d.invoke(d.this.f15025a, Integer.valueOf(this.f15031e))) != null) {
                    int iIntValue = ((Number) pair.a()).intValue();
                    int iIntValue2 = ((Number) pair.b()).intValue();
                    this.f15032h = r8.g.k(this.f15030c, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f15030c = i11;
                    this.f15031e = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f15032h = new r8.f(this.f15030c, u.V(d.this.f15025a));
                    this.f15031e = -1;
                }
            } else if (this.f15031e > d.this.f15025a.length()) {
                this.f15032h = new r8.f(this.f15030c, u.V(d.this.f15025a));
                this.f15031e = -1;
            } else {
                int iIntValue3 = ((Number) pair.a()).intValue();
                int iIntValue4 = ((Number) pair.b()).intValue();
                this.f15032h = r8.g.k(this.f15030c, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f15030c = i12;
                this.f15031e = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f15029a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public r8.f next() {
            if (this.f15029a == -1) {
                b();
            }
            if (this.f15029a == 0) {
                throw new NoSuchElementException();
            }
            r8.f fVar = this.f15032h;
            kotlin.jvm.internal.k.d(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f15032h = null;
            this.f15029a = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f15029a == -1) {
                b();
            }
            return this.f15029a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(CharSequence input, int i10, int i11, m8.p getNextMatch) {
        kotlin.jvm.internal.k.f(input, "input");
        kotlin.jvm.internal.k.f(getNextMatch, "getNextMatch");
        this.f15025a = input;
        this.f15026b = i10;
        this.f15027c = i11;
        this.f15028d = getNextMatch;
    }

    @Override // t8.f
    public Iterator iterator() {
        return new a();
    }
}
