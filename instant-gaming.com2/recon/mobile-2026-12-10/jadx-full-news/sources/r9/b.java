package r9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.k;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17156a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f17157b = ByteString.f16519e.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f17158c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f17159d = new String[64];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f17160e;

    static {
        String[] strArr = new String[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            k.e(binaryString, "toBinaryString(it)");
            strArr[i10] = kotlin.text.f.G(l9.d.t("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f17160e = strArr;
        String[] strArr2 = f17159d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = strArr2[i11] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f17159d;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            strArr3[i15 | 8] = strArr3[i14] + '|' + strArr3[i13] + "|PADDED";
        }
        int length = f17159d.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f17159d;
            if (strArr4[i16] == null) {
                strArr4[i16] = f17160e[i16];
            }
        }
    }

    private b() {
    }

    public final String a(int i10, int i11) {
        String str;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : f17160e[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = f17159d;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    k.c(str);
                } else {
                    str = f17160e[i11];
                }
                String str2 = str;
                if (i10 != 5 || (i11 & 4) == 0) {
                    return (i10 != 0 || (i11 & 32) == 0) ? str2 : kotlin.text.f.H(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return kotlin.text.f.H(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f17160e[i11];
    }

    public final String b(int i10) {
        String[] strArr = f17158c;
        return i10 < strArr.length ? strArr[i10] : l9.d.t("0x%02x", Integer.valueOf(i10));
    }

    public final String c(boolean z10, int i10, int i11, int i12, int i13) {
        return l9.d.t("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), b(i12), a(i12, i13));
    }
}
