package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5291d;

    public b(int i10, int i11, int i12, int i13) {
        this.f5288a = i10;
        this.f5289b = i11;
        this.f5290c = i12;
        this.f5291d = i13;
    }

    public final int a() {
        return this.f5291d - this.f5289b;
    }

    public final int b() {
        return this.f5288a;
    }

    public final int c() {
        return this.f5289b;
    }

    public final int d() {
        return this.f5290c - this.f5288a;
    }

    public final boolean e() {
        return a() == 0 && d() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j.a(b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        b bVar = (b) obj;
        return this.f5288a == bVar.f5288a && this.f5289b == bVar.f5289b && this.f5290c == bVar.f5290c && this.f5291d == bVar.f5291d;
    }

    public final Rect f() {
        return new Rect(this.f5288a, this.f5289b, this.f5290c, this.f5291d);
    }

    public int hashCode() {
        return (((((this.f5288a * 31) + this.f5289b) * 31) + this.f5290c) * 31) + this.f5291d;
    }

    public String toString() {
        return ((Object) b.class.getSimpleName()) + " { [" + this.f5288a + ',' + this.f5289b + ',' + this.f5290c + ',' + this.f5291d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        j.f(rect, "rect");
    }
}
