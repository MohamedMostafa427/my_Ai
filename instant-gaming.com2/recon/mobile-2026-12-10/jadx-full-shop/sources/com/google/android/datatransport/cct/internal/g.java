package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9067b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f9068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f9069b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n a() {
            return new g(this.f9068a, this.f9069b);
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n.a b(byte[] bArr) {
            this.f9068a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.n.a
        public n.a c(byte[] bArr) {
            this.f9069b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.n
    public byte[] b() {
        return this.f9066a;
    }

    @Override // com.google.android.datatransport.cct.internal.n
    public byte[] c() {
        return this.f9067b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            boolean z10 = nVar instanceof g;
            if (Arrays.equals(this.f9066a, z10 ? ((g) nVar).f9066a : nVar.b())) {
                if (Arrays.equals(this.f9067b, z10 ? ((g) nVar).f9067b : nVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f9066a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9067b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f9066a) + ", encryptedBlob=" + Arrays.toString(this.f9067b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f9066a = bArr;
        this.f9067b = bArr2;
    }
}
