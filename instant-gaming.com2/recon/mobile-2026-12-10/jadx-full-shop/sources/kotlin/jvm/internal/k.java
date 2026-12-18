package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f15025a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15026c;

    public k(Class jClass, String moduleName) {
        j.f(jClass, "jClass");
        j.f(moduleName, "moduleName");
        this.f15025a = jClass;
        this.f15026c = moduleName;
    }

    @Override // kotlin.jvm.internal.c
    public Class d() {
        return this.f15025a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k) && j.a(d(), ((k) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d() + " (Kotlin reflection is not available)";
    }
}
