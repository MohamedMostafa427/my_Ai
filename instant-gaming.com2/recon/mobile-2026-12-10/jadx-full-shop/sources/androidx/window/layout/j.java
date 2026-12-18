package androidx.window.layout;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5342a = new j();

    private j() {
    }

    public final int a(DisplayCutout displayCutout) {
        kotlin.jvm.internal.j.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    public final int b(DisplayCutout displayCutout) {
        kotlin.jvm.internal.j.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    public final int c(DisplayCutout displayCutout) {
        kotlin.jvm.internal.j.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    public final int d(DisplayCutout displayCutout) {
        kotlin.jvm.internal.j.f(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
