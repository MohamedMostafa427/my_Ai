package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f13609a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13610b = new w("kotlin.Long", f9.c.d.f13418a);

    private j() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return Long.valueOf(decoder.l());
    }

    public void b(g9.f encoder, long j10) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        encoder.q(j10);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13610b;
    }

    @Override // d9.c
    public /* bridge */ /* synthetic */ void serialize(g9.f fVar, Object obj) {
        b(fVar, ((Number) obj).longValue());
    }
}
