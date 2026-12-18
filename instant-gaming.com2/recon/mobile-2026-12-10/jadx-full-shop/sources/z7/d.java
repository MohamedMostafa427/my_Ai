package z7;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f18836i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f18837j = e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18838a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18839c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18840e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18841h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        this.f18838a = i10;
        this.f18839c = i11;
        this.f18840e = i12;
        this.f18841h = b(i10, i11, i12);
    }

    private final int b(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d other) {
        kotlin.jvm.internal.j.f(other, "other");
        return this.f18841h - other.f18841h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.f18841h == dVar.f18841h;
    }

    public int hashCode() {
        return this.f18841h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18838a);
        sb.append('.');
        sb.append(this.f18839c);
        sb.append('.');
        sb.append(this.f18840e);
        return sb.toString();
    }
}
