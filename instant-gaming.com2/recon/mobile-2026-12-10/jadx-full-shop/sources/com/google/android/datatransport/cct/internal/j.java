package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class j extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f9075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComplianceData f9076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f9078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f9080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final NetworkConnectionInfo f9081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f9082i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ComplianceData f9085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f9086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f9087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f9088f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f9089g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private NetworkConnectionInfo f9090h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n f9091i;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q a() {
            String str = "";
            if (this.f9083a == null) {
                str = " eventTimeMs";
            }
            if (this.f9086d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f9089g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new j(this.f9083a.longValue(), this.f9084b, this.f9085c, this.f9086d.longValue(), this.f9087e, this.f9088f, this.f9089g.longValue(), this.f9090h, this.f9091i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a b(ComplianceData complianceData) {
            this.f9085c = complianceData;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a c(Integer num) {
            this.f9084b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a d(long j10) {
            this.f9083a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a e(long j10) {
            this.f9086d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a f(n nVar) {
            this.f9091i = nVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a g(NetworkConnectionInfo networkConnectionInfo) {
            this.f9090h = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        q.a h(byte[] bArr) {
            this.f9087e = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        q.a i(String str) {
            this.f9088f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.q.a
        public q.a j(long j10) {
            this.f9089g = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public ComplianceData b() {
        return this.f9076c;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public Integer c() {
        return this.f9075b;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long d() {
        return this.f9074a;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long e() {
        return this.f9077d;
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
            if (this.f9074a == qVar.d() && ((num = this.f9075b) != null ? num.equals(qVar.c()) : qVar.c() == null) && ((complianceData = this.f9076c) != null ? complianceData.equals(qVar.b()) : qVar.b() == null) && this.f9077d == qVar.e()) {
                if (Arrays.equals(this.f9078e, qVar instanceof j ? ((j) qVar).f9078e : qVar.h()) && ((str = this.f9079f) != null ? str.equals(qVar.i()) : qVar.i() == null) && this.f9080g == qVar.j() && ((networkConnectionInfo = this.f9081h) != null ? networkConnectionInfo.equals(qVar.g()) : qVar.g() == null) && ((nVar = this.f9082i) != null ? nVar.equals(qVar.f()) : qVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public n f() {
        return this.f9082i;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public NetworkConnectionInfo g() {
        return this.f9081h;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public byte[] h() {
        return this.f9078e;
    }

    public int hashCode() {
        long j10 = this.f9074a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f9075b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ComplianceData complianceData = this.f9076c;
        int iHashCode2 = complianceData == null ? 0 : complianceData.hashCode();
        long j11 = this.f9077d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f9078e)) * 1000003;
        String str = this.f9079f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j12 = this.f9080g;
        int i11 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f9081h;
        int iHashCode5 = (i11 ^ (networkConnectionInfo == null ? 0 : networkConnectionInfo.hashCode())) * 1000003;
        n nVar = this.f9082i;
        return iHashCode5 ^ (nVar != null ? nVar.hashCode() : 0);
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public String i() {
        return this.f9079f;
    }

    @Override // com.google.android.datatransport.cct.internal.q
    public long j() {
        return this.f9080g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f9074a + ", eventCode=" + this.f9075b + ", complianceData=" + this.f9076c + ", eventUptimeMs=" + this.f9077d + ", sourceExtension=" + Arrays.toString(this.f9078e) + ", sourceExtensionJsonProto3=" + this.f9079f + ", timezoneOffsetSeconds=" + this.f9080g + ", networkConnectionInfo=" + this.f9081h + ", experimentIds=" + this.f9082i + "}";
    }

    private j(long j10, Integer num, ComplianceData complianceData, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo, n nVar) {
        this.f9074a = j10;
        this.f9075b = num;
        this.f9076c = complianceData;
        this.f9077d = j11;
        this.f9078e = bArr;
        this.f9079f = str;
        this.f9080g = j12;
        this.f9081h = networkConnectionInfo;
        this.f9082i = nVar;
    }
}
