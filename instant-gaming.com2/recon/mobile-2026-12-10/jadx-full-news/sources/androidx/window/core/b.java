package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5296d;

    public b(int i10, int i11, int i12, int i13) {
        this.f5293a = i10;
        this.f5294b = i11;
        this.f5295c = i12;
        this.f5296d = i13;
    }

    public final int a() {
        return this.f5296d - this.f5294b;
    }

    public final int b() {
        return this.f5293a;
    }

    public final int c() {
        return this.f5294b;
    }

    public final int d() {
        return this.f5295c - this.f5293a;
    }

    public final boolean e() {
        return a() == 0 && d() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.a(b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        b bVar = (b) obj;
        return this.f5293a == bVar.f5293a && this.f5294b == bVar.f5294b && this.f5295c == bVar.f5295c && this.f5296d == bVar.f5296d;
    }

    public final Rect f() {
        return new Rect(this.f5293a, this.f5294b, this.f5295c, this.f5296d);
    }

    public int hashCode() {
        return (((((this.f5293a * 31) + this.f5294b) * 31) + this.f5295c) * 31) + this.f5296d;
    }

    public String toString() {
        return ((Object) b.class.getSimpleName()) + " { [" + this.f5293a + ',' + this.f5294b + ',' + this.f5295c + ',' + this.f5296d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        k.f(rect, "rect");
    }
}
