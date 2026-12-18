package y4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f18693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18694b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f18695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f18696b;

        b() {
        }

        @Override // y4.e.a
        public e a() {
            String str = "";
            if (this.f18695a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f18695a, this.f18696b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // y4.e.a
        public e.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f18695a = iterable;
            return this;
        }

        @Override // y4.e.a
        public e.a c(byte[] bArr) {
            this.f18696b = bArr;
            return this;
        }
    }

    @Override // y4.e
    public Iterable b() {
        return this.f18693a;
    }

    @Override // y4.e
    public byte[] c() {
        return this.f18694b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f18693a.equals(eVar.b())) {
                if (Arrays.equals(this.f18694b, eVar instanceof a ? ((a) eVar).f18694b : eVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18693a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18694b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f18693a + ", extras=" + Arrays.toString(this.f18694b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f18693a = iterable;
        this.f18694b = bArr;
    }
}
