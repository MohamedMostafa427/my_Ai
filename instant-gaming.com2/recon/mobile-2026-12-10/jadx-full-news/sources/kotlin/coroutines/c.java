package kotlin.coroutines;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface c extends d.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f14981b = b.f14982a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public static d.b a(c cVar, d.c key) {
            d.b bVarB;
            k.f(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                if (c.f14981b != key) {
                    return null;
                }
                k.d(cVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            if (!bVar.a(cVar.getKey()) || (bVarB = bVar.b(cVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static d b(c cVar, d.c key) {
            k.f(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                return c.f14981b == key ? EmptyCoroutineContext.f14977a : cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            return (!bVar.a(cVar.getKey()) || bVar.b(cVar) == null) ? cVar : EmptyCoroutineContext.f14977a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f14982a = new b();

        private b() {
        }
    }

    void E(e8.c cVar);

    e8.c c0(e8.c cVar);
}
