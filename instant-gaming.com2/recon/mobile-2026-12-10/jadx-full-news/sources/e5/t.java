package e5;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13170d;

    public t(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4) {
        this.f13167a = aVar;
        this.f13168b = aVar2;
        this.f13169c = aVar3;
        this.f13170d = aVar4;
    }

    public static t a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4) {
        return new t(aVar, aVar2, aVar3, aVar4);
    }

    public static s c(Executor executor, f5.d dVar, u uVar, g5.a aVar) {
        return new s(executor, dVar, uVar, aVar);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Executor) this.f13167a.get(), (f5.d) this.f13168b.get(), (u) this.f13169c.get(), (g5.a) this.f13170d.get());
    }
}
