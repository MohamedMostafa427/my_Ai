package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface l extends e8.c {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public static /* synthetic */ boolean a(l lVar, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return lVar.s(th);
        }
    }

    Object c(Object obj, Object obj2, m8.q qVar);

    void g(Object obj, m8.q qVar);

    void l(m8.l lVar);

    void m(h0 h0Var, Object obj);

    boolean s(Throwable th);

    void w(Object obj);
}
