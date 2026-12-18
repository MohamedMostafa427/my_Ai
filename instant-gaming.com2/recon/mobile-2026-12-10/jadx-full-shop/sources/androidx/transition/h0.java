package androidx.transition;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class h0 extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5010f = true;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static void a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    h0() {
    }

    @Override // androidx.transition.b0
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f5010f) {
            try {
                a.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f5010f = false;
            }
        }
    }
}
