package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 {
    public static final void a(kotlin.coroutines.d dVar, Throwable th) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        try {
            i0 i0Var = (i0) dVar.a(i0.f15259d);
            if (i0Var != null) {
                i0Var.q0(dVar, th);
            } else {
                x8.g.a(dVar, th);
            }
        } catch (Throwable th2) {
            x8.g.a(dVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        z7.a.a(runtimeException, th);
        return runtimeException;
    }
}
