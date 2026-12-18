package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClientInfo f9080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f9081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f9083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final QosTier f9084g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ClientInfo f9087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f9088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f9089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f9090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private QosTier f9091g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r a() {
            String str = "";
            if (this.f9085a == null) {
                str = " requestTimeMs";
            }
            if (this.f9086b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new k(this.f9085a.longValue(), this.f9086b.longValue(), this.f9087c, this.f9088d, this.f9089e, this.f9090f, this.f9091g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a b(ClientInfo clientInfo) {
            this.f9087c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a c(List list) {
            this.f9090f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        r.a d(Integer num) {
            this.f9088d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        r.a e(String str) {
            this.f9089e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a f(QosTier qosTier) {
            this.f9091g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a g(long j10) {
            this.f9085a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a h(long j10) {
            this.f9086b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public ClientInfo b() {
        return this.f9080c;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public List c() {
        return this.f9083f;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public Integer d() {
        return this.f9081d;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public String e() {
        return this.f9082e;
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
            if (this.f9078a == rVar.g() && this.f9079b == rVar.h() && ((clientInfo = this.f9080c) != null ? clientInfo.equals(rVar.b()) : rVar.b() == null) && ((num = this.f9081d) != null ? num.equals(rVar.d()) : rVar.d() == null) && ((str = this.f9082e) != null ? str.equals(rVar.e()) : rVar.e() == null) && ((list = this.f9083f) != null ? list.equals(rVar.c()) : rVar.c() == null) && ((qosTier = this.f9084g) != null ? qosTier.equals(rVar.f()) : rVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public QosTier f() {
        return this.f9084g;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public long g() {
        return this.f9078a;
    }

    @Override // com.google.android.datatransport.cct.internal.r
    public long h() {
        return this.f9079b;
    }

    public int hashCode() {
        long j10 = this.f9078a;
        long j11 = this.f9079b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f9080c;
        int iHashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.f9081d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f9082e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f9083f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f9084g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f9078a + ", requestUptimeMs=" + this.f9079b + ", clientInfo=" + this.f9080c + ", logSource=" + this.f9081d + ", logSourceName=" + this.f9082e + ", logEvents=" + this.f9083f + ", qosTier=" + this.f9084g + "}";
    }

    private k(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f9078a = j10;
        this.f9079b = j11;
        this.f9080c = clientInfo;
        this.f9081d = num;
        this.f9082e = str;
        this.f9083f = list;
        this.f9084g = qosTier;
    }
}
