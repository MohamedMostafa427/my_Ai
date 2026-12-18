package v4;

import com.google.android.datatransport.Priority;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f17701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f17703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f17704d;

    a(Integer num, Object obj, Priority priority, f fVar, e eVar) {
        this.f17701a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f17702b = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f17703c = priority;
        this.f17704d = fVar;
    }

    @Override // v4.d
    public Integer a() {
        return this.f17701a;
    }

    @Override // v4.d
    public e b() {
        return null;
    }

    @Override // v4.d
    public Object c() {
        return this.f17702b;
    }

    @Override // v4.d
    public Priority d() {
        return this.f17703c;
    }

    @Override // v4.d
    public f e() {
        return this.f17704d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f17701a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f17702b.equals(dVar.c()) && this.f17703c.equals(dVar.d()) && ((fVar = this.f17704d) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f17701a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f17702b.hashCode()) * 1000003) ^ this.f17703c.hashCode()) * 1000003;
        f fVar = this.f17704d;
        return (iHashCode ^ (fVar != null ? fVar.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f17701a + ", payload=" + this.f17702b + ", priority=" + this.f17703c + ", productData=" + this.f17704d + ", eventContext=" + ((Object) null) + "}";
    }
}
