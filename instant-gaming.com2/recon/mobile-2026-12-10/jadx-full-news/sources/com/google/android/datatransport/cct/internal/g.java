package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9053b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f9054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f9055b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n a() {
            return new g(this.f9054a, this.f9055b);
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n.a b(byte[] bArr) {
            this.f9054a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n.a c(byte[] bArr) {
            this.f9055b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.n
    public byte[] b() {
        return this.f9052a;
    }

    @Override // com.google.android.datatransport.cct.internal.n
    public byte[] c() {
        return this.f9053b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            boolean z10 = nVar instanceof g;
            if (Arrays.equals(this.f9052a, z10 ? ((g) nVar).f9052a : nVar.b())) {
                if (Arrays.equals(this.f9053b, z10 ? ((g) nVar).f9053b : nVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f9052a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9053b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f9052a) + ", encryptedBlob=" + Arrays.toString(this.f9053b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f9052a = bArr;
        this.f9053b = bArr2;
    }
}
