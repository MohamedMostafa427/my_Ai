package k1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f14272b;

    public s(float f10, g feature) {
        kotlin.jvm.internal.k.f(feature, "feature");
        this.f14271a = f10;
        this.f14272b = feature;
    }

    public final g a() {
        return this.f14272b;
    }

    public final float b() {
        return this.f14271a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f14271a, sVar.f14271a) == 0 && kotlin.jvm.internal.k.a(this.f14272b, sVar.f14272b);
    }

    public int hashCode() {
        return (Float.hashCode(this.f14271a) * 31) + this.f14272b.hashCode();
    }

    public String toString() {
        return "ProgressableFeature(progress=" + this.f14271a + ", feature=" + this.f14272b + ')';
    }
}
