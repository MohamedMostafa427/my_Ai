package g9;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public static int a(c cVar, f9.d descriptor) {
            k.f(descriptor, "descriptor");
            return -1;
        }

        public static boolean b(c cVar) {
            return false;
        }

        public static /* synthetic */ Object c(c cVar, f9.d dVar, int i10, d9.a aVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return cVar.f(dVar, i10, aVar, obj);
        }
    }

    void b(f9.d dVar);

    int d(f9.d dVar);

    String e(f9.d dVar, int i10);

    Object f(f9.d dVar, int i10, d9.a aVar, Object obj);

    int g(f9.d dVar);

    Object j(f9.d dVar, int i10, d9.a aVar, Object obj);

    int n(f9.d dVar, int i10);

    boolean o();

    long p(f9.d dVar, int i10);
}
