package androidx.activity;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class y extends x {
    @Override // androidx.activity.u, androidx.activity.z, androidx.activity.a0
    public void b(Window window) {
        kotlin.jvm.internal.k.f(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
