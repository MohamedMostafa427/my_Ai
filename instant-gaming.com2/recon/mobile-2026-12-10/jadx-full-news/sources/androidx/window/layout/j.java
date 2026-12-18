package androidx.window.layout;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5347a = new j();

    private j() {
    }

    public final int a(DisplayCutout displayCutout) {
        kotlin.jvm.internal.k.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    public final int b(DisplayCutout displayCutout) {
        kotlin.jvm.internal.k.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    public final int c(DisplayCutout displayCutout) {
        kotlin.jvm.internal.k.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    public final int d(DisplayCutout displayCutout) {
        kotlin.jvm.internal.k.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
