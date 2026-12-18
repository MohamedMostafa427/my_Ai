package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13596a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13597b = new w("kotlin.Boolean", f9.c.a.f13415a);

    private b() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return Boolean.valueOf(decoder.c());
    }

    public void b(g9.f encoder, boolean z10) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        encoder.f(z10);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13597b;
    }

    @Override // d9.c
    public /* bridge */ /* synthetic */ void serialize(g9.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
