package f5;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements z4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y7.a f13336a;

    public h(y7.a aVar) {
        this.f13336a = aVar;
    }

    public static h a(y7.a aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) z4.d.d(f.b(context));
    }

    @Override // y7.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f13336a.get());
    }
}
