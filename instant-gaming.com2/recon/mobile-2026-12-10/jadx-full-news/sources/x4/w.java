package x4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class w implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f18265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f18266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f18267e;

    public w(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f18263a = aVar;
        this.f18264b = aVar2;
        this.f18265c = aVar3;
        this.f18266d = aVar4;
        this.f18267e = aVar5;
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
        return c((h5.a) this.f18263a.get(), (h5.a) this.f18264b.get(), (d5.e) this.f18265c.get(), (e5.o) this.f18266d.get(), (e5.s) this.f18267e.get());
    }
}
