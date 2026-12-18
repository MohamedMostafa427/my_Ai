package j9;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(String source) {
        super(source);
        kotlin.jvm.internal.j.f(source, "source");
    }

    @Override // j9.a
    public byte C() {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            return (byte) 10;
        }
        this.f14203a = iG;
        return b.a(strA.charAt(iG));
    }

    @Override // j9.v, j9.a
    public int G() {
        int i10;
        int iA0 = this.f14203a;
        if (iA0 == -1) {
            return iA0;
        }
        String strA = A();
        while (iA0 < strA.length()) {
            char cCharAt = strA.charAt(iA0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iA0 + 1) >= strA.length()) {
                    break;
                }
                char cCharAt2 = strA.charAt(i10);
                if (cCharAt2 == '*') {
                    int iB0 = kotlin.text.f.b0(strA, "*/", iA0 + 2, false, 4, null);
                    if (iB0 == -1) {
                        this.f14203a = strA.length();
                        a.v(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iA0 = iB0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iA0 = kotlin.text.f.a0(strA, '\n', iA0 + 2, false, 4, null);
                    iA0 = iA0 == -1 ? strA.length() : iA0 + 1;
                }
            }
        }
        this.f14203a = iA0;
        return iA0;
    }

    @Override // j9.v, j9.a
    public boolean e() {
        int iG = G();
        if (iG >= A().length() || iG == -1) {
            return false;
        }
        return B(A().charAt(iG));
    }

    @Override // j9.v, j9.a
    public byte j() {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            return (byte) 10;
        }
        this.f14203a = iG + 1;
        return b.a(strA.charAt(iG));
    }

    @Override // j9.v, j9.a
    public void k(char c10) {
        String strA = A();
        int iG = G();
        if (iG >= strA.length() || iG == -1) {
            this.f14203a = -1;
            M(c10);
        }
        char cCharAt = strA.charAt(iG);
        this.f14203a = iG + 1;
        if (cCharAt == c10) {
            return;
        }
        M(c10);
    }
}
