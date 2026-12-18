package k1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f14289b;

    public s(float f10, g feature) {
        kotlin.jvm.internal.j.f(feature, "feature");
        this.f14288a = f10;
        this.f14289b = feature;
    }

    public final g a() {
        return this.f14289b;
    }

    public final float b() {
        return this.f14288a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f14288a, sVar.f14288a) == 0 && kotlin.jvm.internal.j.a(this.f14289b, sVar.f14289b);
    }

    public int hashCode() {
        return (Float.hashCode(this.f14288a) * 31) + this.f14289b.hashCode();
    }

    public String toString() {
        return "ProgressableFeature(progress=" + this.f14288a + ", feature=" + this.f14289b + ')';
    }
}
