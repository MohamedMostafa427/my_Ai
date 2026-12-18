package p3;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f16602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f16603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f16604c;

    public j() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.f16602a = cls;
        this.f16603b = cls2;
        this.f16604c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f16602a.equals(jVar.f16602a) && this.f16603b.equals(jVar.f16603b) && l.e(this.f16604c, jVar.f16604c);
    }

    public int hashCode() {
        int iHashCode = ((this.f16602a.hashCode() * 31) + this.f16603b.hashCode()) * 31;
        Class cls = this.f16604c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f16602a + ", second=" + this.f16603b + '}';
    }

    public j(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
