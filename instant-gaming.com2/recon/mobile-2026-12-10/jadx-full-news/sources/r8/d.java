package r8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class d implements Iterable, n8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f17136h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17137a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17138c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17139e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final d a(int i10, int i11, int i12) {
            return new d(i10, i11, i12);
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f17137a = i10;
        this.f17138c = g8.c.b(i10, i11, i12);
        this.f17139e = i12;
    }

    public final int c() {
        return this.f17137a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f17137a == dVar.f17137a && this.f17138c == dVar.f17138c && this.f17139e == dVar.f17139e;
    }

    public final int f() {
        return this.f17138c;
    }

    public final int g() {
        return this.f17139e;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a8.i iterator() {
        return new e(this.f17137a, this.f17138c, this.f17139e);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f17137a * 31) + this.f17138c) * 31) + this.f17139e;
    }

    public boolean isEmpty() {
        if (this.f17139e > 0) {
            return this.f17137a > this.f17138c;
        }
        return this.f17137a < this.f17138c;
    }

    public String toString() {
        StringBuilder sb;
        int i10;
        if (this.f17139e > 0) {
            sb = new StringBuilder();
            sb.append(this.f17137a);
            sb.append("..");
            sb.append(this.f17138c);
            sb.append(" step ");
            i10 = this.f17139e;
        } else {
            sb = new StringBuilder();
            sb.append(this.f17137a);
            sb.append(" downTo ");
            sb.append(this.f17138c);
            sb.append(" step ");
            i10 = -this.f17139e;
        }
        sb.append(i10);
        return sb.toString();
    }
}
