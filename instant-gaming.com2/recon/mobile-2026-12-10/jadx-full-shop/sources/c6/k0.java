package c6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ q0 f6419c;

    k0(q0 q0Var) {
        this.f6419c = q0Var;
    }

    @Override // c6.g0
    public final void a() {
        synchronized (this.f6419c.f6435f) {
            try {
                if (this.f6419c.f6440k.get() > 0 && this.f6419c.f6440k.decrementAndGet() > 0) {
                    this.f6419c.f6431b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                q0 q0Var = this.f6419c;
                if (q0Var.f6442m != null) {
                    q0Var.f6431b.d("Unbind from service.", new Object[0]);
                    q0 q0Var2 = this.f6419c;
                    q0Var2.f6430a.unbindService(q0Var2.f6441l);
                    this.f6419c.f6436g = false;
                    this.f6419c.f6442m = null;
                    this.f6419c.f6441l = null;
                }
                this.f6419c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
