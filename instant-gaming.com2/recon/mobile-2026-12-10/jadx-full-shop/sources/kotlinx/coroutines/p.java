package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final void a(l lVar, a1 a1Var) {
        c(lVar, new b1(a1Var));
    }

    public static final n b(e8.c cVar) {
        if (!(cVar instanceof x8.h)) {
            return new n(cVar, 1);
        }
        n nVarK = ((x8.h) cVar).k();
        if (nVarK != null) {
            if (!nVarK.O()) {
                nVarK = null;
            }
            if (nVarK != null) {
                return nVarK;
            }
        }
        return new n(cVar, 2);
    }

    public static final void c(l lVar, k kVar) {
        if (!(lVar instanceof n)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((n) lVar).H(kVar);
    }
}
