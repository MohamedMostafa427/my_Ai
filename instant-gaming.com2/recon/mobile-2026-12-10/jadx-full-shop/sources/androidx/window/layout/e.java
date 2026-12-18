package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5341a = new e();

    private e() {
    }

    public final void a(Display display, Point point) {
        kotlin.jvm.internal.j.f(display, "display");
        kotlin.jvm.internal.j.f(point, "point");
        display.getRealSize(point);
    }
}
