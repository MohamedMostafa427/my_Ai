package f5;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f13389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y7.a f13390c;

    public w0(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        this.f13388a = aVar;
        this.f13389b = aVar2;
        this.f13390c = aVar3;
    }

    public static w0 a(y7.a aVar, y7.a aVar2, y7.a aVar3) {
        return new w0(aVar, aVar2, aVar3);
    }

    public static v0 c(Context context, String str, int i10) {
        return new v0(context, str, i10);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c((Context) this.f13388a.get(), (String) this.f13389b.get(), ((Integer) this.f13390c.get()).intValue());
    }
}
