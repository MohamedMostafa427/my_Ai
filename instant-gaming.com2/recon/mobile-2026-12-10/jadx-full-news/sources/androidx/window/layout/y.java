package androidx.window.layout;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.window.core.b f5392a;

    public y(androidx.window.core.b _bounds) {
        kotlin.jvm.internal.k.f(_bounds, "_bounds");
        this.f5392a = _bounds;
    }

    public final Rect a() {
        return this.f5392a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.k.a(y.class, obj.getClass())) {
            return false;
        }
        return kotlin.jvm.internal.k.a(this.f5392a, ((y) obj).f5392a);
    }

    public int hashCode() {
        return this.f5392a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(Rect bounds) {
        this(new androidx.window.core.b(bounds));
        kotlin.jvm.internal.k.f(bounds, "bounds");
    }
}
