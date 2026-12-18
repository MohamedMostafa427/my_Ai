package x4;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f18210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f18211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f18215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f18217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f18218j;

    /* JADX INFO: renamed from: x4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class C0270b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f18221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f18222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f18223e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f18224f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f18225g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f18226h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f18227i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f18228j;

        C0270b() {
        }

        @Override // x4.i.a
        public i d() {
            String str = "";
            if (this.f18219a == null) {
                str = " transportName";
            }
            if (this.f18221c == null) {
                str = str + " encodedPayload";
            }
            if (this.f18222d == null) {
                str = str + " eventMillis";
            }
            if (this.f18223e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f18224f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f18219a, this.f18220b, this.f18221c, this.f18222d.longValue(), this.f18223e.longValue(), this.f18224f, this.f18225g, this.f18226h, this.f18227i, this.f18228j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.i.a
        protected Map e() {
            Map map = this.f18224f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // x4.i.a
        protected i.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f18224f = map;
            return this;
        }

        @Override // x4.i.a
        public i.a g(Integer num) {
            this.f18220b = num;
            return this;
        }

        @Override // x4.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f18221c = hVar;
            return this;
        }

        @Override // x4.i.a
        public i.a i(long j10) {
            this.f18222d = Long.valueOf(j10);
            return this;
        }

        @Override // x4.i.a
        public i.a j(byte[] bArr) {
            this.f18227i = bArr;
            return this;
        }

        @Override // x4.i.a
        public i.a k(byte[] bArr) {
            this.f18228j = bArr;
            return this;
        }

        @Override // x4.i.a
        public i.a l(Integer num) {
            this.f18225g = num;
            return this;
        }

        @Override // x4.i.a
        public i.a m(String str) {
            this.f18226h = str;
            return this;
        }

        @Override // x4.i.a
        public i.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18219a = str;
            return this;
        }

        @Override // x4.i.a
        public i.a o(long j10) {
            this.f18223e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // x4.i
    protected Map c() {
        return this.f18214f;
    }

    @Override // x4.i
    public Integer d() {
        return this.f18210b;
    }

    @Override // x4.i
    public h e() {
        return this.f18211c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f18209a.equals(iVar.n()) && ((num = this.f18210b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f18211c.equals(iVar.e()) && this.f18212d == iVar.f() && this.f18213e == iVar.o() && this.f18214f.equals(iVar.c()) && ((num2 = this.f18215g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f18216h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z10 = iVar instanceof b;
                if (Arrays.equals(this.f18217i, z10 ? ((b) iVar).f18217i : iVar.g())) {
                    if (Arrays.equals(this.f18218j, z10 ? ((b) iVar).f18218j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // x4.i
    public long f() {
        return this.f18212d;
    }

    @Override // x4.i
    public byte[] g() {
        return this.f18217i;
    }

    @Override // x4.i
    public byte[] h() {
        return this.f18218j;
    }

    public int hashCode() {
        int iHashCode = (this.f18209a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f18210b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f18211c.hashCode()) * 1000003;
        long j10 = this.f18212d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f18213e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f18214f.hashCode()) * 1000003;
        Integer num2 = this.f18215g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f18216h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f18217i)) * 1000003) ^ Arrays.hashCode(this.f18218j);
    }

    @Override // x4.i
    public Integer l() {
        return this.f18215g;
    }

    @Override // x4.i
    public String m() {
        return this.f18216h;
    }

    @Override // x4.i
    public String n() {
        return this.f18209a;
    }

    @Override // x4.i
    public long o() {
        return this.f18213e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f18209a + ", code=" + this.f18210b + ", encodedPayload=" + this.f18211c + ", eventMillis=" + this.f18212d + ", uptimeMillis=" + this.f18213e + ", autoMetadata=" + this.f18214f + ", productId=" + this.f18215g + ", pseudonymousId=" + this.f18216h + ", experimentIdsClear=" + Arrays.toString(this.f18217i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f18218j) + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f18209a = str;
        this.f18210b = num;
        this.f18211c = hVar;
        this.f18212d = j10;
        this.f18213e = j11;
        this.f18214f = map;
        this.f18215g = num2;
        this.f18216h = str2;
        this.f18217i = bArr;
        this.f18218j = bArr2;
    }
}
