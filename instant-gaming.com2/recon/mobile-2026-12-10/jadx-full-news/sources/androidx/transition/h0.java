package androidx.transition;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class h0 extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5015f = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static void a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    h0() {
    }

    @Override // androidx.transition.b0
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f5015f) {
            try {
                a.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f5015f = false;
            }
        }
    }
}
