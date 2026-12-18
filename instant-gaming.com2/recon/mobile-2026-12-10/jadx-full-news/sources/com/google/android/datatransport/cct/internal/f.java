package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class f extends ComplianceData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComplianceData.ProductIdOrigin f9049b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends ComplianceData.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f9050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ComplianceData.ProductIdOrigin f9051b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.a
        public ComplianceData a() {
            return new f(this.f9050a, this.f9051b);
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.a
        public ComplianceData.a b(p pVar) {
            this.f9050a = pVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.a
        public ComplianceData.a c(ComplianceData.ProductIdOrigin productIdOrigin) {
            this.f9051b = productIdOrigin;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public p b() {
        return this.f9048a;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public ComplianceData.ProductIdOrigin c() {
        return this.f9049b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComplianceData) {
            ComplianceData complianceData = (ComplianceData) obj;
            p pVar = this.f9048a;
            if (pVar != null ? pVar.equals(complianceData.b()) : complianceData.b() == null) {
                ComplianceData.ProductIdOrigin productIdOrigin = this.f9049b;
                if (productIdOrigin != null ? productIdOrigin.equals(complianceData.c()) : complianceData.c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        p pVar = this.f9048a;
        int iHashCode = ((pVar == null ? 0 : pVar.hashCode()) ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin productIdOrigin = this.f9049b;
        return iHashCode ^ (productIdOrigin != null ? productIdOrigin.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f9048a + ", productIdOrigin=" + this.f9049b + "}";
    }

    private f(p pVar, ComplianceData.ProductIdOrigin productIdOrigin) {
        this.f9048a = pVar;
        this.f9049b = productIdOrigin;
    }
}
