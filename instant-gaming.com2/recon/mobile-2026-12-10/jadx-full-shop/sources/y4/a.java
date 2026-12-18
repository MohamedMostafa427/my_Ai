package y4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f18709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18710b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f18711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f18712b;

        b() {
        }

        @Override // y4.e.a
        public e a() {
            String str = "";
            if (this.f18711a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f18711a, this.f18712b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // y4.e.a
        public e.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f18711a = iterable;
            return this;
        }

        @Override // y4.e.a
        public e.a c(byte[] bArr) {
            this.f18712b = bArr;
            return this;
        }
    }

    @Override // y4.e
    public Iterable b() {
        return this.f18709a;
    }

    @Override // y4.e
    public byte[] c() {
        return this.f18710b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f18709a.equals(eVar.b())) {
                if (Arrays.equals(this.f18710b, eVar instanceof a ? ((a) eVar).f18710b : eVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18709a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18710b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f18709a + ", extras=" + Arrays.toString(this.f18710b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f18709a = iterable;
        this.f18710b = bArr;
    }
}
