package androidx.transition;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class j0 extends h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f5017g = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        } else if (f5017g) {
            try {
                a.a(view, i10);
            } catch (NoSuchMethodError unused) {
                f5017g = false;
            }
        }
    }
}
