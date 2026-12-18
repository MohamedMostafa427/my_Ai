package f5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13366e;

    public n0(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f13362a = aVar;
        this.f13363b = aVar2;
        this.f13364c = aVar3;
        this.f13365d = aVar4;
        this.f13366e = aVar5;
    }

    public static n0 a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        return new n0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static m0 c(h5.a aVar, h5.a aVar2, Object obj, Object obj2, y7.a aVar3) {
        return new m0(aVar, aVar2, (e) obj, (v0) obj2, aVar3);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m0 get() {
        return c((h5.a) this.f13362a.get(), (h5.a) this.f13363b.get(), this.f13364c.get(), this.f13365d.get(), this.f13366e);
    }
}
