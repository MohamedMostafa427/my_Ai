package c6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class j0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f6413c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ g0 f6414e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ q0 f6415h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j0(q0 q0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, g0 g0Var) {
        super(taskCompletionSource);
        this.f6413c = taskCompletionSource2;
        this.f6414e = g0Var;
        this.f6415h = q0Var;
    }

    @Override // c6.g0
    public final void a() {
        synchronized (this.f6415h.f6435f) {
            try {
                q0.o(this.f6415h, this.f6413c);
                if (this.f6415h.f6440k.getAndIncrement() > 0) {
                    this.f6415h.f6431b.d("Already connected to the service.", new Object[0]);
                }
                q0.q(this.f6415h, this.f6414e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
