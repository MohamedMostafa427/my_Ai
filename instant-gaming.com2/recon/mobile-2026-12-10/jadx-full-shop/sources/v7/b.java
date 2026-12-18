package v7;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f17751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17753c;

    public b(int i10, int i11) {
        this.f17751a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f17752b = i10;
        this.f17753c = i11;
    }

    public void a(byte b10) {
        for (byte[] bArr : this.f17751a) {
            Arrays.fill(bArr, b10);
        }
    }

    public byte b(int i10, int i11) {
        return this.f17751a[i11][i10];
    }

    public byte[][] c() {
        return this.f17751a;
    }

    public int d() {
        return this.f17753c;
    }

    public int e() {
        return this.f17752b;
    }

    public void f(int i10, int i11, int i12) {
        this.f17751a[i11][i10] = (byte) i12;
    }

    public void g(int i10, int i11, boolean z10) {
        this.f17751a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f17752b * 2 * this.f17753c) + 2);
        for (int i10 = 0; i10 < this.f17753c; i10++) {
            byte[] bArr = this.f17751a[i10];
            for (int i11 = 0; i11 < this.f17752b; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb.append(" 0");
                } else if (b10 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
