package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5345a = new d();

    private d() {
    }

    public final Rect a(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        kotlin.jvm.internal.k.e(bounds, "activity.windowManager.currentWindowMetrics.bounds");
        return bounds;
    }
}
