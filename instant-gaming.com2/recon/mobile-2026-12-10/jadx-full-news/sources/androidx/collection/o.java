package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends h {
    public o(int i10) {
        super(i10, null);
    }

    public final boolean h(float f10) {
        i(this.f1374b + 1);
        float[] fArr = this.f1373a;
        int i10 = this.f1374b;
        fArr[i10] = f10;
        this.f1374b = i10 + 1;
        return true;
    }

    public final void i(int i10) {
        float[] fArr = this.f1373a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i10, (fArr.length * 3) / 2));
            kotlin.jvm.internal.k.e(fArrCopyOf, "copyOf(this, newSize)");
            this.f1373a = fArrCopyOf;
        }
    }
}
