package b6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class x extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d0 f6174c;

    x(d0 d0Var) {
        this.f6174c = d0Var;
    }

    @Override // b6.t
    public final void a() {
        synchronized (this.f6174c.f6142f) {
            try {
                if (this.f6174c.f6147k.get() > 0 && this.f6174c.f6147k.decrementAndGet() > 0) {
                    this.f6174c.f6138b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                d0 d0Var = this.f6174c;
                if (d0Var.f6149m != null) {
                    d0Var.f6138b.d("Unbind from service.", new Object[0]);
                    d0 d0Var2 = this.f6174c;
                    d0Var2.f6137a.unbindService(d0Var2.f6148l);
                    this.f6174c.f6143g = false;
                    this.f6174c.f6149m = null;
                    this.f6174c.f6148l = null;
                }
                this.f6174c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
