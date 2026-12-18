package h9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d9.b f13600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f9.d f13601b;

    public m(d9.b serializer) {
        kotlin.jvm.internal.k.f(serializer, "serializer");
        this.f13600a = serializer;
        this.f13601b = new x(serializer.getDescriptor());
    }

    @Override // d9.a
    public Object deserialize(g9.e decoder) {
        kotlin.jvm.internal.k.f(decoder, "decoder");
        return decoder.m() ? decoder.q(this.f13600a) : decoder.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m.class == obj.getClass() && kotlin.jvm.internal.k.a(this.f13600a, ((m) obj).f13600a);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return this.f13601b;
    }

    public int hashCode() {
        return this.f13600a.hashCode();
    }

    @Override // d9.c
    public void serialize(g9.f encoder, Object obj) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        if (obj == null) {
            encoder.c();
        } else {
            encoder.i();
            encoder.p(this.f13600a, obj);
        }
    }
}
