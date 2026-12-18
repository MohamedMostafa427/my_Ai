package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f9056a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f9057a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.o.a
        public o a() {
            return new h(this.f9057a);
        }

        @Override // com.google.android.datatransport.cct.internal.o.a
        public o.a b(Integer num) {
            this.f9057a = num;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.o
    public Integer b() {
        return this.f9056a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        Integer num = this.f9056a;
        Integer numB = ((o) obj).b();
        if (num == null) {
            return numB == null;
        }
        return num.equals(numB);
    }

    public int hashCode() {
        Integer num = this.f9056a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f9056a + "}";
    }

    private h(Integer num) {
        this.f9056a = num;
    }
}
