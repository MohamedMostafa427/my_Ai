package e5;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13187d;

    public t(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4) {
        this.f13184a = aVar;
        this.f13185b = aVar2;
        this.f13186c = aVar3;
        this.f13187d = aVar4;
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
        return c((Executor) this.f13184a.get(), (f5.d) this.f13185b.get(), (u) this.f13186c.get(), (g5.a) this.f13187d.get());
    }
}
