package l5;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f15483a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f15484b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f15485c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f15483a);
        matrix2.getValues(this.f15484b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f15484b;
            float f11 = fArr[i10];
            float f12 = this.f15483a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f15485c.setValues(this.f15484b);
        return this.f15485c;
    }
}
