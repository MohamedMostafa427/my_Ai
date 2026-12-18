package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.perf.util.Constants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        int i14 = i10;
        while (true) {
            i13 = (i11 & (-4)) + i10;
            if (i14 >= i13) {
                break;
            }
            int i15 = ((bArr[i14] & Constants.MAX_HOST_LENGTH) | ((bArr[i14 + 1] & Constants.MAX_HOST_LENGTH) << 8) | ((bArr[i14 + 2] & Constants.MAX_HOST_LENGTH) << 16) | (bArr[i14 + 3] << 24)) * (-862048943);
            int i16 = i12 ^ (((i15 >>> 17) | (i15 << 15)) * 461845907);
            i12 = (((i16 >>> 19) | (i16 << 13)) * 5) - 430675100;
            i14 += 4;
        }
        int i17 = i11 & 3;
        int i18 = 0;
        if (i17 == 1) {
            int i19 = ((bArr[i13] & Constants.MAX_HOST_LENGTH) | i18) * (-862048943);
            i12 ^= ((i19 >>> 17) | (i19 << 15)) * 461845907;
        } else {
            if (i17 != 2) {
                i18 = i17 == 3 ? (bArr[i13 + 2] & Constants.MAX_HOST_LENGTH) << 16 : 0;
            }
            i18 |= (bArr[i13 + 1] & Constants.MAX_HOST_LENGTH) << 8;
            int i110 = ((bArr[i13] & Constants.MAX_HOST_LENGTH) | i18) * (-862048943);
            i12 ^= ((i110 >>> 17) | (i110 << 15)) * 461845907;
        }
        int i20 = i12 ^ i11;
        int i21 = (i20 ^ (i20 >>> 16)) * (-2048144789);
        int i22 = (i21 ^ (i21 >>> 13)) * (-1028477387);
        return i22 ^ (i22 >>> 16);
    }
}
