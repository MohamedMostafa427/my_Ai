package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class a1 {
    static int a(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    static long b(byte[] bArr, int i10) {
        int i11 = i10 + 2;
        return ((long) ((a(bArr, i11) << 16) | a(bArr, i10))) & 4294967295L;
    }
}
