package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class f0 extends b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f5004d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5005e = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        if (f5004d) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5004d = false;
            }
        }
    }

    @Override // androidx.transition.b0
    public void h(View view, Matrix matrix) {
        if (f5005e) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f5005e = false;
            }
        }
    }
}
