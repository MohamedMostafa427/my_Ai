package r8;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class d implements Iterable, n8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f17152h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17153a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17154c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17155e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f17153a = i10;
        this.f17154c = g8.c.b(i10, i11, i12);
        this.f17155e = i12;
    }

    public final int c() {
        return this.f17153a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f17153a == dVar.f17153a && this.f17154c == dVar.f17154c && this.f17155e == dVar.f17155e;
    }

    public final int f() {
        return this.f17154c;
    }

    public final int g() {
        return this.f17155e;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a8.i iterator() {
        return new e(this.f17153a, this.f17154c, this.f17155e);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f17153a * 31) + this.f17154c) * 31) + this.f17155e;
    }

    public boolean isEmpty() {
        if (this.f17155e > 0) {
            return this.f17153a > this.f17154c;
        }
        return this.f17153a < this.f17154c;
    }

    public String toString() {
        StringBuilder sb;
        int i10;
        if (this.f17155e > 0) {
            sb = new StringBuilder();
            sb.append(this.f17153a);
            sb.append("..");
            sb.append(this.f17154c);
            sb.append(" step ");
            i10 = this.f17155e;
        } else {
            sb = new StringBuilder();
            sb.append(this.f17153a);
            sb.append(" downTo ");
            sb.append(this.f17154c);
            sb.append(" step ");
            i10 = -this.f17155e;
        }
        sb.append(i10);
        return sb.toString();
    }
}
