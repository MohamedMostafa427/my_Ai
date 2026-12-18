package p7;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.util.Constants;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f16624a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f16625b = {new int[]{228, 48, 15, R.styleable.AppCompatTheme_textColorSearchUrl, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, ModuleDescriptor.MODULE_VERSION, 166, 223, 248, R.styleable.AppCompatTheme_viewInflaterClass, Constants.MAX_HOST_LENGTH, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 61}, new int[]{175, 138, 205, 12, 194, 168, 39, 245, 60, 97, R.styleable.AppCompatTheme_windowFixedHeightMajor}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, R.styleable.AppCompatTheme_windowActionModeOverlay, 138, 45, 18, 186, 83, ModuleDescriptor.MODULE_VERSION}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 153, 145, 253, 79, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, 205, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, 172, 254, R.styleable.AppCompatTheme_windowMinWidthMajor, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, R.styleable.AppCompatTheme_textAppearanceListItem, 174, 37, 151, 170, 53, 75, 34, 249, R.styleable.AppCompatTheme_windowFixedHeightMinor, 17, 138, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 213, 141, 136, R.styleable.AppCompatTheme_windowFixedHeightMajor, 151, 233, 168, 93, Constants.MAX_HOST_LENGTH}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowFixedHeightMajor, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, R.styleable.AppCompatTheme_switchStyle, 137, 95, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_tooltipFrameBackground, 44, 175, 184, 59, 25, 225, 98, 81, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, R.styleable.AppCompatTheme_textAppearanceListItemSmall, R.styleable.AppCompatTheme_windowFixedWidthMajor, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, R.styleable.AppCompatTheme_textAppearanceListItemSmall, 214, R.styleable.AppCompatTheme_textColorSearchUrl, 57, R.styleable.AppCompatTheme_windowFixedHeightMinor, 21, 1, 253, 57, 54, R.styleable.AppCompatTheme_switchStyle, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, R.styleable.AppCompatTheme_windowActionBar, 22, 238, 133, 238, 231, 205, 188, 237, 87, 191, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 16, 147, R.styleable.AppCompatTheme_windowActionBarOverlay, 23, 37, 90, 170, 205, 131, 88, R.styleable.AppCompatTheme_windowFixedHeightMajor, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, R.styleable.AppCompatTheme_windowActionBar, 203, 29, 232, 144, 238, 22, 150, 201, R.styleable.AppCompatTheme_windowActionBar, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, R.styleable.AppCompatTheme_windowActionBarOverlay, 202, 188, 201, 189, 143, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 196, 37, ModuleDescriptor.MODULE_VERSION, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 134, 230, 245, 63, 197, 190, 250, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, ModuleDescriptor.MODULE_VERSION, 221, 175, 64, R.styleable.AppCompatTheme_tooltipForegroundColor, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, 232, 7, 94, 166, 224, R.styleable.AppCompatTheme_windowMinWidthMajor, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, R.styleable.AppCompatTheme_windowFixedWidthMajor, 93, 213, 15, 160, 227, 236, 66, 139, 153, ModuleDescriptor.MODULE_VERSION, 202, 167, 179, 25, 220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 153, 132, 63, 96, R.styleable.AppCompatTheme_textAppearanceListItem, 82, 186}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f16626c = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f16627d = new int[Constants.MAX_HOST_LENGTH];

    static {
        int i10 = 1;
        for (int i11 = 0; i11 < 255; i11++) {
            f16627d[i11] = i10;
            f16626c[i10] = i11;
            i10 <<= 1;
            if (i10 >= 256) {
                i10 ^= 301;
            }
        }
    }

    private static String a(CharSequence charSequence, int i10) {
        return b(charSequence, 0, charSequence.length(), i10);
    }

    private static String b(CharSequence charSequence, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15 = 0;
        while (true) {
            int[] iArr = f16624a;
            if (i15 >= iArr.length) {
                i15 = -1;
                break;
            }
            if (iArr[i15] == i12) {
                break;
            }
            i15++;
        }
        if (i15 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i12)));
        }
        int[] iArr2 = f16625b[i15];
        char[] cArr = new char[i12];
        for (int i16 = 0; i16 < i12; i16++) {
            cArr[i16] = 0;
        }
        for (int i17 = i10; i17 < i10 + i11; i17++) {
            int i18 = i12 - 1;
            int iCharAt = cArr[i18] ^ charSequence.charAt(i17);
            while (i18 > 0) {
                if (iCharAt == 0 || (i14 = iArr2[i18]) == 0) {
                    cArr[i18] = cArr[i18 - 1];
                } else {
                    char c10 = cArr[i18 - 1];
                    int[] iArr3 = f16627d;
                    int[] iArr4 = f16626c;
                    cArr[i18] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i14]) % Constants.MAX_HOST_LENGTH] ^ c10);
                }
                i18--;
            }
            if (iCharAt == 0 || (i13 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f16627d;
                int[] iArr6 = f16626c;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i13]) % Constants.MAX_HOST_LENGTH];
            }
        }
        char[] cArr2 = new char[i12];
        for (int i19 = 0; i19 < i12; i19++) {
            cArr2[i19] = cArr[(i12 - i19) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String c(String str, k kVar) {
        if (str.length() != kVar.a()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(kVar.a() + kVar.c());
        sb.append(str);
        int iF = kVar.f();
        if (iF == 1) {
            sb.append(a(str, kVar.c()));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[iF];
            int[] iArr2 = new int[iF];
            int[] iArr3 = new int[iF];
            int i10 = 0;
            while (i10 < iF) {
                int i11 = i10 + 1;
                iArr[i10] = kVar.b(i11);
                iArr2[i10] = kVar.d(i11);
                iArr3[i10] = 0;
                if (i10 > 0) {
                    iArr3[i10] = iArr3[i10 - 1] + iArr[i10];
                }
                i10 = i11;
            }
            for (int i12 = 0; i12 < iF; i12++) {
                StringBuilder sb2 = new StringBuilder(iArr[i12]);
                for (int i13 = i12; i13 < kVar.a(); i13 += iF) {
                    sb2.append(str.charAt(i13));
                }
                String strA = a(sb2.toString(), iArr2[i12]);
                int i14 = i12;
                int i15 = 0;
                while (i14 < iArr2[i12] * iF) {
                    sb.setCharAt(kVar.a() + i14, strA.charAt(i15));
                    i14 += iF;
                    i15++;
                }
            }
        }
        return sb.toString();
    }
}
