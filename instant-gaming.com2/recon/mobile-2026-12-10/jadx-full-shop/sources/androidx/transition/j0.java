package androidx.transition;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class j0 extends h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f5012g = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static void a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    j0() {
    }

    @Override // androidx.transition.b0
    public void f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i10);
        } else if (f5012g) {
            try {
                a.a(view, i10);
            } catch (NoSuchMethodError unused) {
                f5012g = false;
            }
        }
    }
}
