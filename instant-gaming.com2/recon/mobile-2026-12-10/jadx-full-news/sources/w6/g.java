package w6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f17947b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f17948c = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17949a = new AtomicReference();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements z6.b {
        private b() {
        }

        @Override // z6.b
        public z6.b.a a(z6.c cVar, String str, String str2) {
            return f.f17945a;
        }
    }

    public static g b() {
        return f17947b;
    }

    public z6.b a() {
        z6.b bVar = (z6.b) this.f17949a.get();
        return bVar == null ? f17948c : bVar;
    }
}
