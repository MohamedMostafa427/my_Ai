package u2;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.collection.a f17597b = new p3.b();

    private static void f(c cVar, Object obj, MessageDigest messageDigest) {
        cVar.g(obj, messageDigest);
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f17597b.size(); i10++) {
            f((c) this.f17597b.g(i10), this.f17597b.k(i10), messageDigest);
        }
    }

    public Object c(c cVar) {
        return this.f17597b.containsKey(cVar) ? this.f17597b.get(cVar) : cVar.c();
    }

    public void d(d dVar) {
        this.f17597b.h(dVar.f17597b);
    }

    public d e(c cVar, Object obj) {
        this.f17597b.put(cVar, obj);
        return this;
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f17597b.equals(((d) obj).f17597b);
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        return this.f17597b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f17597b + '}';
    }
}
