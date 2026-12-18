package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends h {
    public o(int i10) {
        super(i10, null);
    }

    public final boolean h(float f10) {
        i(this.f1369b + 1);
        float[] fArr = this.f1368a;
        int i10 = this.f1369b;
        fArr[i10] = f10;
        this.f1369b = i10 + 1;
        return true;
    }

    public final void i(int i10) {
        float[] fArr = this.f1368a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i10, (fArr.length * 3) / 2));
            kotlin.jvm.internal.j.e(fArrCopyOf, "copyOf(this, newSize)");
            this.f1368a = fArrCopyOf;
        }
    }
}
