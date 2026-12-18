package o0;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final l f15896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f15897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f15898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f15899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f15900h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f15903c;

    /* JADX INFO: renamed from: o0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0207a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l f15906c;

        public C0207a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f15900h : a.f15899g;
        }

        private void c(boolean z10) {
            this.f15904a = z10;
            this.f15906c = a.f15896d;
            this.f15905b = 2;
        }

        public a a() {
            return (this.f15905b == 2 && this.f15906c == a.f15896d) ? b(this.f15904a) : new a(this.f15904a, this.f15905b, this.f15906c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f15907f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f15908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f15909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f15911d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f15912e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f15907f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f15908a = charSequence;
            this.f15909b = z10;
            this.f15910c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f15907f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f15911d;
            do {
                int i11 = this.f15911d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f15908a;
                int i12 = i11 - 1;
                this.f15911d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f15912e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f15911d = i10;
            this.f15912e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f15911d;
                if (i10 >= this.f15910c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f15908a;
                this.f15911d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f15912e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f15911d;
            while (true) {
                int i11 = this.f15911d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f15908a;
                int i12 = i11 - 1;
                this.f15911d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f15912e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f15911d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f15908a;
                        int i14 = i13 - 1;
                        this.f15911d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f15912e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f15911d = i10;
            this.f15912e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f15911d;
            while (true) {
                int i11 = this.f15911d;
                if (i11 >= this.f15910c) {
                    this.f15911d = i10;
                    this.f15912e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f15908a;
                this.f15911d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f15912e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f15911d;
                        if (i12 >= this.f15910c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f15908a;
                        this.f15911d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f15912e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f15908a.charAt(this.f15911d - 1);
            this.f15912e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f15908a, this.f15911d);
                this.f15911d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f15911d--;
            byte bC = c(this.f15912e);
            if (!this.f15909b) {
                return bC;
            }
            char c10 = this.f15912e;
            if (c10 == '>') {
                return h();
            }
            return c10 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f15908a.charAt(this.f15911d);
            this.f15912e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f15908a, this.f15911d);
                this.f15911d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f15911d++;
            byte bC = c(this.f15912e);
            if (!this.f15909b) {
                return bC;
            }
            char c10 = this.f15912e;
            if (c10 == '<') {
                return i();
            }
            return c10 == '&' ? g() : bC;
        }

        int d() {
            this.f15911d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f15911d < this.f15910c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f15911d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f15911d = this.f15910c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f15911d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        l lVar = m.f15924c;
        f15896d = lVar;
        f15897e = Character.toString((char) 8206);
        f15898f = Character.toString((char) 8207);
        f15899g = new a(false, 2, lVar);
        f15900h = new a(true, 2, lVar);
    }

    a(boolean z10, int i10, l lVar) {
        this.f15901a = z10;
        this.f15902b = i10;
        this.f15903c = lVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0207a().a();
    }

    static boolean e(Locale locale) {
        return n.a(locale) == 1;
    }

    private String f(CharSequence charSequence, l lVar) {
        boolean zIsRtl = lVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f15901a && (zIsRtl || b(charSequence) == 1)) {
            return f15897e;
        }
        if (this.f15901a) {
            return (!zIsRtl || b(charSequence) == -1) ? f15898f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, l lVar) {
        boolean zIsRtl = lVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f15901a && (zIsRtl || a(charSequence) == 1)) {
            return f15897e;
        }
        if (this.f15901a) {
            return (!zIsRtl || a(charSequence) == -1) ? f15898f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f15902b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f15903c, true);
    }

    public CharSequence i(CharSequence charSequence, l lVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = lVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? m.f15923b : m.f15922a));
        }
        if (zIsRtl != this.f15901a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? m.f15923b : m.f15922a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f15903c, true);
    }

    public String k(String str, l lVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, lVar, z10).toString();
    }
}
