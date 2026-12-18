package b6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class w extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f6176c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ t f6177e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ d0 f6178h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(d0 d0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, t tVar) {
        super(taskCompletionSource);
        this.f6178h = d0Var;
        this.f6176c = taskCompletionSource2;
        this.f6177e = tVar;
    }

    @Override // b6.t
    public final void a() {
        synchronized (this.f6178h.f6147f) {
            try {
                d0.n(this.f6178h, this.f6176c);
                if (this.f6178h.f6152k.getAndIncrement() > 0) {
                    this.f6178h.f6143b.d("Already connected to the service.", new Object[0]);
                }
                d0.p(this.f6178h, this.f6177e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
