package i6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class m extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f13782c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ j f13783e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ t f13784h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(t tVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, j jVar) {
        super(taskCompletionSource);
        this.f13782c = taskCompletionSource2;
        this.f13783e = jVar;
        this.f13784h = tVar;
    }

    @Override // i6.j
    public final void a() {
        synchronized (this.f13784h.f13796f) {
            try {
                t.n(this.f13784h, this.f13782c);
                if (this.f13784h.f13801k.getAndIncrement() > 0) {
                    this.f13784h.f13792b.c("Already connected to the service.", new Object[0]);
                }
                t.p(this.f13784h, this.f13783e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
