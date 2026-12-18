package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f15009a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15010c;

    public l(Class jClass, String moduleName) {
        k.f(jClass, "jClass");
        k.f(moduleName, "moduleName");
        this.f15009a = jClass;
        this.f15010c = moduleName;
    }

    @Override // kotlin.jvm.internal.c
    public Class d() {
        return this.f15009a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof l) && k.a(d(), ((l) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d() + " (Kotlin reflection is not available)";
    }
}
