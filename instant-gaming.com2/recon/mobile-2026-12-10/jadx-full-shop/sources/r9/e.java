package r9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.perf.util.Constants;
import com.karumi.dexter.R;
import kotlin.jvm.internal.j;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f17216c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f17214a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f17215b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, R.styleable.AppCompatTheme_switchStyle, R.styleable.AppCompatTheme_textAppearanceLargePopupMenu, R.styleable.AppCompatTheme_textAppearanceListItem, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, R.styleable.AppCompatTheme_textAppearanceListItemSmall, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_textColorAlertDialogListItem, R.styleable.AppCompatTheme_textColorSearchUrl, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_tooltipForegroundColor, 252, R.styleable.AppCompatTheme_tooltipFrameBackground, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_windowActionBar, 40, 41, 42, 7, 43, R.styleable.AppCompatTheme_windowActionBarOverlay, 44, 8, 9, 45, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_windowFixedHeightMajor, R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_windowFixedWidthMinor, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f17217d = new a();

    static {
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f17216c = bArr;
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            f17214a.a(i10, f17215b[i10], f17216c[i10]);
        }
    }

    private e() {
    }

    private final void a(int i10, int i11, int i12) {
        a aVar = new a(i10, i12);
        a aVar2 = f17217d;
        while (i12 > 8) {
            i12 -= 8;
            int i13 = (i11 >>> i12) & Constants.MAX_HOST_LENGTH;
            a[] aVarArrA = aVar2.a();
            j.c(aVarArrA);
            a aVar3 = aVarArrA[i13];
            if (aVar3 == null) {
                aVar3 = new a();
                aVarArrA[i13] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i14 = 8 - i12;
        int i15 = (i11 << i14) & Constants.MAX_HOST_LENGTH;
        a[] aVarArrA2 = aVar2.a();
        j.c(aVarArrA2);
        kotlin.collections.e.r(aVarArrA2, aVar, i15, (1 << i14) + i15);
    }

    public final void b(w9.e source, long j10, w9.d sink) {
        j.f(source, "source");
        j.f(sink, "sink");
        a aVar = f17217d;
        int iD = 0;
        int iC = 0;
        for (long j11 = 0; j11 < j10; j11++) {
            iD = (iD << 8) | l9.d.d(source.readByte(), Constants.MAX_HOST_LENGTH);
            iC += 8;
            while (iC >= 8) {
                int i10 = (iD >>> (iC - 8)) & Constants.MAX_HOST_LENGTH;
                a[] aVarArrA = aVar.a();
                j.c(aVarArrA);
                aVar = aVarArrA[i10];
                j.c(aVar);
                if (aVar.a() == null) {
                    sink.writeByte(aVar.b());
                    iC -= aVar.c();
                    aVar = f17217d;
                } else {
                    iC -= 8;
                }
            }
        }
        while (iC > 0) {
            int i11 = (iD << (8 - iC)) & Constants.MAX_HOST_LENGTH;
            a[] aVarArrA2 = aVar.a();
            j.c(aVarArrA2);
            a aVar2 = aVarArrA2[i11];
            j.c(aVar2);
            if (aVar2.a() != null || aVar2.c() > iC) {
                return;
            }
            sink.writeByte(aVar2.b());
            iC -= aVar2.c();
            aVar = f17217d;
        }
    }

    public final void c(ByteString source, w9.d sink) {
        j.f(source, "source");
        j.f(sink, "sink");
        int iT = source.t();
        long j10 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iT; i11++) {
            int iD = l9.d.d(source.d(i11), Constants.MAX_HOST_LENGTH);
            int i12 = f17215b[iD];
            byte b10 = f17216c[iD];
            j10 = (j10 << b10) | ((long) i12);
            i10 += b10;
            while (i10 >= 8) {
                i10 -= 8;
                sink.writeByte((int) (j10 >> i10));
            }
        }
        if (i10 > 0) {
            sink.writeByte((int) ((j10 << (8 - i10)) | (255 >>> i10)));
        }
    }

    public final int d(ByteString bytes) {
        j.f(bytes, "bytes");
        int iT = bytes.t();
        long j10 = 0;
        for (int i10 = 0; i10 < iT; i10++) {
            j10 += (long) f17216c[l9.d.d(bytes.d(i10), Constants.MAX_HOST_LENGTH)];
        }
        return (int) ((j10 + ((long) 7)) >> 3);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a[] f17218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f17219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17220c;

        public a() {
            this.f17218a = new a[UserVerificationMethods.USER_VERIFY_HANDPRINT];
            this.f17219b = 0;
            this.f17220c = 0;
        }

        public final a[] a() {
            return this.f17218a;
        }

        public final int b() {
            return this.f17219b;
        }

        public final int c() {
            return this.f17220c;
        }

        public a(int i10, int i11) {
            this.f17218a = null;
            this.f17219b = i10;
            int i12 = i11 & 7;
            this.f17220c = i12 == 0 ? 8 : i12;
        }
    }
}
