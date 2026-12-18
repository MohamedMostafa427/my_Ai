package f5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13383e;

    public n0(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f13379a = aVar;
        this.f13380b = aVar2;
        this.f13381c = aVar3;
        this.f13382d = aVar4;
        this.f13383e = aVar5;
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
        return c((h5.a) this.f13379a.get(), (h5.a) this.f13380b.get(), this.f13381c.get(), this.f13382d.get(), this.f13383e);
    }
}
