package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class x0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f15351a;

    public x0(h0 h0Var) {
        this.f15351a = h0Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h0 h0Var = this.f15351a;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f14977a;
        if (x8.i.d(h0Var, emptyCoroutineContext)) {
            x8.i.c(this.f15351a, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f15351a.toString();
    }
}
