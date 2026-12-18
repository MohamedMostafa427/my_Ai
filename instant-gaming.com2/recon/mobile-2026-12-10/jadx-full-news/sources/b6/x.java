package b6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class x extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d0 f6179c;

    x(d0 d0Var) {
        this.f6179c = d0Var;
    }

    @Override // b6.t
    public final void a() {
        synchronized (this.f6179c.f6147f) {
            try {
                if (this.f6179c.f6152k.get() > 0 && this.f6179c.f6152k.decrementAndGet() > 0) {
                    this.f6179c.f6143b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                d0 d0Var = this.f6179c;
                if (d0Var.f6154m != null) {
                    d0Var.f6143b.d("Unbind from service.", new Object[0]);
                    d0 d0Var2 = this.f6179c;
                    d0Var2.f6142a.unbindService(d0Var2.f6153l);
                    this.f6179c.f6148g = false;
                    this.f6179c.f6154m = null;
                    this.f6179c.f6153l = null;
                }
                this.f6179c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
