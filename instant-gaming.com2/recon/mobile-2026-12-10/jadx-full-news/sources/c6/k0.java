package c6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k0 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ q0 f6406c;

    k0(q0 q0Var) {
        this.f6406c = q0Var;
    }

    @Override // c6.g0
    public final void a() {
        synchronized (this.f6406c.f6422f) {
            try {
                if (this.f6406c.f6427k.get() > 0 && this.f6406c.f6427k.decrementAndGet() > 0) {
                    this.f6406c.f6418b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                q0 q0Var = this.f6406c;
                if (q0Var.f6429m != null) {
                    q0Var.f6418b.d("Unbind from service.", new Object[0]);
                    q0 q0Var2 = this.f6406c;
                    q0Var2.f6417a.unbindService(q0Var2.f6428l);
                    this.f6406c.f6423g = false;
                    this.f6406c.f6429m = null;
                    this.f6406c.f6428l = null;
                }
                this.f6406c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
