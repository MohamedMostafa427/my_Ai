package b6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class w extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f6171c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ t f6172e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ d0 f6173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(d0 d0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, t tVar) {
        super(taskCompletionSource);
        this.f6173h = d0Var;
        this.f6171c = taskCompletionSource2;
        this.f6172e = tVar;
    }

    @Override // b6.t
    public final void a() {
        synchronized (this.f6173h.f6142f) {
            try {
                d0.n(this.f6173h, this.f6171c);
                if (this.f6173h.f6147k.getAndIncrement() > 0) {
                    this.f6173h.f6138b.d("Already connected to the service.", new Object[0]);
                }
                d0.p(this.f6173h, this.f6172e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
