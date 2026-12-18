package o3;

import java.security.MessageDigest;
import p3.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15948b;

    public b(Object obj) {
        this.f15948b = k.e(obj);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f15948b.toString().getBytes(u2.b.f17606a));
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f15948b.equals(((b) obj).f15948b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f15948b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f15948b + '}';
    }
}
