package k1;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final float a(androidx.collection.h xValues, androidx.collection.h yValues, float f10) {
        kotlin.jvm.internal.j.f(xValues, "xValues");
        kotlin.jvm.internal.j.f(yValues, "yValues");
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f10).toString());
        }
        Iterator it = r8.g.k(0, xValues.f1369b).iterator();
        while (it.hasNext()) {
            int iNextInt = ((a8.i) it).nextInt();
            int i10 = iNextInt + 1;
            if (b(f10, xValues.b(iNextInt), xValues.b(i10 % xValues.c()))) {
                int iC = i10 % xValues.c();
                float fJ = y.j(xValues.b(iC) - xValues.b(iNextInt), 1.0f);
                return y.j(yValues.b(iNextInt) + (y.j(yValues.b(iC) - yValues.b(iNextInt), 1.0f) * (fJ < 0.001f ? 0.5f : y.j(f10 - xValues.b(iNextInt), 1.0f) / fJ)), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final boolean b(float f10, float f11, float f12) {
        if (f12 >= f11) {
            return f11 <= f10 && f10 <= f12;
        }
        return f10 >= f11 || f10 <= f12;
    }

    public static final void c(androidx.collection.h p10) {
        int i10;
        kotlin.jvm.internal.j.f(p10, "p");
        Boolean boolValueOf = Boolean.TRUE;
        float[] fArr = p10.f1368a;
        int i11 = p10.f1369b;
        int i12 = 0;
        while (true) {
            boolean z10 = true;
            if (i12 >= i11) {
                break;
            }
            float f10 = fArr[i12];
            if (!boolValueOf.booleanValue() || 0.0f > f10 || f10 > 1.0f) {
                z10 = false;
            }
            boolValueOf = Boolean.valueOf(z10);
            i12++;
        }
        if (!boolValueOf.booleanValue()) {
            throw new IllegalArgumentException(("FloatMapping - Progress outside of range: " + androidx.collection.h.f(p10, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable iterableK = r8.g.k(1, p10.c());
        if ((iterableK instanceof Collection) && ((Collection) iterableK).isEmpty()) {
            i10 = 0;
        } else {
            Iterator it = iterableK.iterator();
            i10 = 0;
            while (it.hasNext()) {
                int iNextInt = ((a8.i) it).nextInt();
                if (p10.b(iNextInt) < p10.b(iNextInt - 1) && (i10 = i10 + 1) < 0) {
                    kotlin.collections.k.u();
                }
            }
        }
        if (i10 <= 1) {
            return;
        }
        throw new IllegalArgumentException(("FloatMapping - Progress wraps more than once: " + androidx.collection.h.f(p10, null, null, null, 0, null, 31, null)).toString());
    }
}
