package j9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f14227a = d.f14208c.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14228b;

    private final void d(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iF = f(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= y.a().length || (b10 = y.a()[cCharAt]) == 0) {
                int i12 = iF + 1;
                this.f14227a[iF] = cCharAt;
                i11 = i12;
            } else if (b10 == 1) {
                String str2 = y.b()[cCharAt];
                kotlin.jvm.internal.j.c(str2);
                int iF2 = f(iF, str2.length());
                str2.getChars(0, str2.length(), this.f14227a, iF2);
                i11 = iF2 + str2.length();
                this.f14228b = i11;
            } else {
                char[] cArr = this.f14227a;
                cArr[iF] = '\\';
                cArr[iF + 1] = (char) b10;
                i11 = iF + 2;
                this.f14228b = i11;
            }
            i10++;
        }
        int iF3 = f(i11, 1);
        this.f14227a[iF3] = '\"';
        this.f14228b = iF3 + 1;
    }

    private final void e(int i10) {
        f(this.f14228b, i10);
    }

    private final int f(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f14227a;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, r8.g.b(i12, i10 * 2));
            kotlin.jvm.internal.j.e(cArrCopyOf, "copyOf(...)");
            this.f14227a = cArrCopyOf;
        }
        return i10;
    }

    @Override // j9.l
    public void a(char c10) {
        e(1);
        char[] cArr = this.f14227a;
        int i10 = this.f14228b;
        this.f14228b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // j9.l
    public void b(String text) {
        kotlin.jvm.internal.j.f(text, "text");
        e(text.length() + 2);
        char[] cArr = this.f14227a;
        int i10 = this.f14228b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < y.a().length && y.a()[c10] != 0) {
                d(i13 - i11, i13, text);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f14228b = i12 + 1;
    }

    @Override // j9.l
    public void c(String text) {
        kotlin.jvm.internal.j.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        e(length);
        text.getChars(0, text.length(), this.f14227a, this.f14228b);
        this.f14228b += length;
    }

    public void g() {
        d.f14208c.c(this.f14227a);
    }

    public String toString() {
        return new String(this.f14227a, 0, this.f14228b);
    }

    @Override // j9.l
    public void writeLong(long j10) {
        c(String.valueOf(j10));
    }
}
