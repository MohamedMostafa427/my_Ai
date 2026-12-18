package o3;

import java.security.MessageDigest;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15932b;

    public b(Object obj) {
        this.f15932b = k.e(obj);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f15932b.toString().getBytes(u2.b.f17591a));
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f15932b.equals(((b) obj).f15932b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f15932b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f15932b + '}';
    }
}
