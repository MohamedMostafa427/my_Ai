package g0;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f13422e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13426d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private b(int i10, int i11, int i12, int i13) {
        this.f13423a = i10;
        this.f13424b = i11;
        this.f13425c = i12;
        this.f13426d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f13423a, bVar2.f13423a), Math.max(bVar.f13424b, bVar2.f13424b), Math.max(bVar.f13425c, bVar2.f13425c), Math.max(bVar.f13426d, bVar2.f13426d));
    }

    public static b b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f13422e : new b(i10, i11, i12, i13);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f13423a, this.f13424b, this.f13425c, this.f13426d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13426d == bVar.f13426d && this.f13423a == bVar.f13423a && this.f13425c == bVar.f13425c && this.f13424b == bVar.f13424b;
    }

    public int hashCode() {
        return (((((this.f13423a * 31) + this.f13424b) * 31) + this.f13425c) * 31) + this.f13426d;
    }

    public String toString() {
        return "Insets{left=" + this.f13423a + ", top=" + this.f13424b + ", right=" + this.f13425c + ", bottom=" + this.f13426d + '}';
    }
}
