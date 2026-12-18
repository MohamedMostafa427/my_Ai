package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class x0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f15367a;

    public x0(h0 h0Var) {
        this.f15367a = h0Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h0 h0Var = this.f15367a;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f14994a;
        if (x8.i.d(h0Var, emptyCoroutineContext)) {
            x8.i.c(this.f15367a, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f15367a.toString();
    }
}
