package d5;

import e5.u;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13040e;

    public d(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f13036a = aVar;
        this.f13037b = aVar2;
        this.f13038c = aVar3;
        this.f13039d = aVar4;
        this.f13040e = aVar5;
    }

    public static d a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, y4.d dVar, u uVar, f5.d dVar2, g5.a aVar) {
        return new c(executor, dVar, uVar, dVar2, aVar);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f13036a.get(), (y4.d) this.f13037b.get(), (u) this.f13038c.get(), (f5.d) this.f13039d.get(), (g5.a) this.f13040e.get());
    }
}
