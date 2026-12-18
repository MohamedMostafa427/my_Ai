package w;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static float f17893k = 6.2831855f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f17894a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f17898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f17899f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f17902i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f17895b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f17896c = new int[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float[][] f17897d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float[] f17900g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f17901h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f17903j = Float.NaN;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class a {
        static void a(int[] iArr, float[][] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iB = b(iArr, fArr, i13, i15);
                    iArr2[i14] = iB - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iB + 1;
                } else {
                    i12 = i14;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            c(iArr, fArr, i13, i11);
            return i13;
        }

        private static void c(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float[] fArr2 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = fArr2;
        }
    }

    protected float a(float f10) {
        float fAbs;
        switch (this.f17895b) {
            case 1:
                return Math.signum(f10 * f17893k);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * f17893k);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * f17893k);
        }
        return 1.0f - fAbs;
    }

    public void b(int i10, float f10, float f11, int i11, float f12) {
        int[] iArr = this.f17896c;
        int i12 = this.f17898e;
        iArr[i12] = i10;
        float[] fArr = this.f17897d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f17895b = Math.max(this.f17895b, i11);
        this.f17898e++;
    }

    protected void c(long j10) {
        this.f17902i = j10;
    }

    public void d(String str) {
        this.f17899f = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void e(int i10) {
        int i11 = this.f17898e;
        if (i11 == 0) {
            System.err.println("Error no points added to " + this.f17899f);
            return;
        }
        a.a(this.f17896c, this.f17897d, 0, i11 - 1);
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f17896c;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] != iArr[i12 - 1]) {
                i13++;
            }
            i12++;
        }
        if (i13 == 0) {
            i13 = 1;
        }
        double[] dArr = new double[i13];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i13, 3);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f17898e; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.f17896c;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.f17896c[i15]) * 0.01d;
                    double[] dArr3 = dArr2[i14];
                    float[] fArr = this.f17897d[i15];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i14++;
                }
            } else {
                dArr[i14] = ((double) this.f17896c[i15]) * 0.01d;
                double[] dArr4 = dArr2[i14];
                float[] fArr2 = this.f17897d[i15];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i14++;
            }
        }
        this.f17894a = b.a(i10, dArr, dArr2);
    }

    public String toString() {
        String str = this.f17899f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f17898e; i10++) {
            str = str + "[" + this.f17896c[i10] + " , " + decimalFormat.format(this.f17897d[i10]) + "] ";
        }
        return str;
    }
}
