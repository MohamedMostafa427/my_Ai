package kotlin.coroutines;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface c extends d.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f14998b = b.f14999a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public static d.b a(c cVar, d.c key) {
            d.b bVarB;
            j.f(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                if (c.f14998b != key) {
                    return null;
                }
                j.d(cVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            if (!bVar.a(cVar.getKey()) || (bVarB = bVar.b(cVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static d b(c cVar, d.c key) {
            j.f(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                return c.f14998b == key ? EmptyCoroutineContext.f14994a : cVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            return (!bVar.a(cVar.getKey()) || bVar.b(cVar) == null) ? cVar : EmptyCoroutineContext.f14994a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f14999a = new b();

        private b() {
        }
    }

    void E(e8.c cVar);

    e8.c c0(e8.c cVar);
}
