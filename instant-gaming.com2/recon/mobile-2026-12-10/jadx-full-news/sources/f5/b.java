package f5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f13325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x4.p f13326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x4.i f13327c;

    b(long j10, x4.p pVar, x4.i iVar) {
        this.f13325a = j10;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f13326b = pVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f13327c = iVar;
    }

    @Override // f5.k
    public x4.i b() {
        return this.f13327c;
    }

    @Override // f5.k
    public long c() {
        return this.f13325a;
    }

    @Override // f5.k
    public x4.p d() {
        return this.f13326b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f13325a == kVar.c() && this.f13326b.equals(kVar.d()) && this.f13327c.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f13325a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f13326b.hashCode()) * 1000003) ^ this.f13327c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f13325a + ", transportContext=" + this.f13326b + ", event=" + this.f13327c + "}";
    }
}
