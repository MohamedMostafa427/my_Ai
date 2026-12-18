package d5;

import e5.u;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13057e;

    public d(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5) {
        this.f13053a = aVar;
        this.f13054b = aVar2;
        this.f13055c = aVar3;
        this.f13056d = aVar4;
        this.f13057e = aVar5;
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
        return c((Executor) this.f13053a.get(), (y4.d) this.f13054b.get(), (u) this.f13055c.get(), (f5.d) this.f13056d.get(), (g5.a) this.f13057e.get());
    }
}
