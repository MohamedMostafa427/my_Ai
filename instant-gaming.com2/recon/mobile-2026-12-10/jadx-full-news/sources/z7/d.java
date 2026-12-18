package z7;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f18820i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f18821j = e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18822a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18823c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18824e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f18825h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    public d(int i10, int i11, int i12) {
        this.f18822a = i10;
        this.f18823c = i11;
        this.f18824e = i12;
        this.f18825h = b(i10, i11, i12);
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
        kotlin.jvm.internal.k.f(other, "other");
        return this.f18825h - other.f18825h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.f18825h == dVar.f18825h;
    }

    public int hashCode() {
        return this.f18825h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18822a);
        sb.append('.');
        sb.append(this.f18823c);
        sb.append('.');
        sb.append(this.f18824e);
        return sb.toString();
    }
}
