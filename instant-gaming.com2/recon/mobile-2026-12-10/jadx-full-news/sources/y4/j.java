package y4;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f18712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y7.a f18713b;

    public j(y7.a aVar, y7.a aVar2) {
        this.f18712a = aVar;
        this.f18713b = aVar2;
    }

    public static j a(y7.a aVar, y7.a aVar2) {
        return new j(aVar, aVar2);
    }

    public static i c(Context context, Object obj) {
        return new i(context, (g) obj);
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f18712a.get(), this.f18713b.get());
    }
}
