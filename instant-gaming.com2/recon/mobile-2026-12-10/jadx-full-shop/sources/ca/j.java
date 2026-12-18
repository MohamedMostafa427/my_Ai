package ca;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f6571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f6572b;

    j() {
    }

    synchronized void a(i iVar) {
        try {
            if (iVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            i iVar2 = this.f6572b;
            if (iVar2 != null) {
                iVar2.f6570c = iVar;
                this.f6572b = iVar;
            } else {
                if (this.f6571a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f6572b = iVar;
                this.f6571a = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized i b() {
        i iVar;
        iVar = this.f6571a;
        if (iVar != null) {
            i iVar2 = iVar.f6570c;
            this.f6571a = iVar2;
            if (iVar2 == null) {
                this.f6572b = null;
            }
        }
        return iVar;
    }

    synchronized i c(int i10) {
        try {
            if (this.f6571a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
