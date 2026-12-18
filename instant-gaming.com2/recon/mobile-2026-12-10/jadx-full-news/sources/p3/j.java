package p3;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f16586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f16587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f16588c;

    public j() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.f16586a = cls;
        this.f16587b = cls2;
        this.f16588c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f16586a.equals(jVar.f16586a) && this.f16587b.equals(jVar.f16587b) && l.e(this.f16588c, jVar.f16588c);
    }

    public int hashCode() {
        int iHashCode = ((this.f16586a.hashCode() * 31) + this.f16587b.hashCode()) * 31;
        Class cls = this.f16588c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f16586a + ", second=" + this.f16587b + '}';
    }

    public j(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
