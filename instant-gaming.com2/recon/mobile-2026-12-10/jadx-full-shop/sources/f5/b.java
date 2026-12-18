package f5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f13342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x4.p f13343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x4.i f13344c;

    b(long j10, x4.p pVar, x4.i iVar) {
        this.f13342a = j10;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f13343b = pVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f13344c = iVar;
    }

    @Override // f5.k
    public x4.i b() {
        return this.f13344c;
    }

    @Override // f5.k
    public long c() {
        return this.f13342a;
    }

    @Override // f5.k
    public x4.p d() {
        return this.f13343b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f13342a == kVar.c() && this.f13343b.equals(kVar.d()) && this.f13344c.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f13342a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f13343b.hashCode()) * 1000003) ^ this.f13344c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f13342a + ", transportContext=" + this.f13343b + ", event=" + this.f13344c + "}";
    }
}
