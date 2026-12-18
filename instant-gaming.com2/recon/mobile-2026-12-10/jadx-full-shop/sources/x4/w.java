package x4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f18281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f18282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f18283e;

    public w(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f18279a = aVar;
        this.f18280b = aVar2;
        this.f18281c = aVar3;
        this.f18282d = aVar4;
        this.f18283e = aVar5;
    }

    public static w a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        return new w(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static u c(h5.a aVar, h5.a aVar2, d5.e eVar, e5.o oVar, e5.s sVar) {
        return new u(aVar, aVar2, eVar, oVar, sVar);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((h5.a) this.f18279a.get(), (h5.a) this.f18280b.get(), (d5.e) this.f18281c.get(), (e5.o) this.f18282d.get(), (e5.s) this.f18283e.get());
    }
}
