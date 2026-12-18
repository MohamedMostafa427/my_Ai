package i6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class m extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f13765c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ j f13766e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ t f13767h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, j jVar) {
        super(taskCompletionSource);
        this.f13765c = taskCompletionSource2;
        this.f13766e = jVar;
        this.f13767h = tVar;
    }

    @Override // i6.j
    public final void a() {
        synchronized (this.f13767h.f13779f) {
            try {
                t.n(this.f13767h, this.f13765c);
                if (this.f13767h.f13784k.getAndIncrement() > 0) {
                    this.f13767h.f13775b.c("Already connected to the service.", new Object[0]);
                }
                t.p(this.f13767h, this.f13766e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
