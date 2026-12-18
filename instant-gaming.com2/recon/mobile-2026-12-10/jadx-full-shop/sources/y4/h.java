package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f18722c;

    public h(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        this.f18720a = aVar;
        this.f18721b = aVar2;
        this.f18722c = aVar3;
    }

    public static h a(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        return new h(aVar, aVar2, aVar3);
    }

    public static g c(Context context, h5.a aVar, h5.a aVar2) {
        return new g(context, aVar, aVar2);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.f18720a.get(), (h5.a) this.f18721b.get(), (h5.a) this.f18722c.get());
    }
}
