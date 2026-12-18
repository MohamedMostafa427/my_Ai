package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f9072a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f9073a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p a() {
            return new i(this.f9073a);
        }

        @Override // com.google.android.datatransport.cct.internal.p.a
        public p.a b(o oVar) {
            this.f9073a = oVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.p
    public o b() {
        return this.f9072a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        o oVar = this.f9072a;
        o oVarB = ((p) obj).b();
        if (oVar == null) {
            return oVarB == null;
        }
        return oVar.equals(oVarB);
    }

    public int hashCode() {
        o oVar = this.f9072a;
        return (oVar == null ? 0 : oVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f9072a + "}";
    }

    private i(o oVar) {
        this.f9072a = oVar;
    }
}
