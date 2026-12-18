package v4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f17716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f17718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f17719d;

    a(Integer num, Object obj, Priority priority, f fVar, e eVar) {
        this.f17716a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f17717b = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f17718c = priority;
        this.f17719d = fVar;
    }

    @Override // v4.d
    public Integer a() {
        return this.f17716a;
    }

    @Override // v4.d
    public e b() {
        return null;
    }

    @Override // v4.d
    public Object c() {
        return this.f17717b;
    }

    @Override // v4.d
    public Priority d() {
        return this.f17718c;
    }

    @Override // v4.d
    public f e() {
        return this.f17719d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f17716a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f17717b.equals(dVar.c()) && this.f17718c.equals(dVar.d()) && ((fVar = this.f17719d) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f17716a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f17717b.hashCode()) * 1000003) ^ this.f17718c.hashCode()) * 1000003;
        f fVar = this.f17719d;
        return (iHashCode ^ (fVar != null ? fVar.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f17716a + ", payload=" + this.f17717b + ", priority=" + this.f17718c + ", productData=" + this.f17719d + ", eventContext=" + ((Object) null) + "}";
    }
}
