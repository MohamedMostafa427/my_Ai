package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5340a = new d();

    private d() {
    }

    public final Rect a(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        kotlin.jvm.internal.j.e(bounds, "activity.windowManager.currentWindowMetrics.bounds");
        return bounds;
    }
}
