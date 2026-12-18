package q7;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends o {
    @Override // q7.l, com.google.zxing.c
    public m7.b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map map) {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // q7.l
    public boolean[] c(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + n.b(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
            try {
                if (!n.a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        int i10 = g.f17019f[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iB = l.b(zArr, 0, n.f17024a, true);
        for (int i11 = 1; i11 <= 6; i11++) {
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                iDigit += 10;
            }
            iB += l.b(zArr, iB, n.f17028e[iDigit], false);
        }
        int iB2 = iB + l.b(zArr, iB, n.f17025b, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            iB2 += l.b(zArr, iB2, n.f17027d[Character.digit(str.charAt(i12), 10)], true);
        }
        l.b(zArr, iB2, n.f17024a, true);
        return zArr;
    }
}
