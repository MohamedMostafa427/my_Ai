package m7;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f15627a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15628c;

    public a() {
        this.f15628c = 0;
        this.f15627a = new int[1];
    }

    private void h(int i10) {
        if (i10 > (this.f15627a.length << 5)) {
            int[] iArrL = l(i10);
            int[] iArr = this.f15627a;
            System.arraycopy(iArr, 0, iArrL, 0, iArr.length);
            this.f15627a = iArrL;
        }
    }

    private static int[] l(int i10) {
        return new int[(i10 + 31) / 32];
    }

    public void d(boolean z10) {
        h(this.f15628c + 1);
        if (z10) {
            int[] iArr = this.f15627a;
            int i10 = this.f15628c;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f15628c++;
    }

    public void e(a aVar) {
        int i10 = aVar.f15628c;
        h(this.f15628c + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            d(aVar.i(i11));
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15628c == aVar.f15628c && Arrays.equals(this.f15627a, aVar.f15627a);
    }

    public void f(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        h(this.f15628c + i11);
        while (i11 > 0) {
            boolean z10 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z10 = false;
            }
            d(z10);
            i11--;
        }
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f15627a.clone(), this.f15628c);
    }

    public int hashCode() {
        return (this.f15628c * 31) + Arrays.hashCode(this.f15627a);
    }

    public boolean i(int i10) {
        return ((1 << (i10 & 31)) & this.f15627a[i10 / 32]) != 0;
    }

    public int j() {
        return this.f15628c;
    }

    public int k() {
        return (this.f15628c + 7) / 8;
    }

    public void m(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (i(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    public void n(a aVar) {
        if (this.f15628c != aVar.f15628c) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f15627a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ aVar.f15627a[i10];
            i10++;
        }
    }

    public String toString() {
        int i10 = this.f15628c;
        StringBuilder sb = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.f15628c; i11++) {
            if ((i11 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(i(i11) ? 'X' : '.');
        }
        return sb.toString();
    }

    a(int[] iArr, int i10) {
        this.f15627a = iArr;
        this.f15628c = i10;
    }
}
