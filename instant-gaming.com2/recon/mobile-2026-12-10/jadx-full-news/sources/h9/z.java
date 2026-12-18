package h9;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements d9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f13625a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f9.d f13626b = new w("kotlin.String", f9.c.e.f13402a);

    private z() {
    }

    @Override // d9.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String deserialize(g9.e decoder) {
        kotlin.jvm.internal.k.f(decoder, "decoder");
        return decoder.k();
    }

    @Override // d9.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(g9.f encoder, String value) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        kotlin.jvm.internal.k.f(value, "value");
        encoder.r(value);
    }

    @Override // d9.b, d9.c, d9.a
    public f9.d getDescriptor() {
        return f13626b;
    }
}
