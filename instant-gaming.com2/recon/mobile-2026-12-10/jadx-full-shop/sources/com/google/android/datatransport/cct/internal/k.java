package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientInfo f9094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f9095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f9097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final QosTier f9098g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ClientInfo f9101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f9102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f9103e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f9104f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private QosTier f9105g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r a() {
            String str = "";
            if (this.f9099a == null) {
                str = " requestTimeMs";
            }
            if (this.f9100b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new k(this.f9099a.longValue(), this.f9100b.longValue(), this.f9101c, this.f9102d, this.f9103e, this.f9104f, this.f9105g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a b(ClientInfo clientInfo) {
            this.f9101c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a c(List list) {
            this.f9104f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        r.a d(Integer num) {
            this.f9102d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        r.a e(String str) {
            this.f9103e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a f(QosTier qosTier) {
            this.f9105g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a g(long j10) {
            this.f9099a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a h(long j10) {
            this.f9100b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public ClientInfo b() {
        return this.f9094c;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public List c() {
        return this.f9097f;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public Integer d() {
        return this.f9095d;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public String e() {
        return this.f9096e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List list;
        QosTier qosTier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f9092a == rVar.g() && this.f9093b == rVar.h() && ((clientInfo = this.f9094c) != null ? clientInfo.equals(rVar.b()) : rVar.b() == null) && ((num = this.f9095d) != null ? num.equals(rVar.d()) : rVar.d() == null) && ((str = this.f9096e) != null ? str.equals(rVar.e()) : rVar.e() == null) && ((list = this.f9097f) != null ? list.equals(rVar.c()) : rVar.c() == null) && ((qosTier = this.f9098g) != null ? qosTier.equals(rVar.f()) : rVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public QosTier f() {
        return this.f9098g;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public long g() {
        return this.f9092a;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public long h() {
        return this.f9093b;
    }

    public int hashCode() {
        long j10 = this.f9092a;
        long j11 = this.f9093b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f9094c;
        int iHashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f9095d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f9096e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f9097f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f9098g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f9092a + ", requestUptimeMs=" + this.f9093b + ", clientInfo=" + this.f9094c + ", logSource=" + this.f9095d + ", logSourceName=" + this.f9096e + ", logEvents=" + this.f9097f + ", qosTier=" + this.f9098g + "}";
    }

    private k(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f9092a = j10;
        this.f9093b = j11;
        this.f9094c = clientInfo;
        this.f9095d = num;
        this.f9096e = str;
        this.f9097f = list;
        this.f9098g = qosTier;
    }
}
