package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class JobKt__JobKt {
    public static final y a(u1 u1Var) {
        return new v1(u1Var);
    }

    public static /* synthetic */ y b(u1 u1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u1Var = null;
        }
        return w1.a(u1Var);
    }

    public static final void c(kotlin.coroutines.d dVar, CancellationException cancellationException) {
        u1 u1Var = (u1) dVar.a(u1.f15361f);
        if (u1Var != null) {
            u1Var.d(cancellationException);
        }
    }

    public static final a1 d(u1 u1Var, a1 a1Var) {
        return i(u1Var, false, new c1(a1Var), 1, null);
    }

    public static final void e(kotlin.coroutines.d dVar) {
        u1 u1Var = (u1) dVar.a(u1.f15361f);
        if (u1Var != null) {
            w1.f(u1Var);
        }
    }

    public static final void f(u1 u1Var) {
        if (!u1Var.b()) {
            throw u1Var.p();
        }
    }

    public static final u1 g(kotlin.coroutines.d dVar) {
        u1 u1Var = (u1) dVar.a(u1.f15361f);
        if (u1Var != null) {
            return u1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + dVar).toString());
    }

    public static final a1 h(u1 u1Var, boolean z10, x1 x1Var) {
        return u1Var instanceof y1 ? ((y1) u1Var).o0(z10, x1Var) : u1Var.z(x1Var.w(), z10, new JobKt__JobKt$invokeOnCompletion$1(x1Var));
    }

    public static /* synthetic */ a1 i(u1 u1Var, boolean z10, x1 x1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return w1.h(u1Var, z10, x1Var);
    }
}
