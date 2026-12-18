package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f9058a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f9059a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p a() {
            return new i(this.f9059a);
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p.a b(o oVar) {
            this.f9059a = oVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.p
    public o b() {
        return this.f9058a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        o oVar = this.f9058a;
        o oVarB = ((p) obj).b();
        if (oVar == null) {
            return oVarB == null;
        }
        return oVar.equals(oVarB);
    }

    public int hashCode() {
        o oVar = this.f9058a;
        return (oVar == null ? 0 : oVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f9058a + "}";
    }

    private i(o oVar) {
        this.f9058a = oVar;
    }
}
