package okhttp3.internal.connection;

import kotlin.jvm.internal.k;
import okhttp3.t;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16122a = new a();

    private a() {
    }

    @Override // okhttp3.t
    public z a(t.a chain) {
        k.f(chain, "chain");
        p9.g gVar = (p9.g) chain;
        return p9.g.d(gVar, 0, gVar.e().t(gVar), null, 0, 0, 0, 61, null).b(gVar.i());
    }
}
