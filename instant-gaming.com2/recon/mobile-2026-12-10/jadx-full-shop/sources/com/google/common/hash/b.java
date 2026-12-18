package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class b implements e {
    b() {
    }

    @Override // com.google.common.hash.e
    public e a(byte[] bArr) {
        return d(bArr, 0, bArr.length);
    }

    public abstract e d(byte[] bArr, int i10, int i11);
}
