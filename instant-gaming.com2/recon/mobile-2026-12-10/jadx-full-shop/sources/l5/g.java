package l5;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f15499a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f15500b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f15501c = new Matrix();

    public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f15499a);
        matrix2.getValues(this.f15500b);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.f15500b;
            float f11 = fArr[i10];
            float f12 = this.f15499a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.f15501c.setValues(this.f15500b);
        return this.f15501c;
    }
}
