package e5;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y7.a f13155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y7.a f13156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y7.a f13157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y7.a f13158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y7.a f13159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y7.a f13160i;

    public p(y7.a aVar, y7.a aVar2, y7.a aVar3, y7.a aVar4, y7.a aVar5, y7.a aVar6, y7.a aVar7, y7.a aVar8, y7.a aVar9) {
        this.f13152a = aVar;
        this.f13153b = aVar2;
        this.f13154c = aVar3;
        this.f13155d = aVar4;
        this.f13156e = aVar5;
        this.f13157f = aVar6;
        this.f13158g = aVar7;
        this.f13159h = aVar8;
        this.f13160i = aVar9;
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
        return c((Context) this.f13152a.get(), (y4.d) this.f13153b.get(), (f5.d) this.f13154c.get(), (u) this.f13155d.get(), (Executor) this.f13156e.get(), (g5.a) this.f13157f.get(), (h5.a) this.f13158g.get(), (h5.a) this.f13159h.get(), (f5.c) this.f13160i.get());
    }
}
