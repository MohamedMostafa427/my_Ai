package e5;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y7.a f13174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y7.a f13175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y7.a f13176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y7.a f13177i;

    public p(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5, y7.a aVar6, y7.a aVar7, y7.a aVar8, y7.a aVar9) {
        this.f13169a = aVar;
        this.f13170b = aVar2;
        this.f13171c = aVar3;
        this.f13172d = aVar4;
        this.f13173e = aVar5;
        this.f13174f = aVar6;
        this.f13175g = aVar7;
        this.f13176h = aVar8;
        this.f13177i = aVar9;
    }

    public static p a(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5, y7.a aVar6, y7.a aVar7, y7.a aVar8, y7.a aVar9) {
        return new p(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static o c(Context context, y4.d dVar, f5.d dVar2, u uVar, Executor executor, g5.a aVar, h5.a aVar2, h5.a aVar3, f5.c cVar) {
        return new o(context, dVar, dVar2, uVar, executor, aVar, aVar2, aVar3, cVar);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((Context) this.f13169a.get(), (y4.d) this.f13170b.get(), (f5.d) this.f13171c.get(), (u) this.f13172d.get(), (Executor) this.f13173e.get(), (g5.a) this.f13174f.get(), (h5.a) this.f13175g.get(), (h5.a) this.f13176h.get(), (f5.c) this.f13177i.get());
    }
}
