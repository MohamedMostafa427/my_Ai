package v7;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f17741a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f17742b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f17743c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, -1, -1}, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, -1, -1}, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_textColorAlertDialogListItem, -1, -1}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, -1, -1}, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay, -1, -1}, new int[]{6, 26, 50, 74, 98, R.styleable.AppCompatTheme_windowFixedWidthMajor, -1}, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowNoTitle, -1}, new int[]{6, 26, 52, 78, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 130, -1}, new int[]{6, 30, 56, 82, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 134, -1}, new int[]{6, 34, 60, 86, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 138, -1}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142, -1}, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay, 146, -1}, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowNoTitle, 150}, new int[]{6, 24, 50, 76, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, 128, 154}, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 132, 158}, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 136, 162}, new int[]{6, 26, 54, 82, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 138, 166}, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142, 170}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f17744d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(m7.a aVar, ErrorCorrectionLevel errorCorrectionLevel, u7.a aVar2, int i10, b bVar) throws WriterException {
        c(bVar);
        d(aVar2, bVar);
        l(errorCorrectionLevel, i10, bVar);
        s(aVar2, bVar);
        f(aVar, i10, bVar);
    }

    static int b(int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iN = n(i11);
        int iN2 = i10 << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i11 << (n(iN2) - iN);
        }
        return iN2;
    }

    static void c(b bVar) {
        bVar.a((byte) -1);
    }

    static void d(u7.a aVar, b bVar) throws WriterException {
        j(bVar);
        e(bVar);
        r(aVar, bVar);
        k(bVar);
    }

    private static void e(b bVar) throws WriterException {
        if (bVar.b(8, bVar.d() - 8) == 0) {
            throw new WriterException();
        }
        bVar.f(8, bVar.d() - 8, 1);
    }

    static void f(m7.a aVar, int i10, b bVar) throws WriterException {
        boolean zI;
        int iE = bVar.e() - 1;
        int iD = bVar.d() - 1;
        int i11 = 0;
        int i12 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < bVar.d()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = iE - i13;
                    if (o(bVar.b(i14, iD))) {
                        if (i11 < aVar.j()) {
                            zI = aVar.i(i11);
                            i11++;
                        } else {
                            zI = false;
                        }
                        if (i10 != -1 && d.f(i10, i14, iD)) {
                            zI = !zI;
                        }
                        bVar.g(i14, iD, zI);
                    }
                }
                iD += i12;
            }
            i12 = -i12;
            iD += i12;
            iE -= 2;
        }
        if (i11 == aVar.j()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i11 + '/' + aVar.j());
    }

    private static void g(int i10, int i11, b bVar) throws WriterException {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!o(bVar.b(i13, i11))) {
                throw new WriterException();
            }
            bVar.f(i13, i11, 0);
        }
    }

    private static void h(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f17742b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                bVar.f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void i(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f17741a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                bVar.f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void j(b bVar) throws WriterException {
        int length = f17741a[0].length;
        i(0, 0, bVar);
        i(bVar.e() - length, 0, bVar);
        i(0, bVar.e() - length, bVar);
        g(0, 7, bVar);
        g(bVar.e() - 8, 7, bVar);
        g(0, bVar.e() - 8, bVar);
        m(7, 0, bVar);
        m(bVar.d() - 8, 0, bVar);
        m(7, bVar.d() - 7, bVar);
    }

    private static void k(b bVar) {
        int i10 = 8;
        while (i10 < bVar.e() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (o(bVar.b(i10, 6))) {
                bVar.f(i10, 6, i12);
            }
            if (o(bVar.b(6, i10))) {
                bVar.f(6, i10, i12);
            }
            i10 = i11;
        }
    }

    static void l(ErrorCorrectionLevel errorCorrectionLevel, int i10, b bVar) throws WriterException {
        m7.a aVar = new m7.a();
        p(errorCorrectionLevel, i10, aVar);
        for (int i11 = 0; i11 < aVar.j(); i11++) {
            boolean zI = aVar.i((aVar.j() - 1) - i11);
            int[] iArr = f17744d[i11];
            bVar.g(iArr[0], iArr[1], zI);
            if (i11 < 8) {
                bVar.g((bVar.e() - i11) - 1, 8, zI);
            } else {
                bVar.g(8, (bVar.d() - 7) + (i11 - 8), zI);
            }
        }
    }

    private static void m(int i10, int i11, b bVar) throws WriterException {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!o(bVar.b(i10, i13))) {
                throw new WriterException();
            }
            bVar.f(i10, i13, 0);
        }
    }

    static int n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    private static boolean o(int i10) {
        return i10 == -1;
    }

    static void p(ErrorCorrectionLevel errorCorrectionLevel, int i10, m7.a aVar) throws WriterException {
        if (!f.b(i10)) {
            throw new WriterException("Invalid mask pattern");
        }
        int iA = (errorCorrectionLevel.a() << 3) | i10;
        aVar.f(iA, 5);
        aVar.f(b(iA, 1335), 10);
        m7.a aVar2 = new m7.a();
        aVar2.f(21522, 15);
        aVar.n(aVar2);
        if (aVar.j() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.j());
    }

    static void q(u7.a aVar, m7.a aVar2) throws WriterException {
        aVar2.f(aVar.f(), 6);
        aVar2.f(b(aVar.f(), 7973), 12);
        if (aVar2.j() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar2.j());
    }

    private static void r(u7.a aVar, b bVar) {
        if (aVar.f() < 2) {
            return;
        }
        int[] iArr = f17743c[aVar.f() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && o(bVar.b(i11, i10))) {
                        h(i11 - 2, i10 - 2, bVar);
                    }
                }
            }
        }
    }

    static void s(u7.a aVar, b bVar) throws WriterException {
        if (aVar.f() < 7) {
            return;
        }
        m7.a aVar2 = new m7.a();
        q(aVar, aVar2);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean zI = aVar2.i(i10);
                i10--;
                bVar.g(i11, (bVar.d() - 11) + i12, zI);
                bVar.g((bVar.d() - 11) + i12, i11, zI);
            }
        }
    }
}
