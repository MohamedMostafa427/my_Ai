package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
