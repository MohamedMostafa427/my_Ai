package androidx.window.layout;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.window.core.b f5387a;

    public y(androidx.window.core.b _bounds) {
        kotlin.jvm.internal.j.f(_bounds, "_bounds");
        this.f5387a = _bounds;
    }

    public final Rect a() {
        return this.f5387a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.j.a(y.class, obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.j.a(this.f5387a, ((y) obj).f5387a);
    }

    public int hashCode() {
        return this.f5387a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(Rect bounds) {
        this(new androidx.window.core.b(bounds));
        kotlin.jvm.internal.j.f(bounds, "bounds");
    }
}
