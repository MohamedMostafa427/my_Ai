package x4;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f18194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f18195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f18199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f18201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f18202j;

    /* JADX INFO: renamed from: x4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class C0269b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f18205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f18206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f18207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f18208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f18209g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f18210h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f18211i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f18212j;

        C0269b() {
        }

        @Override // x4.i.a
        public i d() {
            String str = "";
            if (this.f18203a == null) {
                str = " transportName";
            }
            if (this.f18205c == null) {
                str = str + " encodedPayload";
            }
            if (this.f18206d == null) {
                str = str + " eventMillis";
            }
            if (this.f18207e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f18208f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f18203a, this.f18204b, this.f18205c, this.f18206d.longValue(), this.f18207e.longValue(), this.f18208f, this.f18209g, this.f18210h, this.f18211i, this.f18212j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.i.a
        protected Map e() {
            Map map = this.f18208f;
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
            this.f18208f = map;
            return this;
        }

        @Override // x4.i.a
        public i.a g(Integer num) {
            this.f18204b = num;
            return this;
        }

        @Override // x4.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f18205c = hVar;
            return this;
        }

        @Override // x4.i.a
        public i.a i(long j10) {
            this.f18206d = Long.valueOf(j10);
            return this;
        }

        @Override // x4.i.a
        public i.a j(byte[] bArr) {
            this.f18211i = bArr;
            return this;
        }

        @Override // x4.i.a
        public i.a k(byte[] bArr) {
            this.f18212j = bArr;
            return this;
        }

        @Override // x4.i.a
        public i.a l(Integer num) {
            this.f18209g = num;
            return this;
        }

        @Override // x4.i.a
        public i.a m(String str) {
            this.f18210h = str;
            return this;
        }

        @Override // x4.i.a
        public i.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18203a = str;
            return this;
        }

        @Override // x4.i.a
        public i.a o(long j10) {
            this.f18207e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // x4.i
    protected Map c() {
        return this.f18198f;
    }

    @Override // x4.i
    public Integer d() {
        return this.f18194b;
    }

    @Override // x4.i
    public h e() {
        return this.f18195c;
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
            if (this.f18193a.equals(iVar.n()) && ((num = this.f18194b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f18195c.equals(iVar.e()) && this.f18196d == iVar.f() && this.f18197e == iVar.o() && this.f18198f.equals(iVar.c()) && ((num2 = this.f18199g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f18200h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z10 = iVar instanceof b;
                if (Arrays.equals(this.f18201i, z10 ? ((b) iVar).f18201i : iVar.g())) {
                    if (Arrays.equals(this.f18202j, z10 ? ((b) iVar).f18202j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // x4.i
    public long f() {
        return this.f18196d;
    }

    @Override // x4.i
    public byte[] g() {
        return this.f18201i;
    }

    @Override // x4.i
    public byte[] h() {
        return this.f18202j;
    }

    public int hashCode() {
        int iHashCode = (this.f18193a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f18194b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f18195c.hashCode()) * 1000003;
        long j10 = this.f18196d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f18197e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f18198f.hashCode()) * 1000003;
        Integer num2 = this.f18199g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f18200h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f18201i)) * 1000003) ^ Arrays.hashCode(this.f18202j);
    }

    @Override // x4.i
    public Integer l() {
        return this.f18199g;
    }

    @Override // x4.i
    public String m() {
        return this.f18200h;
    }

    @Override // x4.i
    public String n() {
        return this.f18193a;
    }

    @Override // x4.i
    public long o() {
        return this.f18197e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f18193a + ", code=" + this.f18194b + ", encodedPayload=" + this.f18195c + ", eventMillis=" + this.f18196d + ", uptimeMillis=" + this.f18197e + ", autoMetadata=" + this.f18198f + ", productId=" + this.f18199g + ", pseudonymousId=" + this.f18200h + ", experimentIdsClear=" + Arrays.toString(this.f18201i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f18202j) + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f18193a = str;
        this.f18194b = num;
        this.f18195c = hVar;
        this.f18196d = j10;
        this.f18197e = j11;
        this.f18198f = map;
        this.f18199g = num2;
        this.f18200h = str2;
        this.f18201i = bArr;
        this.f18202j = bArr2;
    }
}
