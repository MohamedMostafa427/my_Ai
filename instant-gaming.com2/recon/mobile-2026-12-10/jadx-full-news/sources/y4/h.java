package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f18706c;

    public h(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        this.f18704a = aVar;
        this.f18705b = aVar2;
        this.f18706c = aVar3;
    }

    public static h a(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        return new h(aVar, aVar2, aVar3);
    }

    public static g c(Context context, h5.a aVar, h5.a aVar2) {
        return new g(context, aVar, aVar2);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.f18704a.get(), (h5.a) this.f18705b.get(), (h5.a) this.f18706c.get());
    }
}
