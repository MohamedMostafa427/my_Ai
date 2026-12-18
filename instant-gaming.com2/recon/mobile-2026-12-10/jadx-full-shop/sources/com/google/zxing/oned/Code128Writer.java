package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Map;
import m7.b;
import q7.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class Code128Writer extends l {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int f(CharSequence charSequence, int i10, int i11) {
        CType cTypeG;
        CType cTypeG2;
        char cCharAt;
        CType cTypeG3 = g(charSequence, i10);
        CType cType = CType.ONE_DIGIT;
        if (cTypeG3 == cType) {
            return 100;
        }
        CType cType2 = CType.UNCODABLE;
        if (cTypeG3 == cType2) {
            if (i10 >= charSequence.length() || ((cCharAt = charSequence.charAt(i10)) >= ' ' && (i11 != 101 || cCharAt >= '`'))) {
                return 100;
            }
            return R.styleable.AppCompatTheme_switchStyle;
        }
        if (i11 == 99) {
            return 99;
        }
        if (i11 != 100) {
            if (cTypeG3 == CType.FNC_1) {
                cTypeG3 = g(charSequence, i10 + 1);
            }
            return cTypeG3 == CType.TWO_DIGITS ? 99 : 100;
        }
        CType cType3 = CType.FNC_1;
        if (cTypeG3 == cType3 || (cTypeG = g(charSequence, i10 + 2)) == cType2 || cTypeG == cType) {
            return 100;
        }
        if (cTypeG == cType3) {
            return g(charSequence, i10 + 3) == CType.TWO_DIGITS ? 99 : 100;
        }
        int i12 = i10 + 4;
        while (true) {
            cTypeG2 = g(charSequence, i12);
            if (cTypeG2 != CType.TWO_DIGITS) {
                break;
            }
            i12 += 2;
        }
        return cTypeG2 == CType.ONE_DIGIT ? 100 : 99;
    }

    private static CType g(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        if (i10 >= length) {
            return CType.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt == 241) {
            return CType.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return CType.UNCODABLE;
        }
        int i11 = i10 + 1;
        if (i11 >= length) {
            return CType.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i11);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? CType.ONE_DIGIT : CType.TWO_DIGITS;
    }

    @Override // q7.l, com.google.zxing.c
    public b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map map) {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // q7.l
    public boolean[] c(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iB = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
                    break;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int i15 = R.styleable.AppCompatTheme_textAppearanceListItem;
            if (i11 >= length) {
                int i16 = i12 % R.styleable.AppCompatTheme_textAppearanceListItem;
                int[][] iArr = a.f12884a;
                arrayList.add(iArr[i16]);
                arrayList.add(iArr[106]);
                int size = arrayList.size();
                int i17 = 0;
                int i18 = 0;
                while (i18 < size) {
                    Object obj = arrayList.get(i18);
                    i18++;
                    for (int i19 : (int[]) obj) {
                        i17 += i19;
                    }
                }
                boolean[] zArr = new boolean[i17];
                int size2 = arrayList.size();
                int i20 = 0;
                while (i20 < size2) {
                    Object obj2 = arrayList.get(i20);
                    i20++;
                    iB += l.b(zArr, iB, (int[]) obj2, true);
                }
                return zArr;
            }
            int iF = f(str, i11, i13);
            int iCharAt = 100;
            if (iF == i13) {
                switch (str.charAt(i11)) {
                    case 241:
                        iCharAt = R.styleable.AppCompatTheme_textAppearanceLargePopupMenu;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i13 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i13 == 100) {
                            iCharAt = str.charAt(i11) - ' ';
                        } else if (i13 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i11, i11 + 2));
                            i11++;
                        } else {
                            char cCharAt2 = str.charAt(i11);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + '@';
                            }
                        }
                        break;
                }
                i11++;
            } else {
                if (i13 != 0) {
                    i15 = iF;
                } else if (iF == 100) {
                    i15 = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
                } else if (iF != 101) {
                    i15 = R.styleable.AppCompatTheme_textAppearanceListItemSmall;
                }
                iCharAt = i15;
                i13 = iF;
            }
            arrayList.add(a.f12884a[iCharAt]);
            i12 += iCharAt * i14;
            if (i11 != 0) {
                i14++;
            }
        }
    }
}
