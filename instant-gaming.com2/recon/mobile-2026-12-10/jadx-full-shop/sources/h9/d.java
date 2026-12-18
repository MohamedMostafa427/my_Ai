package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f13598a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13599b = new w("kotlin.Double", f9.c.b.f13416a);

    private d() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return Double.valueOf(decoder.r());
    }

    public void b(g9.f encoder, double d10) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        encoder.e(d10);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13599b;
    }

    @Override // d9.c
    public /* bridge */ /* synthetic */ void serialize(g9.f fVar, Object obj) {
        b(fVar, ((Number) obj).doubleValue());
    }
}
