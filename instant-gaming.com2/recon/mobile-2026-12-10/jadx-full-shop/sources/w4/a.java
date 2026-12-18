package w4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17932a;

    a(long j10) {
        this.f17932a = j10;
    }

    @Override // w4.b
    public long c() {
        return this.f17932a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f17932a == ((b) obj).c();
    }

    public int hashCode() {
        long j10 = this.f17932a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f17932a + "}";
    }
}
