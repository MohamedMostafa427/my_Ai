package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
