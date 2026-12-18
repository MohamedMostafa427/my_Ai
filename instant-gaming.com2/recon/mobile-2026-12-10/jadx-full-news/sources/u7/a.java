package u7;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.karumi.dexter.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f17651e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a[] f17652f = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f17654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f17655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17656d;

    /* JADX INFO: renamed from: u7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0254a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17658b;

        C0254a(int i10, int i11) {
            this.f17657a = i10;
            this.f17658b = i11;
        }

        public int a() {
            return this.f17657a;
        }

        public int b() {
            return this.f17658b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0254a[] f17660b;

        b(int i10, C0254a... c0254aArr) {
            this.f17659a = i10;
            this.f17660b = c0254aArr;
        }

        public C0254a[] a() {
            return this.f17660b;
        }

        public int b() {
            return this.f17659a;
        }

        public int c() {
            int iA = 0;
            for (C0254a c0254a : this.f17660b) {
                iA += c0254a.a();
            }
            return iA;
        }

        public int d() {
            return this.f17659a * c();
        }
    }

    private a(int i10, int[] iArr, b... bVarArr) {
        this.f17653a = i10;
        this.f17654b = iArr;
        this.f17655c = bVarArr;
        int iB = bVarArr[0].b();
        int iA = 0;
        for (C0254a c0254a : bVarArr[0].a()) {
            iA += c0254a.a() * (c0254a.b() + iB);
        }
        this.f17656d = iA;
    }

    private static a[] a() {
        return new a[]{new a(1, new int[0], new b(7, new C0254a(1, 19)), new b(10, new C0254a(1, 16)), new b(13, new C0254a(1, 13)), new b(17, new C0254a(1, 9))), new a(2, new int[]{6, 18}, new b(10, new C0254a(1, 34)), new b(16, new C0254a(1, 28)), new b(22, new C0254a(1, 22)), new b(28, new C0254a(1, 16))), new a(3, new int[]{6, 22}, new b(15, new C0254a(1, 55)), new b(26, new C0254a(1, 44)), new b(18, new C0254a(2, 17)), new b(22, new C0254a(2, 13))), new a(4, new int[]{6, 26}, new b(20, new C0254a(1, 80)), new b(18, new C0254a(2, 32)), new b(26, new C0254a(2, 24)), new b(16, new C0254a(4, 9))), new a(5, new int[]{6, 30}, new b(26, new C0254a(1, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle)), new b(24, new C0254a(2, 43)), new b(18, new C0254a(2, 15), new C0254a(2, 16)), new b(22, new C0254a(2, 11), new C0254a(2, 12))), new a(6, new int[]{6, 34}, new b(18, new C0254a(2, 68)), new b(16, new C0254a(4, 27)), new b(24, new C0254a(4, 19)), new b(28, new C0254a(4, 15))), new a(7, new int[]{6, 22, 38}, new b(20, new C0254a(2, 78)), new b(18, new C0254a(4, 31)), new b(18, new C0254a(2, 14), new C0254a(4, 15)), new b(26, new C0254a(4, 13), new C0254a(1, 14))), new a(8, new int[]{6, 24, 42}, new b(24, new C0254a(2, 97)), new b(22, new C0254a(2, 38), new C0254a(2, 39)), new b(22, new C0254a(4, 18), new C0254a(2, 19)), new b(26, new C0254a(4, 14), new C0254a(2, 15))), new a(9, new int[]{6, 26, 46}, new b(30, new C0254a(2, R.styleable.AppCompatTheme_viewInflaterClass)), new b(22, new C0254a(3, 36), new C0254a(2, 37)), new b(20, new C0254a(4, 16), new C0254a(4, 17)), new b(24, new C0254a(4, 12), new C0254a(4, 13))), new a(10, new int[]{6, 28, 50}, new b(18, new C0254a(2, 68), new C0254a(2, 69)), new b(26, new C0254a(4, 43), new C0254a(1, 44)), new b(24, new C0254a(6, 19), new C0254a(2, 20)), new b(28, new C0254a(6, 15), new C0254a(2, 16))), new a(11, new int[]{6, 30, 54}, new b(20, new C0254a(4, 81)), new b(30, new C0254a(1, 50), new C0254a(4, 51)), new b(28, new C0254a(4, 22), new C0254a(4, 23)), new b(24, new C0254a(3, 12), new C0254a(8, 13))), new a(12, new int[]{6, 32, 58}, new b(24, new C0254a(2, 92), new C0254a(2, 93)), new b(22, new C0254a(6, 36), new C0254a(2, 37)), new b(26, new C0254a(4, 20), new C0254a(6, 21)), new b(28, new C0254a(7, 14), new C0254a(4, 15))), new a(13, new int[]{6, 34, 62}, new b(26, new C0254a(4, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle)), new b(22, new C0254a(8, 37), new C0254a(1, 38)), new b(24, new C0254a(8, 20), new C0254a(4, 21)), new b(22, new C0254a(12, 11), new C0254a(4, 12))), new a(14, new int[]{6, 26, 46, 66}, new b(30, new C0254a(3, R.styleable.AppCompatTheme_tooltipFrameBackground), new C0254a(1, R.styleable.AppCompatTheme_viewInflaterClass)), new b(24, new C0254a(4, 40), new C0254a(5, 41)), new b(20, new C0254a(11, 16), new C0254a(5, 17)), new b(24, new C0254a(11, 12), new C0254a(5, 13))), new a(15, new int[]{6, 26, 48, 70}, new b(22, new C0254a(5, 87), new C0254a(1, 88)), new b(24, new C0254a(5, 41), new C0254a(5, 42)), new b(30, new C0254a(5, 24), new C0254a(7, 25)), new b(24, new C0254a(11, 12), new C0254a(7, 13))), new a(16, new int[]{6, 26, 50, 74}, new b(24, new C0254a(5, 98), new C0254a(1, 99)), new b(28, new C0254a(7, 45), new C0254a(3, 46)), new b(24, new C0254a(15, 19), new C0254a(2, 20)), new b(30, new C0254a(3, 15), new C0254a(13, 16))), new a(17, new int[]{6, 30, 54, 78}, new b(28, new C0254a(1, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle), new C0254a(5, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle)), new b(28, new C0254a(10, 46), new C0254a(1, 47)), new b(28, new C0254a(1, 22), new C0254a(15, 23)), new b(28, new C0254a(2, 14), new C0254a(17, 15))), new a(18, new int[]{6, 30, 56, 82}, new b(30, new C0254a(5, R.styleable.AppCompatTheme_windowFixedHeightMajor), new C0254a(1, R.styleable.AppCompatTheme_windowFixedHeightMinor)), new b(26, new C0254a(9, 43), new C0254a(4, 44)), new b(28, new C0254a(17, 22), new C0254a(1, 23)), new b(28, new C0254a(2, 14), new C0254a(19, 15))), new a(19, new int[]{6, 30, 58, 86}, new b(28, new C0254a(3, R.styleable.AppCompatTheme_toolbarStyle), new C0254a(4, R.styleable.AppCompatTheme_tooltipForegroundColor)), new b(26, new C0254a(3, 44), new C0254a(11, 45)), new b(26, new C0254a(17, 21), new C0254a(4, 22)), new b(26, new C0254a(9, 13), new C0254a(16, 14))), new a(20, new int[]{6, 34, 62, 90}, new b(28, new C0254a(3, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle), new C0254a(5, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle)), new b(26, new C0254a(3, 41), new C0254a(13, 42)), new b(30, new C0254a(15, 24), new C0254a(5, 25)), new b(28, new C0254a(15, 15), new C0254a(10, 16))), new a(21, new int[]{6, 28, 50, 72, 94}, new b(28, new C0254a(4, R.styleable.AppCompatTheme_viewInflaterClass), new C0254a(4, R.styleable.AppCompatTheme_windowActionBar)), new b(26, new C0254a(17, 42)), new b(28, new C0254a(17, 22), new C0254a(6, 23)), new b(30, new C0254a(19, 16), new C0254a(6, 17))), new a(22, new int[]{6, 26, 50, 74, 98}, new b(28, new C0254a(2, R.styleable.AppCompatTheme_textColorSearchUrl), new C0254a(7, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle)), new b(28, new C0254a(17, 46)), new b(30, new C0254a(7, 24), new C0254a(16, 25)), new b(24, new C0254a(34, 13))), new a(23, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu}, new b(30, new C0254a(4, R.styleable.AppCompatTheme_windowFixedHeightMinor), new C0254a(5, R.styleable.AppCompatTheme_windowFixedWidthMajor)), new b(28, new C0254a(4, 47), new C0254a(14, 48)), new b(30, new C0254a(11, 24), new C0254a(14, 25)), new b(30, new C0254a(16, 15), new C0254a(14, 16))), new a(24, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader}, new b(30, new C0254a(6, R.styleable.AppCompatTheme_windowActionBar), new C0254a(4, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new C0254a(6, 45), new C0254a(14, 46)), new b(30, new C0254a(11, 24), new C0254a(16, 25)), new b(30, new C0254a(30, 16), new C0254a(2, 17))), new a(25, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_textColorAlertDialogListItem}, new b(26, new C0254a(8, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader), new C0254a(4, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle)), new b(28, new C0254a(8, 47), new C0254a(13, 48)), new b(30, new C0254a(7, 24), new C0254a(22, 25)), new b(30, new C0254a(22, 15), new C0254a(13, 16))), new a(26, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor}, new b(28, new C0254a(10, R.styleable.AppCompatTheme_tooltipForegroundColor), new C0254a(2, R.styleable.AppCompatTheme_tooltipFrameBackground)), new b(28, new C0254a(19, 46), new C0254a(4, 47)), new b(28, new C0254a(28, 22), new C0254a(6, 23)), new b(30, new C0254a(33, 16), new C0254a(4, 17))), new a(27, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay}, new b(30, new C0254a(8, R.styleable.AppCompatTheme_windowFixedWidthMajor), new C0254a(4, R.styleable.AppCompatTheme_windowFixedWidthMinor)), new b(28, new C0254a(22, 45), new C0254a(3, 46)), new b(30, new C0254a(8, 23), new C0254a(26, 24)), new b(30, new C0254a(12, 15), new C0254a(28, 16))), new a(28, new int[]{6, 26, 50, 74, 98, R.styleable.AppCompatTheme_windowFixedWidthMajor}, new b(30, new C0254a(3, R.styleable.AppCompatTheme_windowActionBar), new C0254a(10, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new C0254a(3, 45), new C0254a(23, 46)), new b(30, new C0254a(4, 24), new C0254a(31, 25)), new b(30, new C0254a(11, 15), new C0254a(31, 16))), new a(29, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowNoTitle}, new b(30, new C0254a(7, R.styleable.AppCompatTheme_viewInflaterClass), new C0254a(7, R.styleable.AppCompatTheme_windowActionBar)), new b(28, new C0254a(21, 45), new C0254a(7, 46)), new b(30, new C0254a(1, 23), new C0254a(37, 24)), new b(30, new C0254a(19, 15), new C0254a(26, 16))), new a(30, new int[]{6, 26, 52, 78, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, 130}, new b(30, new C0254a(5, R.styleable.AppCompatTheme_tooltipFrameBackground), new C0254a(10, R.styleable.AppCompatTheme_viewInflaterClass)), new b(28, new C0254a(19, 47), new C0254a(10, 48)), new b(30, new C0254a(15, 24), new C0254a(25, 25)), new b(30, new C0254a(23, 15), new C0254a(25, 16))), new a(31, new int[]{6, 30, 56, 82, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, 134}, new b(30, new C0254a(13, R.styleable.AppCompatTheme_tooltipFrameBackground), new C0254a(3, R.styleable.AppCompatTheme_viewInflaterClass)), new b(28, new C0254a(2, 46), new C0254a(29, 47)), new b(30, new C0254a(42, 24), new C0254a(1, 25)), new b(30, new C0254a(23, 15), new C0254a(28, 16))), new a(32, new int[]{6, 34, 60, 86, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 138}, new b(30, new C0254a(17, R.styleable.AppCompatTheme_tooltipFrameBackground)), new b(28, new C0254a(10, 46), new C0254a(23, 47)), new b(30, new C0254a(10, 24), new C0254a(35, 25)), new b(30, new C0254a(19, 15), new C0254a(35, 16))), new a(33, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142}, new b(30, new C0254a(17, R.styleable.AppCompatTheme_tooltipFrameBackground), new C0254a(1, R.styleable.AppCompatTheme_viewInflaterClass)), new b(28, new C0254a(14, 46), new C0254a(21, 47)), new b(30, new C0254a(29, 24), new C0254a(19, 25)), new b(30, new C0254a(11, 15), new C0254a(46, 16))), new a(34, new int[]{6, 34, 62, 90, R.styleable.AppCompatTheme_windowActionBarOverlay, 146}, new b(30, new C0254a(13, R.styleable.AppCompatTheme_tooltipFrameBackground), new C0254a(6, R.styleable.AppCompatTheme_viewInflaterClass)), new b(28, new C0254a(14, 46), new C0254a(23, 47)), new b(30, new C0254a(44, 24), new C0254a(7, 25)), new b(30, new C0254a(59, 16), new C0254a(1, 17))), new a(35, new int[]{6, 30, 54, 78, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_windowNoTitle, 150}, new b(30, new C0254a(12, R.styleable.AppCompatTheme_windowFixedHeightMinor), new C0254a(7, R.styleable.AppCompatTheme_windowFixedWidthMajor)), new b(28, new C0254a(12, 47), new C0254a(26, 48)), new b(30, new C0254a(39, 24), new C0254a(14, 25)), new b(30, new C0254a(22, 15), new C0254a(41, 16))), new a(36, new int[]{6, 24, 50, 76, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, 128, 154}, new b(30, new C0254a(6, R.styleable.AppCompatTheme_windowFixedHeightMinor), new C0254a(14, R.styleable.AppCompatTheme_windowFixedWidthMajor)), new b(28, new C0254a(6, 47), new C0254a(34, 48)), new b(30, new C0254a(46, 24), new C0254a(10, 25)), new b(30, new C0254a(2, 15), new C0254a(64, 16))), new a(37, new int[]{6, 28, 54, 80, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, 132, 158}, new b(30, new C0254a(17, R.styleable.AppCompatTheme_windowFixedWidthMajor), new C0254a(4, R.styleable.AppCompatTheme_windowFixedWidthMinor)), new b(28, new C0254a(29, 46), new C0254a(14, 47)), new b(30, new C0254a(49, 24), new C0254a(10, 25)), new b(30, new C0254a(24, 15), new C0254a(46, 16))), new a(38, new int[]{6, 32, 58, 84, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 136, 162}, new b(30, new C0254a(4, R.styleable.AppCompatTheme_windowFixedWidthMajor), new C0254a(18, R.styleable.AppCompatTheme_windowFixedWidthMinor)), new b(28, new C0254a(13, 46), new C0254a(32, 47)), new b(30, new C0254a(48, 24), new C0254a(14, 25)), new b(30, new C0254a(42, 15), new C0254a(32, 16))), new a(39, new int[]{6, 26, 54, 82, R.styleable.AppCompatTheme_textColorAlertDialogListItem, 138, 166}, new b(30, new C0254a(20, R.styleable.AppCompatTheme_windowActionBar), new C0254a(4, R.styleable.AppCompatTheme_windowActionBarOverlay)), new b(28, new C0254a(40, 47), new C0254a(7, 48)), new b(30, new C0254a(43, 24), new C0254a(22, 25)), new b(30, new C0254a(10, 15), new C0254a(67, 16))), new a(40, new int[]{6, 30, 58, 86, R.styleable.AppCompatTheme_tooltipForegroundColor, 142, 170}, new b(30, new C0254a(19, R.styleable.AppCompatTheme_windowActionBarOverlay), new C0254a(6, R.styleable.AppCompatTheme_windowActionModeOverlay)), new b(28, new C0254a(18, 47), new C0254a(31, 48)), new b(30, new C0254a(34, 24), new C0254a(34, 25)), new b(30, new C0254a(20, 15), new C0254a(61, 16)))};
    }

    public static a e(int i10) {
        if (i10 <= 0 || i10 > 40) {
            throw new IllegalArgumentException();
        }
        return f17652f[i10 - 1];
    }

    public int b() {
        return (this.f17653a * 4) + 17;
    }

    public b c(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f17655c[errorCorrectionLevel.ordinal()];
    }

    public int d() {
        return this.f17656d;
    }

    public int f() {
        return this.f17653a;
    }

    public String toString() {
        return String.valueOf(this.f17653a);
    }
}
