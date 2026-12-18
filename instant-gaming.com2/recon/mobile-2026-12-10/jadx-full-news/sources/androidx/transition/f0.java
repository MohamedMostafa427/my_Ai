package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class f0 extends b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f5009d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5010e = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    f0() {
    }

    @Override // androidx.transition.b0
    public void g(View view, Matrix matrix) {
        if (f5009d) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5009d = false;
            }
        }
    }

    @Override // androidx.transition.b0
    public void h(View view, Matrix matrix) {
        if (f5010e) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5010e = false;
            }
        }
    }
}
