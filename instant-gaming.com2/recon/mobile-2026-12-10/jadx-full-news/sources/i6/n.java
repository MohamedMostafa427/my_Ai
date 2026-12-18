package i6;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class n extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ t f13768c;

    n(t tVar) {
        this.f13768c = tVar;
    }

    @Override // i6.j
    public final void a() {
        synchronized (this.f13768c.f13779f) {
            try {
                if (this.f13768c.f13784k.get() > 0 && this.f13768c.f13784k.decrementAndGet() > 0) {
                    this.f13768c.f13775b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t tVar = this.f13768c;
                if (tVar.f13786m != null) {
                    tVar.f13775b.c("Unbind from service.", new Object[0]);
                    t tVar2 = this.f13768c;
                    tVar2.f13774a.unbindService(tVar2.f13785l);
                    this.f13768c.f13780g = false;
                    this.f13768c.f13786m = null;
                    this.f13768c.f13785l = null;
                }
                this.f13768c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
