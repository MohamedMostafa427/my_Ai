package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class j extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f9061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComplianceData f9062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f9064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f9066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final NetworkConnectionInfo f9067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f9068i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ComplianceData f9071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f9072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f9073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f9074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f9075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private NetworkConnectionInfo f9076h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n f9077i;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q a() {
            String str = "";
            if (this.f9069a == null) {
                str = " eventTimeMs";
            }
            if (this.f9072d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f9075g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new j(this.f9069a.longValue(), this.f9070b, this.f9071c, this.f9072d.longValue(), this.f9073e, this.f9074f, this.f9075g.longValue(), this.f9076h, this.f9077i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a b(ComplianceData complianceData) {
            this.f9071c = complianceData;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a c(Integer num) {
            this.f9070b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a d(long j10) {
            this.f9069a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a e(long j10) {
            this.f9072d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a f(n nVar) {
            this.f9077i = nVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a g(NetworkConnectionInfo networkConnectionInfo) {
            this.f9076h = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        q.a h(byte[] bArr) {
            this.f9073e = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        q.a i(String str) {
            this.f9074f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a j(long j10) {
            this.f9075g = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public ComplianceData b() {
        return this.f9062c;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public Integer c() {
        return this.f9061b;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long d() {
        return this.f9060a;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long e() {
        return this.f9063d;
    }

    public boolean equals(Object obj) {
        Integer num;
        ComplianceData complianceData;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        n nVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f9060a == qVar.d() && ((num = this.f9061b) != null ? num.equals(qVar.c()) : qVar.c() == null) && ((complianceData = this.f9062c) != null ? complianceData.equals(qVar.b()) : qVar.b() == null) && this.f9063d == qVar.e()) {
                if (Arrays.equals(this.f9064e, qVar instanceof j ? ((j) qVar).f9064e : qVar.h()) && ((str = this.f9065f) != null ? str.equals(qVar.i()) : qVar.i() == null) && this.f9066g == qVar.j() && ((networkConnectionInfo = this.f9067h) != null ? networkConnectionInfo.equals(qVar.g()) : qVar.g() == null) && ((nVar = this.f9068i) != null ? nVar.equals(qVar.f()) : qVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public n f() {
        return this.f9068i;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public NetworkConnectionInfo g() {
        return this.f9067h;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public byte[] h() {
        return this.f9064e;
    }

    public int hashCode() {
        long j10 = this.f9060a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f9061b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f9062c;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j11 = this.f9063d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f9064e)) * 1000003;
        String str = this.f9065f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j12 = this.f9066g;
        int i11 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f9067h;
        int iHashCode5 = (i11 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        n nVar = this.f9068i;
        return iHashCode5 ^ (nVar != null ? nVar.hashCode() : 0);
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public String i() {
        return this.f9065f;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long j() {
        return this.f9066g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f9060a + ", eventCode=" + this.f9061b + ", complianceData=" + this.f9062c + ", eventUptimeMs=" + this.f9063d + ", sourceExtension=" + Arrays.toString(this.f9064e) + ", sourceExtensionJsonProto3=" + this.f9065f + ", timezoneOffsetSeconds=" + this.f9066g + ", networkConnectionInfo=" + this.f9067h + ", experimentIds=" + this.f9068i + "}";
    }

    private j(long j10, Integer num, ComplianceData complianceData, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo, n nVar) {
        this.f9060a = j10;
        this.f9061b = num;
        this.f9062c = complianceData;
        this.f9063d = j11;
        this.f9064e = bArr;
        this.f9065f = str;
        this.f9066g = j12;
        this.f9067h = networkConnectionInfo;
        this.f9068i = nVar;
    }
}
