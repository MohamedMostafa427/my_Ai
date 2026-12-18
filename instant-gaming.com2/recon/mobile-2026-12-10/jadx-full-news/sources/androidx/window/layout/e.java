package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5346a = new e();

    private e() {
    }

    public final void a(Display display, Point point) {
        kotlin.jvm.internal.k.f(display, "display");
        kotlin.jvm.internal.k.f(point, "point");
        display.getRealSize(point);
    }
}
