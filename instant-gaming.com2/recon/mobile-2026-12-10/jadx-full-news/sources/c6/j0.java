package c6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class j0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f6400c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ g0 f6401e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ q0 f6402h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j0(q0 q0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, g0 g0Var) {
        super(taskCompletionSource);
        this.f6400c = taskCompletionSource2;
        this.f6401e = g0Var;
        this.f6402h = q0Var;
    }

    @Override // c6.g0
    public final void a() {
        synchronized (this.f6402h.f6422f) {
            try {
                q0.o(this.f6402h, this.f6400c);
                if (this.f6402h.f6427k.getAndIncrement() > 0) {
                    this.f6402h.f6418b.d("Already connected to the service.", new Object[0]);
                }
                q0.q(this.f6402h, this.f6401e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
