package i6;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ t f13785c;

    n(t tVar) {
        this.f13785c = tVar;
    }

    @Override // i6.j
    public final void a() {
        synchronized (this.f13785c.f13796f) {
            try {
                if (this.f13785c.f13801k.get() > 0 && this.f13785c.f13801k.decrementAndGet() > 0) {
                    this.f13785c.f13792b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t tVar = this.f13785c;
                if (tVar.f13803m != null) {
                    tVar.f13792b.c("Unbind from service.", new Object[0]);
                    t tVar2 = this.f13785c;
                    tVar2.f13791a.unbindService(tVar2.f13802l);
                    this.f13785c.f13797g = false;
                    this.f13785c.f13803m = null;
                    this.f13785c.f13802l = null;
                }
                this.f13785c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
