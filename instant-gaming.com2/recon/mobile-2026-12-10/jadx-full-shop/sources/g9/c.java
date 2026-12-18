package g9;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public static int a(c cVar, f9.d descriptor) {
            j.f(descriptor, "descriptor");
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
