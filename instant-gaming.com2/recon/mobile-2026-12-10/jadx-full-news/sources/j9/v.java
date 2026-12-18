package j9;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class v extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f14233e;

    public v(String source) {
        kotlin.jvm.internal.k.f(source, "source");
        this.f14233e = source;
    }

    @Override // j9.a
    public int E(int i10) {
        if (i10 < A().length()) {
            return i10;
        }
        return -1;
    }

    @Override // j9.a
    public int G() {
        char cCharAt;
        int i10 = this.f14186a;
        if (i10 == -1) {
            return i10;
        }
        String strA = A();
        while (i10 < strA.length() && ((cCharAt = strA.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.f14186a = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.a
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public String A() {
        return this.f14233e;
    }

    @Override // j9.a
    public boolean e() {
        int i10 = this.f14186a;
        if (i10 == -1) {
            return false;
        }
        String strA = A();
        while (i10 < strA.length()) {
            char cCharAt = strA.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f14186a = i10;
                return B(cCharAt);
            }
            i10++;
        }
        this.f14186a = i10;
        return false;
    }

    @Override // j9.a
    public String i() {
        k('\"');
        int i10 = this.f14186a;
        int iA0 = kotlin.text.f.a0(A(), '\"', i10, false, 4, null);
        if (iA0 == -1) {
            p();
            w((byte) 1, false);
            throw new KotlinNothingValueException();
        }
        for (int i11 = i10; i11 < iA0; i11++) {
            if (A().charAt(i11) == '\\') {
                return o(A(), this.f14186a, i11);
            }
        }
        this.f14186a = iA0 + 1;
        String strSubstring = A().substring(i10, iA0);
        kotlin.jvm.internal.k.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // j9.a
    public byte j() {
        String strA = A();
        int i10 = this.f14186a;
        while (i10 != -1 && i10 < strA.length()) {
            int i11 = i10 + 1;
            char cCharAt = strA.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f14186a = i11;
                return b.a(cCharAt);
            }
            i10 = i11;
        }
        this.f14186a = strA.length();
        return (byte) 10;
    }

    @Override // j9.a
    public void k(char c10) {
        if (this.f14186a == -1) {
            M(c10);
        }
        String strA = A();
        int i10 = this.f14186a;
        while (i10 < strA.length()) {
            int i11 = i10 + 1;
            char cCharAt = strA.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f14186a = i11;
                if (cCharAt == c10) {
                    return;
                } else {
                    M(c10);
                }
            }
            i10 = i11;
        }
        this.f14186a = -1;
        M(c10);
    }
}
