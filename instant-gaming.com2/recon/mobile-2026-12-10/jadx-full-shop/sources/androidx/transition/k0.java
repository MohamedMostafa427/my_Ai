package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class k0 extends j0 {
    k0() {
    }

    @Override // androidx.transition.b0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.h0, androidx.transition.b0
    public void d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.transition.b0
    public void e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // androidx.transition.j0, androidx.transition.b0
    public void f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // androidx.transition.f0, androidx.transition.b0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.f0, androidx.transition.b0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
