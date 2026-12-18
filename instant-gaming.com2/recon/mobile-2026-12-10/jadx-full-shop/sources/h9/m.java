package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d9.b f13617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f9.d f13618b;

    public m(d9.b serializer) {
        kotlin.jvm.internal.j.f(serializer, "serializer");
        this.f13617a = serializer;
        this.f13618b = new x(serializer.getDescriptor());
    }

    @Override // d9.a
    public Object deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return decoder.m() ? decoder.q(this.f13617a) : decoder.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m.class == obj.getClass() && kotlin.jvm.internal.j.a(this.f13617a, ((m) obj).f13617a);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return this.f13618b;
    }

    public int hashCode() {
        return this.f13617a.hashCode();
    }

    @Override // d9.c
    public void serialize(g9.f encoder, Object obj) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        if (obj == null) {
            encoder.c();
        } else {
            encoder.i();
            encoder.p(this.f13617a, obj);
        }
    }
}
