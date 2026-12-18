package w4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17917a;

    a(long j10) {
        this.f17917a = j10;
    }

    @Override // w4.b
    public long c() {
        return this.f17917a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f17917a == ((b) obj).c();
    }

    public int hashCode() {
        long j10 = this.f17917a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f17917a + "}";
    }
}
