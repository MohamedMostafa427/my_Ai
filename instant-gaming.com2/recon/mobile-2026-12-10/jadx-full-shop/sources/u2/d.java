package u2;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.a f17612b = new p3.b();

    private static void f(c cVar, Object obj, MessageDigest messageDigest) {
        cVar.g(obj, messageDigest);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f17612b.size(); i10++) {
            f((c) this.f17612b.g(i10), this.f17612b.k(i10), messageDigest);
        }
    }

    public Object c(c cVar) {
        return this.f17612b.containsKey(cVar) ? this.f17612b.get(cVar) : cVar.c();
    }

    public void d(d dVar) {
        this.f17612b.h(dVar.f17612b);
    }

    public d e(c cVar, Object obj) {
        this.f17612b.put(cVar, obj);
        return this;
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f17612b.equals(((d) obj).f17612b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f17612b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f17612b + '}';
    }
}
