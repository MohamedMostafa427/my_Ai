package x8;

import java.util.Iterator;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final void a(kotlin.coroutines.d dVar, Throwable th) {
        Iterator it = f.a().iterator();
        while (it.hasNext()) {
            try {
                ((kotlinx.coroutines.i0) it.next()).q0(dVar, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                f.b(kotlinx.coroutines.j0.b(th, th2));
            }
        }
        try {
            z7.a.a(th, new DiagnosticCoroutineContextException(dVar));
        } catch (Throwable unused2) {
        }
        f.b(th);
    }
}
