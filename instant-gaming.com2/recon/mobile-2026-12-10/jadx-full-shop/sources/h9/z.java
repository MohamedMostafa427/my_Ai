package h9;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f13642a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13643b = new w("kotlin.String", f9.c.e.f13419a);

    private z() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String deserialize(g9.e decoder) {
        kotlin.jvm.internal.j.f(decoder, "decoder");
        return decoder.k();
    }

    @Override // d9.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(g9.f encoder, String value) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        kotlin.jvm.internal.j.f(value, "value");
        encoder.r(value);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13643b;
    }
}
