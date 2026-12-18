package h9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13579a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13580b = new w("kotlin.Boolean", f9.c.a.f13398a);

    private b() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(g9.e decoder) {
        kotlin.jvm.internal.k.f(decoder, "decoder");
        return Boolean.valueOf(decoder.c());
    }

    public void b(g9.f encoder, boolean z10) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        encoder.f(z10);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13580b;
    }

    @Override // d9.c
    public /* bridge */ /* synthetic */ void serialize(g9.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
