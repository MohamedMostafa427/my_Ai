package m7;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15629a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15630c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15631e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f15632h;

    public b(int i10) {
        this(i10, i10);
    }

    private String d(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f15630c * (this.f15629a + 1));
        for (int i10 = 0; i10 < this.f15630c; i10++) {
            for (int i11 = 0; i11 < this.f15629a; i11++) {
                sb.append(g(i11, i10) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public void e() {
        int length = this.f15632h.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f15632h[i10] = 0;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15629a == bVar.f15629a && this.f15630c == bVar.f15630c && this.f15631e == bVar.f15631e && Arrays.equals(this.f15632h, bVar.f15632h);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f15629a, this.f15630c, this.f15631e, (int[]) this.f15632h.clone());
    }

    public boolean g(int i10, int i11) {
        return ((this.f15632h[(i11 * this.f15631e) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    public int h() {
        return this.f15630c;
    }

    public int hashCode() {
        int i10 = this.f15629a;
        return (((((((i10 * 31) + i10) * 31) + this.f15630c) * 31) + this.f15631e) * 31) + Arrays.hashCode(this.f15632h);
    }

    public int i() {
        return this.f15629a;
    }

    public void j(int i10, int i11) {
        int i12 = (i11 * this.f15631e) + (i10 / 32);
        int[] iArr = this.f15632h;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public void k(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f15630c || i14 > this.f15629a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f15631e * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f15632h;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public String l(String str, String str2) {
        return d(str, str2, "\n");
    }

    public String toString() {
        return l("X ", "  ");
    }

    public b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f15629a = i10;
        this.f15630c = i11;
        int i12 = (i10 + 31) / 32;
        this.f15631e = i12;
        this.f15632h = new int[i12 * i11];
    }

    private b(int i10, int i11, int i12, int[] iArr) {
        this.f15629a = i10;
        this.f15630c = i11;
        this.f15631e = i12;
        this.f15632h = iArr;
    }
}
