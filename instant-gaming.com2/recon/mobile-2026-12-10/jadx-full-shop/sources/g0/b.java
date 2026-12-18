package g0;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f13439e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13443d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private b(int i10, int i11, int i12, int i13) {
        this.f13440a = i10;
        this.f13441b = i11;
        this.f13442c = i12;
        this.f13443d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f13440a, bVar2.f13440a), Math.max(bVar.f13441b, bVar2.f13441b), Math.max(bVar.f13442c, bVar2.f13442c), Math.max(bVar.f13443d, bVar2.f13443d));
    }

    public static b b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f13439e : new b(i10, i11, i12, i13);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f13440a, this.f13441b, this.f13442c, this.f13443d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13443d == bVar.f13443d && this.f13440a == bVar.f13440a && this.f13442c == bVar.f13442c && this.f13441b == bVar.f13441b;
    }

    public int hashCode() {
        return (((((this.f13440a * 31) + this.f13441b) * 31) + this.f13442c) * 31) + this.f13443d;
    }

    public String toString() {
        return "Insets{left=" + this.f13440a + ", top=" + this.f13441b + ", right=" + this.f13442c + ", bottom=" + this.f13443d + '}';
    }
}
